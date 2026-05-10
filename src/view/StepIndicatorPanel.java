package view;

import javax.swing.*;
import java.awt.*;

// ekranin ustunde hangi adimda oldugunu gosteren panel
// tamamlanan adimlara tik isareti koyar, aktif adimi maviye boyar
public class StepIndicatorPanel extends JPanel {
    private JLabel[] stepLabels;
    private String[] stepNames = {"Profile", "Define", "Plan", "Collect", "Analyse"};

    public StepIndicatorPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        stepLabels = new JLabel[stepNames.length];

        for (int i = 0; i < stepNames.length; i++) {
            stepLabels[i] = new JLabel((i + 1) + ". " + stepNames[i]);
            stepLabels[i].setFont(new Font("Arial", Font.PLAIN, 14));
            add(stepLabels[i]);
            if (i < stepNames.length - 1) {
                add(new JLabel("→")); // adimlar arasi ok
            }
        }
        updateStep(0);
    }

    // aktif adima gore label renklerini ve yazisini guncelle
    public void updateStep(int currentStep) {
        for (int i = 0; i < stepLabels.length; i++) {
            if (i < currentStep) {
                // tamamlandi
                stepLabels[i].setText("✓ " + stepNames[i]);
                stepLabels[i].setForeground(new Color(0, 128, 0));
                stepLabels[i].setFont(new Font("Arial", Font.PLAIN, 14));
            } else if (i == currentStep) {
                // su an aktif
                stepLabels[i].setText((i + 1) + ". " + stepNames[i]);
                stepLabels[i].setForeground(Color.BLUE);
                stepLabels[i].setFont(new Font("Arial", Font.BOLD, 16));
            } else {
                // henuz gelmedi
                stepLabels[i].setText((i + 1) + ". " + stepNames[i]);
                stepLabels[i].setForeground(Color.GRAY);
                stepLabels[i].setFont(new Font("Arial", Font.PLAIN, 14));
            }
        }
    }
}