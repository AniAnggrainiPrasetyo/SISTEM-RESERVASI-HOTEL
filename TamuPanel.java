package view;

import controller.HotelController;
import model.Tamu;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TamuPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;

    public TamuPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // ===== TITLE =====
        JLabel title = new JLabel("Data Tamu", JLabel.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{"Nama", "NIK", "Telepon"}, 0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(240, 240, 240));
        table.setSelectionBackground(new Color(220, 230, 250));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // ===== ALIGN =====
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        table.getColumnModel().getColumn(1).setCellRenderer(center); // NIK
        table.getColumnModel().getColumn(2).setCellRenderer(center); // Telp

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(scroll, BorderLayout.CENTER);

        // ===== FORM INPUT =====
        JTextField nama = new JTextField();
        JTextField nik = new JTextField();
        JTextField telp = new JTextField();

        nama.setPreferredSize(new Dimension(160, 30));
        nik.setPreferredSize(new Dimension(140, 30));
        telp.setPreferredSize(new Dimension(140, 30));

        JButton tambah = new JButton("Tambah");
        JButton kembali = new JButton("Kembali");

        styleButton(tambah, new Color(55, 58, 69));
        styleButton(kembali, new Color(90, 90, 90));

        tambah.addActionListener(e -> tambahTamu(nama, nik, telp));
        kembali.addActionListener(e -> DashboardPanel.showContent("MENU"));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        form.setBackground(Color.WHITE);

        form.add(new JLabel("Nama"));
        form.add(nama);
        form.add(new JLabel("NIK"));
        form.add(nik);
        form.add(new JLabel("Telepon"));
        form.add(telp);
        form.add(tambah);
        form.add(kembali);

        add(form, BorderLayout.SOUTH);

        refresh();
    }

    // ===== TAMBAH TAMU =====
    private void tambahTamu(JTextField nama, JTextField nik, JTextField telp) {
        if (nama.getText().isEmpty() || nik.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nama dan NIK wajib diisi!");
            return;
        }

        HotelController.tamuList.add(
                new Tamu(nama.getText(), nik.getText(), telp.getText())
        );

        nama.setText("");
        nik.setText("");
        telp.setText("");
        refresh();
    }

    // ===== REFRESH DATA =====
    public void refresh() {
        model.setRowCount(0);

        for (Tamu t : HotelController.tamuList) {
            model.addRow(new Object[]{
                    t.getNama(),
                    t.getNik(),
                    t.getTelp()
            });
        }

        if (table.getRowCount() > 0) {
            table.setRowSelectionInterval(0, 0);
        }
    }

    // ===== BUTTON STYLE =====
    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }
}
