package view;

import controller.HotelController;
import model.Reservasi;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HomePanel extends JPanel {

    private DefaultTableModel model;

    public HomePanel() {
        setLayout(new BorderLayout(20,20));
        setBackground(new Color(245,246,250));
        setBorder(new EmptyBorder(20,20,20,20));

        // ===== HEADER =====
        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        add(title, BorderLayout.NORTH);

        // ===== CARD SECTION =====
        JPanel cards = new JPanel(new GridLayout(1,3,20,20));
        cards.setOpaque(false);

        cards.add(createCard("Total Kamar",
                String.valueOf(HotelController.kamarList.size())));

        cards.add(createCard("Reservasi Aktif",
                String.valueOf(
                        HotelController.reservasiList.stream()
                                .filter(Reservasi::isAktif).count()
                )));

        cards.add(createCard("Kamar Tersedia",
                String.valueOf(
                        HotelController.kamarList.stream()
                                .filter(k -> k.isTersedia()).count()
                )));

        add(cards, BorderLayout.CENTER);

        // ===== BOTTOM SECTION =====
        JPanel bottom = new JPanel(new BorderLayout(20,20));
        bottom.setOpaque(false);

        bottom.add(adminCard(), BorderLayout.WEST);
        bottom.add(riwayatMini(), BorderLayout.CENTER);

        add(bottom, BorderLayout.SOUTH);
    }

    // ================= CARD =================
    private JPanel createCard(String title, String value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220)),
                new EmptyBorder(15,15,15,15)
        ));

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel v = new JLabel(value);
        v.setFont(new Font("Segoe UI", Font.BOLD, 30));

        card.add(t, BorderLayout.NORTH);
        card.add(v, BorderLayout.CENTER);
        return card;
    }

    // ================= ADMIN CARD =================
    private JPanel adminCard() {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(250,200));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220)),
                new EmptyBorder(15,15,15,15)
        ));

        JLabel icon = new JLabel("🏨", JLabel.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel name = new JLabel("ADMIN HOTEL");
        name.setFont(new Font("Segoe UI", Font.BOLD, 16));
        name.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel role = new JLabel("Administrator");
        role.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        role.setForeground(Color.GRAY);
        role.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(icon);
        card.add(Box.createVerticalStrut(10));
        card.add(name);
        card.add(role);

        return card;
    }

    // ================= MINI RIWAYAT =================
    private JPanel riwayatMini() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220)),
                new EmptyBorder(10,10,10,10)
        ));

        JLabel title = new JLabel("Riwayat Reservasi Terbaru");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        panel.add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Tamu", "Kamar", "Status"}, 0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scroll = new JScrollPane(table);
        panel.add(scroll, BorderLayout.CENTER);

        refresh();
        return panel;
    }

    private void refresh() {
        model.setRowCount(0);
        int count = 0;

        for (int i = HotelController.reservasiList.size() - 1; i >= 0; i--) {
            Reservasi r = HotelController.reservasiList.get(i);
            model.addRow(new Object[]{
                    r.getTamu().getNama(),
                    r.getKamar().getNomor(),
                    r.isAktif() ? "Aktif" : "Selesai"
            });
            count++;
            if (count == 5) break;
        }
    }
}
