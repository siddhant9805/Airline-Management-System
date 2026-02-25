package airline;

import net.proteanit.sql.DbUtils;
import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class Flight_Information extends JFrame {

    private JTable table;

    public static void main(String[] args){
        new Flight_Information();
    }

    public Flight_Information(){

        // Modern Look
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        setTitle("Airline Management System - Flight Information");
        setSize(1000,650);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        getContentPane().setBackground(new Color(245,248,250));

        // ================= HEADER =================
        JPanel topBar = new JPanel();
        topBar.setBackground(new Color(0,102,204));
        topBar.setBounds(0,0,1000,80);
        topBar.setLayout(new BorderLayout());
        add(topBar);

        JLabel title = new JLabel("FLIGHT INFORMATION");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title, BorderLayout.CENTER);

        // ================= TABLE CARD =================
        JPanel tablePanel = new JPanel();
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBounds(70,120,860,450);
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createLineBorder(new Color(0,102,204),2));
        add(tablePanel);

        table = new JTable();
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));

        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0,102,204));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Load data automatically
        loadFlights();

        setVisible(true);
    }

    // ================= LOAD FLIGHTS =================
    public void loadFlights() {
        try {
            conn c = new conn();
            String query =
                    "SELECT f.f_code, f.f_name, f.src, f.dst, " +
                    "s.capacity, s.class_code, s.class_name " +
                    "FROM flight f " +
                    "LEFT JOIN sector s ON f.f_code = s.fight_code";

            ResultSet rs = c.s.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}