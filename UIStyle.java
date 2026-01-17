package style;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class UIStyle {

    // ======================
    // WARNA GLOBAL
    // ======================
    public static final Color BG = Color.WHITE;
    public static final Color PRIMARY = new Color(55, 58, 69);
    public static final Color TEXT_GRAY = new Color(130, 130, 130);
    public static final Color BORDER = new Color(210, 210, 210);

    // ======================
    // FONT GLOBAL
    // ======================
    public static final Font TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font SUBTITLE = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font INPUT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font BUTTON = new Font("Segoe UI", Font.BOLD, 14);

    // ======================
    // UKURAN DEFAULT
    // ======================
    public static final Dimension INPUT_SIZE = new Dimension(280, 36);

    // ======================
    // BORDER STYLE
    // ======================
    public static Border underline() {
        return BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER);
    }

    // ======================
    // STYLE INPUT
    // ======================
    public static void styleInput(JTextField field) {
        field.setFont(INPUT);
        field.setBorder(underline());
        field.setMaximumSize(INPUT_SIZE);
        field.setBackground(BG);
        field.setForeground(Color.BLACK);
        field.setCaretColor(Color.BLACK);
    }

    // OVERLOAD UNTUK PASSWORD
    public static void styleInput(JPasswordField field) {
        field.setFont(INPUT);
        field.setBorder(underline());
        field.setMaximumSize(INPUT_SIZE);
        field.setBackground(BG);
        field.setForeground(Color.BLACK);
        field.setCaretColor(Color.BLACK);
    }

    // ======================
    // STYLE BUTTON
    // ======================
    public static void styleButton(JButton btn) {
        btn.setBackground(PRIMARY);
        btn.setForeground(Color.WHITE);
        btn.setFont(BUTTON);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
    }

    // ======================
    // STYLE LABEL
    // ======================
    public static void styleLabel(JLabel lbl) {
        lbl.setFont(INPUT);
        lbl.setForeground(Color.BLACK);
    }

    // ======================
    // APPLY GLOBAL STYLE
    // ======================
    public static void applyGlobalStyle() {

        UIManager.put("Panel.background", BG);

        UIManager.put("Label.font", INPUT);
        UIManager.put("Label.foreground", Color.BLACK);

        UIManager.put("Button.font", BUTTON);
        UIManager.put("Button.background", PRIMARY);
        UIManager.put("Button.foreground", Color.WHITE);

        UIManager.put("TextField.font", INPUT);
        UIManager.put("PasswordField.font", INPUT);

        UIManager.put("Table.font", INPUT);
        UIManager.put("Table.rowHeight", 28);
        UIManager.put("TableHeader.font", BUTTON);
    }
}
