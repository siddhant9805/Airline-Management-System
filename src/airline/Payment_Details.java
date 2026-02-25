package airline;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import net.proteanit.sql.DbUtils;

public class Payment_Details extends JFrame {

    JTextField pnrField, amountField, methodField;
    JTable table;

    public Payment_Details() {

        // Modern Theme
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        setTitle("Airline Management System - Payment Details");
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

        JLabel title = new JLabel("PAYMENT DETAILS");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title, BorderLayout.CENTER);

        // ================= FORM CARD =================
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBounds(200,120,600,200);
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(0,102,204),2));
        add(formPanel);

        JLabel lblPNR = new JLabel("PNR NUMBER");
        lblPNR.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblPNR.setBounds(80,30,150,30);
        formPanel.add(lblPNR);

        pnrField = new JTextField();
        pnrField.setBounds(250,30,200,30);
        formPanel.add(pnrField);

        JLabel lblAmount = new JLabel("AMOUNT");
        lblAmount.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblAmount.setBounds(80,70,150,30);
        formPanel.add(lblAmount);

        amountField = new JTextField();
        amountField.setBounds(250,70,200,30);
        formPanel.add(amountField);

        JLabel lblMethod = new JLabel("PAYMENT METHOD");
        lblMethod.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblMethod.setBounds(80,110,150,30);
        formPanel.add(lblMethod);

        methodField = new JTextField();
        methodField.setBounds(250,110,200,30);
        formPanel.add(methodField);

        JButton payBtn = new JButton("PAY NOW");
        payBtn.setBounds(170,150,140,35);
        payBtn.setBackground(new Color(0,102,204));
        payBtn.setForeground(Color.WHITE);
        payBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        payBtn.setFocusPainted(false);
        formPanel.add(payBtn);

        JButton showBtn = new JButton("SHOW DETAILS");
        showBtn.setBounds(330,150,160,35);
        showBtn.setBackground(new Color(33,37,41));
        showBtn.setForeground(Color.WHITE);
        showBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        showBtn.setFocusPainted(false);
        formPanel.add(showBtn);

        // ================= TABLE CARD =================
        JPanel tablePanel = new JPanel();
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBounds(70,360,860,230);
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createLineBorder(new Color(0,102,204),2));
        add(tablePanel);

        table = new JTable();
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));

        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0,102,204));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane pane = new JScrollPane(table);
        tablePanel.add(pane, BorderLayout.CENTER);

        // ================= PAY ACTION =================
        payBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String pnr = pnrField.getText().trim();
                String amount = amountField.getText().trim();
                String method = methodField.getText().trim();

                if(pnr.isEmpty() || amount.isEmpty() || method.isEmpty()){
                    JOptionPane.showMessageDialog(null,"Please fill all fields");
                    return;
                }

                try {
                    conn c = new conn();

                    String query =
                            "INSERT INTO payment(pnr_no,amount,payment_method,payment_date,status) " +
                            "VALUES('" + pnr + "'," + amount + ",'" + method + "',CURDATE(),'PAID')";

                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Payment Successful ✔");

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null,"Error: "+ex.getMessage());
                }
            }
        });

        // ================= SHOW ACTION =================
        showBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String pnr = pnrField.getText().trim();

                if(pnr.isEmpty()){
                    JOptionPane.showMessageDialog(null,"Enter PNR Number");
                    return;
                }

                try {
                    conn c = new conn();

                    String query =
                            "SELECT * FROM payment WHERE pnr_no='" + pnr + "'";

                    ResultSet rs = c.s.executeQuery(query);
                    table.setModel(DbUtils.resultSetToTableModel(rs));

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Payment_Details();
    }
}