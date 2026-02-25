package airline;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainframeModern extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);

    // Theme
    private final Color primary = new Color(0, 102, 204);
    private final Color bg = new Color(245, 248, 250);
    private final Color sidebarBg = Color.WHITE;

    public MainframeModern() {
        try { UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel"); } catch (Exception ignored) {}

        setTitle("Airline Reservation Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(bg);
        setContentPane(root);

        // ===== TOP BAR =====
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(primary);
        top.setBorder(new EmptyBorder(14, 18, 14, 18));
        root.add(top, BorderLayout.NORTH);

        JLabel title = new JLabel("AIRLINE MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        top.add(title, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        styleTopButton(logoutBtn);
        logoutBtn.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });
        top.add(logoutBtn, BorderLayout.EAST);

        // ===== SIDEBAR =====
        JPanel sidebar = new JPanel();
        sidebar.setBackground(sidebarBg);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(18, 14, 18, 14));
        sidebar.setPreferredSize(new Dimension(230, 0));
        root.add(sidebar, BorderLayout.WEST);

        JLabel nav = new JLabel("Navigation");
        nav.setFont(new Font("SansSerif", Font.BOLD, 14));
        nav.setBorder(new EmptyBorder(0, 6, 10, 0));
        sidebar.add(nav);

        JButton btnDashboard = sidebarBtn("Dashboard");
        JButton btnFlights   = sidebarBtn("Flight Info");
        JButton btnCustomer  = sidebarBtn("Add Customer");
        JButton btnJourney   = sidebarBtn("Journey Details");
        JButton btnPayment   = sidebarBtn("Payment");
        JButton btnCancel    = sidebarBtn("Cancellation");

        sidebar.add(btnDashboard);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(btnFlights);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(btnCustomer);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(btnJourney);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(btnPayment);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(btnCancel);
        sidebar.add(Box.createVerticalGlue());

        // ===== CONTENT (Cards) =====
        content.setBackground(bg);
        content.setBorder(new EmptyBorder(18, 18, 18, 18));
        root.add(content, BorderLayout.CENTER);

        // Dashboard panel (simple modern landing)
        content.add(makeDashboard(), "dashboard");

        // You can embed panels here OR open your old frames
        // Best: convert screens into JPanel. For now, we'll open old screens as frames.
        content.add(makeInfoPanel("Flight Info screen will open in a window."), "flights");
        content.add(makeInfoPanel("Add Customer screen will open in a window."), "customer");
        content.add(makeInfoPanel("Journey Details screen will open in a window."), "journey");
        content.add(makeInfoPanel("Payment screen will open in a window."), "payment");
        content.add(makeInfoPanel("Cancellation screen will open in a window."), "cancel");

        // Button actions
        btnDashboard.addActionListener(e -> cardLayout.show(content, "dashboard"));

        btnFlights.addActionListener(e -> {
            cardLayout.show(content, "flights");
            new Flight_Information(); // open your existing
        });

        btnCustomer.addActionListener(e -> {
            cardLayout.show(content, "customer");
            new Add_Customer();
        });

        btnJourney.addActionListener(e -> {
            cardLayout.show(content, "journey");
            new Journey_Details();
        });

        btnPayment.addActionListener(e -> {
            cardLayout.show(content, "payment");
            new Payment_Details();
        });

        btnCancel.addActionListener(e -> {
            cardLayout.show(content, "cancel");
            new Cancellation();
        });

        cardLayout.show(content, "dashboard");
        setVisible(true);
    }

    private JPanel makeDashboard() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bg);

        JLabel h = new JLabel("Dashboard");
        h.setFont(new Font("SansSerif", Font.BOLD, 22));
        panel.add(h, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1, 3, 16, 16));
        cards.setBackground(bg);
        cards.setBorder(new EmptyBorder(18, 0, 0, 0));

        cards.add(statCard("Flights", "View all flights"));
        cards.add(statCard("Bookings", "Customers & journeys"));
        cards.add(statCard("Payments", "Paid / Cancelled"));

        panel.add(cards, BorderLayout.CENTER);
        return panel;
    }

    private JPanel statCard(String title, String subtitle) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 228, 238), 1, true),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JLabel t = new JLabel(title);
        t.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel s = new JLabel(subtitle);
        s.setFont(new Font("SansSerif", Font.PLAIN, 13));
        s.setForeground(new Color(90, 90, 90));

        p.add(t);
        p.add(Box.createVerticalStrut(6));
        p.add(s);
        return p;
    }

    private JPanel makeInfoPanel(String text) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(bg);
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 14));
        p.add(l);
        return p;
    }

    private JButton sidebarBtn(String text) {
        JButton b = new JButton(text);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        b.setBackground(new Color(248, 250, 252));
        b.setForeground(new Color(20, 20, 20));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        return b;
    }

    private void styleTopButton(JButton b) {
        b.setBackground(new Color(255, 255, 255, 40));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
    }

    public static void main(String[] args) {
        new MainframeModern();
    }
}