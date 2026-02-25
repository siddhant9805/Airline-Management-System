package airline;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import java.sql.*;

public class Add_Customer extends JFrame {

    JTextField passportField, pnrField, addressField, nationalityField,
            nameField, phoneField, flightCodeField;
    JRadioButton maleBtn, femaleBtn;

    public Add_Customer() {

        try { UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel"); }
        catch (Exception ignored) {}

        setTitle("Airline Management System - Add Customer");
        setSize(980, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        Color bg = new Color(245, 248, 250);
        Color primary = new Color(0, 102, 204);
        getContentPane().setBackground(bg);

        // ===== HEADER =====
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(primary);
        topBar.setBounds(0, 0, 980, 85);
        add(topBar);

        JLabel title = new JLabel("ADD CUSTOMER DETAILS", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        topBar.add(title, BorderLayout.CENTER);

        // ===== MAIN SCROLL CONTENT PANEL =====
        JPanel main = new JPanel(null);
        main.setBackground(bg);

        // IMPORTANT: set preferred size (scroll needs this)
        main.setPreferredSize(new Dimension(950, 900));

        // Wrap in scroll pane
        JScrollPane scroll = new JScrollPane(main);
        scroll.setBounds(0, 85, 980, 530);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll);

        // ===== CARD PANEL =====
        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);
        card.setBounds(150, 60, 650, 620);
        card.setBorder(new CompoundBorder(
                new LineBorder(primary, 2, true),
                new EmptyBorder(20, 20, 20, 20)
        ));
        main.add(card);

        // Layout constants
        int labelX = 90;
        int fieldX = 290;
        int y = 40;
        int gap = 60;

        // FLIGHT CODE
        addLabel(card, "FLIGHT CODE *", labelX, y);
        flightCodeField = addField(card, fieldX, y);
        y += gap;

        // PASSPORT
        addLabel(card, "PASSPORT NO *", labelX, y);
        passportField = addField(card, fieldX, y);
        y += gap;

        // PNR
        addLabel(card, "PNR NO *", labelX, y);
        pnrField = addField(card, fieldX, y);
        y += gap;

        // ADDRESS
        addLabel(card, "ADDRESS", labelX, y);
        addressField = addField(card, fieldX, y);
        y += gap;

        // NATIONALITY
        addLabel(card, "NATIONALITY", labelX, y);
        nationalityField = addField(card, fieldX, y);
        y += gap;

        // NAME
        addLabel(card, "NAME *", labelX, y);
        nameField = addField(card, fieldX, y);
        y += gap;

        // GENDER
        addLabel(card, "GENDER *", labelX, y);

        maleBtn = new JRadioButton("MALE");
        femaleBtn = new JRadioButton("FEMALE");
        maleBtn.setBackground(Color.WHITE);
        femaleBtn.setBackground(Color.WHITE);
        maleBtn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        femaleBtn.setFont(new Font("SansSerif", Font.PLAIN, 14));

        maleBtn.setBounds(fieldX, y, 90, 30);
        femaleBtn.setBounds(fieldX + 120, y, 110, 30);

        ButtonGroup bgp = new ButtonGroup();
        bgp.add(maleBtn);
        bgp.add(femaleBtn);

        card.add(maleBtn);
        card.add(femaleBtn);

        y += gap;

        // PHONE
        addLabel(card, "PHONE *", labelX, y);
        phoneField = addField(card, fieldX, y);
        y += gap + 10;

        // BUTTONS (NOW ALWAYS BELOW PHONE)
        JButton saveBtn = new JButton("SAVE CUSTOMER");
        stylePrimaryButton(saveBtn, primary);
        saveBtn.setBounds(220, y, 200, 45);
        card.add(saveBtn);

        JButton clearBtn = new JButton("CLEAR");
        styleSecondaryButton(clearBtn);
        clearBtn.setBounds(430, y, 120, 45);
        card.add(clearBtn);

        // Add extra height so buttons don't clip
        y += 90;
        card.setBounds(150, 60, 650, Math.max(620, y));

        // Adjust main preferred height based on card height
        main.setPreferredSize(new Dimension(950, 60 + card.getHeight() + 80));
        main.revalidate();

        // ===== ACTIONS =====
        clearBtn.addActionListener(e -> clearFields());

        saveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                String passport = passportField.getText().trim();
                String pnr = pnrField.getText().trim();
                String address = addressField.getText().trim();
                String nationality = nationalityField.getText().trim();
                String name = nameField.getText().trim();
                String flightCode = flightCodeField.getText().trim();
                String phone = phoneField.getText().trim();
                String gender = maleBtn.isSelected() ? "Male" : (femaleBtn.isSelected() ? "Female" : "");

                if (flightCode.isEmpty() || passport.isEmpty() || pnr.isEmpty() || name.isEmpty() || phone.isEmpty() || gender.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all required (*) fields.");
                    return;
                }

                try {
                    conn c = new conn();

                    String customerQuery =
                            "INSERT INTO customer(pnr_no,name,address,nationality,gender,phone,passport_no,f_code) VALUES('" +
                                    pnr + "','" + name + "','" + address + "','" +
                                    nationality + "','" + gender + "','" +
                                    phone + "','" + passport + "','" +
                                    flightCode + "')";

                    c.s.executeUpdate(customerQuery);

                    String journeyQuery =
                            "INSERT INTO journey(pnr_no,customer_id,f_code,jny_date,jny_time,src,dst) " +
                            "SELECT c.pnr_no,c.customer_id,f.f_code,CURDATE(),CURTIME(),f.src,f.dst " +
                            "FROM customer c JOIN flight f ON c.f_code=f.f_code " +
                            "WHERE c.pnr_no='" + pnr + "'";

                    c.s.executeUpdate(journeyQuery);

                    JOptionPane.showMessageDialog(null, "Customer Added Successfully ✔");
                    clearFields();

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        setVisible(true);
    }

    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(new Color(40, 40, 40));
        label.setBounds(x, y, 180, 30);
        panel.add(label);
    }

    private JTextField addField(JPanel panel, int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 260, 36);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tf.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 210, 220), 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
        panel.add(tf);
        return tf;
    }

    private void stylePrimaryButton(JButton btn, Color primary) {
        btn.setBackground(primary);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Color hover = new Color(0, 86, 179);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            public void mouseExited(MouseEvent e) { btn.setBackground(primary); }
        });
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setBackground(new Color(33, 37, 41));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void clearFields() {
        flightCodeField.setText("");
        passportField.setText("");
        pnrField.setText("");
        addressField.setText("");
        nationalityField.setText("");
        nameField.setText("");
        phoneField.setText("");
        maleBtn.setSelected(false);
        femaleBtn.setSelected(false);
    }

    public static void main(String[] args) {
        new Add_Customer();
    }
}