package view;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    public static CardLayout contentLayout;
    public static JPanel contentPanel;

    public static KamarPanel kamarPanel;
    public static TamuPanel tamuPanel;
    public static ReservasiPanel reservasiPanel;
    public static RiwayatPanel riwayatPanel;

    public DashboardPanel() {
        setLayout(new BorderLayout());

        add(new SidebarPanel(), BorderLayout.WEST);

        contentLayout = new CardLayout();
        contentPanel = new JPanel(contentLayout);

        // ✅ BUAT SEKALI
        kamarPanel = new KamarPanel();
        tamuPanel = new TamuPanel();
        reservasiPanel = new ReservasiPanel();
        riwayatPanel = new RiwayatPanel();

        contentPanel.add(new HomePanel(), "HOME");
        contentPanel.add(kamarPanel, "KAMAR");
        contentPanel.add(tamuPanel, "TAMU");
        contentPanel.add(reservasiPanel, "RESERVASI");
        contentPanel.add(riwayatPanel, "RIWAYAT");

        add(contentPanel, BorderLayout.CENTER);

        contentLayout.show(contentPanel, "HOME");
    }

    public static void showContent(String name) {

        switch (name) {
            case "KAMAR":
                kamarPanel.refresh();
                break;
            case "TAMU":
                tamuPanel.refresh();
                break;
            case "RESERVASI":
                reservasiPanel.refresh();
                break;
            case "RIWAYAT":
                riwayatPanel.refresh();
                break;
        }

        contentLayout.show(contentPanel, name);
    }
}
