package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JPanel cardPanel;
    private CardLayout cardLayout;

    public MainFrame() {
        setTitle("ISO 15939 Measurement Process Simulator");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        ProfilePanel profilePanel = new ProfilePanel();
        profilePanel.getNextButton().addActionListener(e -> {
            if (profilePanel.validateFields()) {
                cardLayout.next(cardPanel);
            }
        });

        DefinePanel definePanel = new DefinePanel();
        definePanel.getNextButton().addActionListener(e -> cardLayout.next(cardPanel));
        definePanel.getBackButton().addActionListener(e -> cardLayout.previous(cardPanel));

        PlanPanel planPanel = new PlanPanel();
        planPanel.getNextButton().addActionListener(e -> cardLayout.next(cardPanel));
        planPanel.getBackButton().addActionListener(e -> cardLayout.previous(cardPanel));

        JPanel collectPlaceholder = new JPanel(new GridBagLayout());
        collectPlaceholder.add(new JLabel("Step 4: Collect Data"));

        JPanel analysePlaceholder = new JPanel(new GridBagLayout());
        analysePlaceholder.add(new JLabel("Step 5: Analyse Results"));

        cardPanel.add(profilePanel, "Profile");
        cardPanel.add(definePanel, "Define");
        cardPanel.add(planPanel, "Plan");
        cardPanel.add(collectPlaceholder, "Collect");
        cardPanel.add(analysePlaceholder, "Analyse");

        add(cardPanel, BorderLayout.CENTER);
    }
}