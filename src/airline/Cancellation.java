package airline;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class Cancellation extends JFrame {

    JTextField pnrField;
    JTable table;

    public Cancellation() {

        // Nimbus modern theme
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        setTitle("Airline Management System - Cancellation");
        setSize(1000, 650);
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

        JLabel title = new JLabel("TICKET CANCELLATION");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title, BorderLayout.CENTER);

        // ================= FORM PANEL =================
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBounds(200,120,600,160);
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(0,102,204),2));
        add(formPanel);

        JLabel lblPNR = new JLabel("PNR NUMBER");
        lblPNR.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblPNR.setBounds(80,40,150,30);
        formPanel.add(lblPNR);

        pnrField = new JTextField();
        pnrField.setBounds(220,40,200,30);
        formPanel.add(pnrField);

        JButton cancelBtn = new JButton("CANCEL TICKET");
        cancelBtn.setBounds(150,90,160,35);
        cancelBtn.setBackground(new Color(220,53,69));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        cancelBtn.setFocusPainted(false);
        formPanel.add(cancelBtn);

        JButton showBtn = new JButton("SHOW DETAILS");
        showBtn.setBounds(330,90,160,35);
        showBtn.setBackground(new Color(0,102,204));
        showBtn.setForeground(Color.WHITE);
        showBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        showBtn.setFocusPainted(false);
        formPanel.add(showBtn);

        // ================= TABLE =================
        table = new JTable();
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));

        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0,102,204));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(80,330,840,220);
        add(pane);

        // ================= CANCEL LOGIC =================
        cancelBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String pnr = pnrField.getText().trim();

                if(pnr.isEmpty()){
                    JOptionPane.showMessageDialog(null,"Enter PNR Number");
                    return;
                }

                try {
                    conn c = new conn();

                    ResultSet rs = c.s.executeQuery(
                        "SELECT amount FROM payment WHERE pnr_no='" + pnr + "' AND status='PAID'"
                    );

                    if(rs.next()) {

                        int paidAmount = rs.getInt("amount");
                        int refund = paidAmount - 1000;

                        c.s.executeUpdate(
                            "INSERT INTO cancellation(pnr_no,cancel_date,refund_amount,status) " +
                            "VALUES('" + pnr + "',CURDATE()," + refund + ",'CANCELLED')"
                        );

                        c.s.executeUpdate(
                            "UPDATE payment SET status='CANCELLED' WHERE pnr_no='" + pnr + "'"
                        );

                        JOptionPane.showMessageDialog(null,
                            "Ticket Cancelled Successfully\nRefund Amount: ₹" + refund);

                    } else {
                        JOptionPane.showMessageDialog(null,
                            "PNR Not Found or Already Cancelled");
                    }

                } catch(Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null,"Error: "+ex.getMessage());
                }
            }
        });

        // ================= SHOW LOGIC =================
        showBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String pnr = pnrField.getText().trim();

                if(pnr.isEmpty()){
                    JOptionPane.showMessageDialog(null,"Enter PNR Number");
                    return;
                }

                try {
                    conn c = new conn();

                    ResultSet rs = c.s.executeQuery(
                        "SELECT * FROM cancellation WHERE pnr_no='" + pnr + "'"
                    );

                    table.setModel(DbUtils.resultSetToTableModel(rs));

                } catch(Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Cancellation();
    }
}