package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPanel extends JPanel {

    private float opacity = 1f;

    public LoginPanel() {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        // ================= CONTAINER =================
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(Color.WHITE);

        // ================= TITLE =================
        JLabel title = new JLabel("LOGIN ADMIN HOTEL");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // ================= FORM =================
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBackground(Color.WHITE);

        JLabel userLabel = new JLabel("Username");
        JLabel passLabel = new JLabel("Password");

        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JTextField username = new JTextField(12);
        JPasswordField password = new JPasswordField(12);

        Dimension inputSize = new Dimension(160, 28);
        username.setPreferredSize(inputSize);
        password.setPreferredSize(inputSize);

        JButton login = new JButton("Login");
        login.setPreferredSize(new Dimension(160, 32));
        login.setBackground(new Color(55, 58, 69));
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Segoe UI", Font.BOLD, 14));
        login.setFocusPainted(false);
        login.setCursor(new Cursor(Cursor.HAND_CURSOR));

        form.add(userLabel);
        form.add(username);
        form.add(passLabel);
        form.add(password);
        form.add(new JLabel());
        form.add(login);

        // ================= ADD =================
        container.add(title);
        container.add(form);
        add(container, gbc);

        // ================= AUTO FOCUS =================
        SwingUtilities.invokeLater(username::requestFocusInWindow);

        // ================= LOGIN ACTION =================
        ActionListener loginAction = e -> {
            if (username.getText().equals("admin") &&
                    new String(password.getPassword()).equals("admin")) {

                Timer timer = new Timer(15, null);
                timer.addActionListener(ev -> {
                    opacity -= 0.05f;
                    if (opacity <= 0) {
                        timer.stop();
                        username.setText("");
                        password.setText("");
                        MainFrame.showPage("DASHBOARD");
                    }
                    repaint();
                });
                timer.start();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Username atau password salah");
            }
        };

        login.addActionListener(loginAction);
        username.addActionListener(loginAction);
        password.addActionListener(loginAction);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setComposite(
                AlphaComposite.getInstance(
                        AlphaComposite.SRC_OVER, opacity));
        super.paintComponent(g2);
        g2.dispose();
    }
}
