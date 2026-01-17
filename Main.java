import javax.swing.SwingUtilities;

import style.UIStyle;
import view.MainFrame;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // 🔥 WAJIB: APPLY STYLE GLOBAL
            UIStyle.applyGlobalStyle();

            // BUKA APLIKASI
            new MainFrame();
        });
    }
}
