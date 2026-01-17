package view;

import javax.swing.*;
import java.awt.*;

public class SidebarPanel extends JPanel {

    public SidebarPanel() {
        setPreferredSize(new Dimension(220, 0));
        setBackground(new Color(55, 58, 69));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        // ===== MENU ATAS =====
        JPanel menu = new JPanel(new GridLayout(5, 1, 0, 10));
        menu.setOpaque(false);

        menu.add(menuButton("Dashboard", "HOME"));
        menu.add(menuButton("Kelola Kamar", "KAMAR"));
        menu.add(menuButton("Data Tamu", "TAMU"));
        menu.add(menuButton("Reservasi", "RESERVASI"));
        menu.add(menuButton("Riwayat", "RIWAYAT"));

        // ===== LOGOUT =====
        JPanel bottom = new JPanel(new GridLayout(1, 1));
        bottom.setOpaque(false);
        bottom.add(menuButton("Logout", "LOGIN"));

        add(menu, BorderLayout.NORTH);
        add(bottom, BorderLayout.SOUTH);
    }

    private JButton menuButton(String text, String page) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(55, 58, 69));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addActionListener(e -> {
            if (page.equals("LOGIN")) {
                MainFrame.showPage("LOGIN");
            } else {
                DashboardPanel.showContent(page);
            }
        });

        return btn;
    }
}
