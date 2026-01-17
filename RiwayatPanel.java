package view;

import controller.HotelController;
import model.Reservasi;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RiwayatPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;

    public RiwayatPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Riwayat Reservasi", JLabel.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Tamu", "Kamar", "Malam", "Total", "Status"}, 0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        table.getColumnModel().getColumn(1).setCellRenderer(center);
        table.getColumnModel().getColumn(2).setCellRenderer(center);
        table.getColumnModel().getColumn(3).setCellRenderer(center);
        table.getColumnModel().getColumn(4).setCellRenderer(statusRenderer());

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton checkout = new JButton("Check Out");
        JButton kembali = new JButton("Kembali");

        styleButton(checkout, new Color(180, 50, 50));
        styleButton(kembali, new Color(90, 90, 90));

        checkout.addActionListener(e -> checkout());
        kembali.addActionListener(e -> DashboardPanel.showContent("MENU"));

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Color.WHITE);
        bottom.add(checkout);
        bottom.add(kembali);

        add(bottom, BorderLayout.SOUTH);

        refresh();
    }

    private void checkout() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data reservasi terlebih dahulu!");
            return;
        }

        Reservasi r = HotelController.reservasiList.get(row);

        if (!r.isAktif()) {
            JOptionPane.showMessageDialog(this,
                    "Reservasi sudah selesai!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin check out?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            r.checkout();
            JOptionPane.showMessageDialog(this,
                    "Check out berhasil");
            refresh();
        }
    }

    public void refresh() {
        model.setRowCount(0);

        for (Reservasi r : HotelController.reservasiList) {
            model.addRow(new Object[]{
                    r.getTamu().getNama(),
                    r.getKamar().getNomor(),
                    r.getMalam(),
                    "Rp " + (int) r.getTotal(),
                    r.isAktif() ? "Aktif" : "Selesai"
            });
        }
    }

    private DefaultTableCellRenderer statusRenderer() {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int col) {

                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, col);

                lbl.setHorizontalAlignment(JLabel.CENTER);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));

                if ("Aktif".equals(value)) {
                    lbl.setForeground(new Color(0, 128, 0));
                } else {
                    lbl.setForeground(new Color(150, 150, 150));
                }
                return lbl;
            }
        };
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }
}
