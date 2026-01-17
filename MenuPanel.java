package view;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {

    public MenuPanel() {
        setLayout(new GridLayout(5,1,20,20));
        setBorder(BorderFactory.createEmptyBorder(150,400,150,400));

        JButton kamar = new JButton("Kelola Kamar");
        JButton tamu = new JButton("Data Tamu");
        JButton reservasi = new JButton("Reservasi");
        JButton keluar = new JButton("Logout");
        JButton riwayat = new JButton("Riwayat Reservasi");

        kamar.addActionListener(e -> MainFrame.showPage("KAMAR"));
        tamu.addActionListener(e -> MainFrame.showPage("TAMU"));
        reservasi.addActionListener(e -> MainFrame.showPage("RESERVASI"));
        riwayat.addActionListener(e -> MainFrame.showPage("RIWAYAT"));

        keluar.addActionListener(e -> {
            int pilih = JOptionPane.showConfirmDialog(
                    this, "Logout?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);
            if (pilih == JOptionPane.YES_OPTION) {
                MainFrame.showPage("LOGIN");
            }
        });

        add(kamar);
        add(tamu);
        add(reservasi);
        add(riwayat);
        add(keluar);
    }
}
