package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public static CardLayout cardLayout;
    public static JPanel mainPanel;

    public MainFrame() {
        setTitle("Sistem Reservasi Hotel");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // PANEL UTAMA
        LoginPanel loginPanel = new LoginPanel();
        DashboardPanel dashboardPanel = new DashboardPanel();

        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(dashboardPanel, "DASHBOARD");

        add(mainPanel);

        cardLayout.show(mainPanel, "LOGIN");

        setVisible(true);
    }

    public static void showPage(String page) {
        cardLayout.show(mainPanel, page);
    }
}
