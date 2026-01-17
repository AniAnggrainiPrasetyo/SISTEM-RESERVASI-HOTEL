package view;

import controller.HotelController;
import model.*;

import javax.swing.*;
import java.awt.*;

public class ReservasiPanel extends JPanel {

    private JComboBox<Tamu> tamuBox;
    private JComboBox<Kamar> kamarBox;
    private JTextField malamField;
    private JLabel totalLabel;

    public ReservasiPanel() {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Reservasi Kamar", JLabel.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.anchor = GridBagConstraints.WEST;

        tamuBox = new JComboBox<>();
        kamarBox = new JComboBox<>();
        malamField = new JTextField(8);
        totalLabel = new JLabel("Rp 0");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        Dimension fieldSize = new Dimension(200, 30);
        tamuBox.setPreferredSize(fieldSize);
        kamarBox.setPreferredSize(fieldSize);
        malamField.setPreferredSize(new Dimension(100, 30));

        int row = 0;
        addRow(form, c, row++, "Tamu", tamuBox);
        addRow(form, c, row++, "Kamar", kamarBox);
        addRow(form, c, row++, "Jumlah Malam", malamField);
        addRow(form, c, row++, "Total Biaya", totalLabel);

        add(form, BorderLayout.CENTER);

        JButton hitung = new JButton("Hitung");
        JButton pesan = new JButton("Pesan");
        JButton kembali = new JButton("Kembali");

        styleButton(hitung, new Color(90, 90, 90));
        styleButton(pesan, new Color(55, 58, 69));
        styleButton(kembali, new Color(120, 120, 120));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(hitung);
        btnPanel.add(pesan);
        btnPanel.add(kembali);

        add(btnPanel, BorderLayout.SOUTH);

        hitung.addActionListener(e -> hitungTotal());
        pesan.addActionListener(e -> simpanReservasi());
        kembali.addActionListener(e -> DashboardPanel.showContent("MENU"));

        refresh();
    }

    private void addRow(JPanel panel, GridBagConstraints c,
                        int row, String label, Component comp) {
        c.gridx = 0;
        c.gridy = row;
        panel.add(new JLabel(label), c);

        c.gridx = 1;
        panel.add(comp, c);
    }

    private void hitungTotal() {
        try {
            Kamar k = (Kamar) kamarBox.getSelectedItem();
            int malam = Integer.parseInt(malamField.getText());
            totalLabel.setText("Rp " + k.hitungHarga(malam));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Masukkan jumlah malam yang valid!");
        }
    }

    // ================= FIX UTAMA DI SINI =================
    private void simpanReservasi() {
        try {
            Kamar kamar = (Kamar) kamarBox.getSelectedItem();
            Tamu tamu = (Tamu) tamuBox.getSelectedItem();
            int malam = Integer.parseInt(malamField.getText());

            Reservasi r = new Reservasi(tamu, kamar, malam);
            HotelController.reservasiList.add(r);

            // 🔧 FIX: refresh combo kamar (biar kamar hilang dari list)
            refresh();

            JOptionPane.showMessageDialog(this,
                    "Reservasi berhasil!");

            // pindah ke riwayat (panel riwayat sudah pakai reservasiList)
            DashboardPanel.showContent("RIWAYAT");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Data belum lengkap!");
        }
    }

    public void refresh() {
        tamuBox.removeAllItems();
        kamarBox.removeAllItems();

        for (Tamu t : HotelController.tamuList) {
            tamuBox.addItem(t);
        }

        for (Kamar k : HotelController.kamarList) {
            if (k.isTersedia()) {
                kamarBox.addItem(k);
            }
        }

        malamField.setText("");
        totalLabel.setText("Rp 0");
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }
}
