package airline;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public Login() {

        // Modern Look
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Airline Management System - Login");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(245,248,250));

        // ===== HEADER BAR =====
        JPanel topBar = new JPanel();
        topBar.setBackground(new Color(0,102,204));
        topBar.setBounds(0,0,500,80);
        topBar.setLayout(new BorderLayout());
        add(topBar);

        JLabel title = new JLabel("AIRLINE MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title, BorderLayout.CENTER);

        // ===== LOGIN PANEL (Card Style) =====
        JPanel loginPanel = new JPanel();
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBounds(70,120,350,220);
        loginPanel.setLayout(null);
        loginPanel.setBorder(BorderFactory.createLineBorder(new Color(0,102,204),2));
        add(loginPanel);

        JLabel loginLabel = new JLabel("LOGIN");
        loginLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        loginLabel.setBounds(140,10,100,30);
        loginPanel.add(loginLabel);

        // USERNAME
        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(40,60,100,25);
        loginPanel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(140,60,150,25);
        loginPanel.add(usernameField);

        // PASSWORD
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(40,100,100,25);
        loginPanel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(140,100,150,25);
        loginPanel.add(passwordField);

        // LOGIN BUTTON
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(110,150,120,35);
        loginBtn.setBackground(new Color(0,102,204));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginPanel.add(loginBtn);

        // LOGIN ACTION
        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String username = usernameField.getText().trim();
                String password = new String(passwordField.getPassword()).trim();

                if(username.equals("") || password.equals("")){
                    JOptionPane.showMessageDialog(null,"Please enter username and password");
                    return;
                }

                try {
                    conn c = new conn();

                    String query = "SELECT * FROM login WHERE username='"
                            + username + "' AND password='" + password + "'";

                    ResultSet rs = c.s.executeQuery(query);

                    if(rs.next()){
                        JOptionPane.showMessageDialog(null,"Login Successful");
                        new MainframeModern();
                        setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(null,"Invalid Username or Password");
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}