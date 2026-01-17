package view;

import controller.HotelController;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KamarPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;

    public KamarPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // ===== TITLE =====
        JLabel title = new JLabel("Kelola Kamar", JLabel.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // ===== TABLE MODEL =====
        model = new DefaultTableModel(
                new String[]{"Nomor", "Tipe", "Harga / Malam", "Status"}, 0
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

        // ===== ALIGN COLUMN =====
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        table.getColumnModel().getColumn(0).setCellRenderer(center); // nomor
        table.getColumnModel().getColumn(2).setCellRenderer(center); // harga
        table.getColumnModel().getColumn(3).setCellRenderer(center); // status

        // ===== STATUS COLOR =====
        table.getColumnModel().getColumn(3).setCellRenderer(
                new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table, Object value, boolean selected,
                            boolean focus, int row, int col) {

                        JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                                table, value, selected, focus, row, col);

                        lbl.setHorizontalAlignment(JLabel.CENTER);
                        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));

                        if ("Tersedia".equals(value)) {
                            lbl.setForeground(new Color(0, 128, 0));
                        } else {
                            lbl.setForeground(new Color(180, 50, 50));
                        }
                        return lbl;
                    }
                }
        );

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(scroll, BorderLayout.CENTER);

        // ===== FORM TAMBAH =====
        JTextField nomor = new JTextField();
        JComboBox<String> tipe = new JComboBox<>(new String[]{"Standard", "Deluxe"});

        nomor.setPreferredSize(new Dimension(120, 30));
        tipe.setPreferredSize(new Dimension(120, 30));

        JButton tambah = new JButton("Tambah");
        JButton kembali = new JButton("Kembali");

        styleButton(tambah, new Color(55, 58, 69));
        styleButton(kembali, new Color(90, 90, 90));

        tambah.addActionListener(e -> tambahKamar(nomor, tipe));
        kembali.addActionListener(e -> DashboardPanel.showContent("MENU"));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        form.setBackground(Color.WHITE);
        form.add(new JLabel("Nomor"));
        form.add(nomor);
        form.add(new JLabel("Tipe"));
        form.add(tipe);
        form.add(tambah);
        form.add(kembali);

        add(form, BorderLayout.SOUTH);

        refresh();
    }

    // ===== TAMBAH KAMAR =====
    private void tambahKamar(JTextField nomor, JComboBox<String> tipe) {
        if (nomor.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nomor kamar wajib diisi!");
            return;
        }

        int no = Integer.parseInt(nomor.getText());

        if (tipe.getSelectedItem().equals("Standard")) {
            HotelController.kamarList.add(new StandardRoom(no));
        } else {
            HotelController.kamarList.add(new DeluxeRoom(no));
        }

        nomor.setText("");
        refresh();
    }

    // ===== LOAD DATA =====
    public void refresh() {
        model.setRowCount(0);

        for (Kamar k : HotelController.kamarList) {
            model.addRow(new Object[]{
                    k.getNomor(),
                    k.getTipe(),
                    "Rp " + (int) k.getHarga(),
                    k.isTersedia() ? "Tersedia" : "Terisi"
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
