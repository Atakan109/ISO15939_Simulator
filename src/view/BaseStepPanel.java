package view;

import javax.swing.*;
import java.awt.*;

// tum step panellerinin miras aldigi abstract sinif
// ortak title, butonlar ve layout burda tanimlaniyor
public abstract class BaseStepPanel extends JPanel {
    protected JButton nextButton;
    protected JButton backButton;
    protected JLabel titleLabel;

    public BaseStepPanel(String title) {
        setLayout(new BorderLayout());

        // her panelde ust kisimda baslik var
        titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);
    }

    // alt siniflar kendi icerigini bu metotla olusturuyor
    protected abstract void buildContent();

    // back ve next butonlarini olusturur  gerekirse birini gizler
    protected JPanel createButtonPanel(boolean showBack, boolean showNext) {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        if (showBack) {
            backButton = new JButton("Back");
            buttonPanel.add(backButton);
        }
        if (showNext) {
            nextButton = new JButton("Next");
            buttonPanel.add(nextButton);
        }
        return buttonPanel;
    }

    public JButton getNextButton() { return nextButton; }
    public JButton getBackButton() { return backButton; }
}