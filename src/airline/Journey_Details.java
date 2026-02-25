package airline;

import net.proteanit.sql.DbUtils;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Journey_Details extends JFrame {

    JTable table;
    JComboBox<String> sourceBox;
    JComboBox<String> destBox;

    public Journey_Details() {

        // Modern Look
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        setTitle("Airline Management System - Journey Details");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        getContentPane().setBackground(new Color(245, 248, 250));

        // ================= HEADER =================
        JPanel topBar = new JPanel();
        topBar.setBackground(new Color(0, 102, 204));
        topBar.setBounds(0, 0, 1000, 80);
        topBar.setLayout(new BorderLayout());
        add(topBar);

        JLabel headerTitle = new JLabel("JOURNEY DETAILS");
        headerTitle.setForeground(Color.WHITE);
        headerTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        headerTitle.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(headerTitle, BorderLayout.CENTER);

        // ================= FILTER CARD =================
        JPanel filterPanel = new JPanel();
        filterPanel.setBackground(Color.WHITE);
        filterPanel.setBounds(120, 110, 760, 120);
        filterPanel.setLayout(null);
        filterPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));
        add(filterPanel);

        JLabel lblSource = new JLabel("SOURCE");
        lblSource.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblSource.setBounds(70, 25, 120, 30);
        filterPanel.add(lblSource);

        sourceBox = new JComboBox<>();
        sourceBox.setBounds(150, 25, 180, 30);
        filterPanel.add(sourceBox);

        JLabel lblDest = new JLabel("DESTINATION");
        lblDest.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblDest.setBounds(360, 25, 130, 30);
        filterPanel.add(lblDest);

        destBox = new JComboBox<>();
        destBox.setBounds(490, 25, 180, 30);
        filterPanel.add(destBox);

        JButton showBtn = new JButton("SHOW");
        showBtn.setBounds(300, 70, 160, 35);
        showBtn.setBackground(new Color(0, 102, 204));
        showBtn.setForeground(Color.WHITE);
        showBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        showBtn.setFocusPainted(false);
        filterPanel.add(showBtn);

        // ================= TABLE CARD =================
        JPanel tablePanel = new JPanel();
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBounds(70, 260, 860, 320);
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));
        add(tablePanel);

        table = new JTable();
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));

        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane pane = new JScrollPane(table);
        tablePanel.add(pane, BorderLayout.CENTER);

        // Load cities
        loadLocations();

        // SHOW ACTION
        showBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (sourceBox.getSelectedItem() == null || destBox.getSelectedItem() == null) {
                    JOptionPane.showMessageDialog(null, "Please select Source and Destination");
                    return;
                }

                String src = sourceBox.getSelectedItem().toString();
                String dst = destBox.getSelectedItem().toString();

                try {
                    conn c = new conn();

                    String query =
                            "SELECT pnr_no, customer_id, f_code, jny_date, jny_time, src, dst " +
                            "FROM journey WHERE src='" + src + "' AND dst='" + dst + "'";

                    ResultSet rs = c.s.executeQuery(query);
                    table.setModel(DbUtils.resultSetToTableModel(rs));

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        setVisible(true);
    }

    // ================= LOAD LOCATIONS =================
    private void loadLocations() {
        try {
            conn c = new conn();

            sourceBox.removeAllItems();
            destBox.removeAllItems();

            ResultSet rs = c.s.executeQuery("SELECT DISTINCT src FROM journey");
            while (rs.next()) {
                sourceBox.addItem(rs.getString("src"));
            }

            rs = c.s.executeQuery("SELECT DISTINCT dst FROM journey");
            while (rs.next()) {
                destBox.addItem(rs.getString("dst"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Journey_Details();
    }
}