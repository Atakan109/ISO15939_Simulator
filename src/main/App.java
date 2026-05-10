package main;

import view.MainFrame;
import javax.swing.SwingUtilities;

// uygulamayi baslatan ana sinif
public class App {
    public static void main(String[] args) {
        // swing thread-safe olsun diye invokeLater kullandim
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}