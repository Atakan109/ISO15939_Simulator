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

        JPanel profilePanel = new JPanel();
        profilePanel.add(new JLabel("Step 1: Profile Screen"));

        JPanel definePanel = new JPanel();
        definePanel.add(new JLabel("Step 2: Define Quality Dimensions Screen"));

        JPanel planPanel = new JPanel();
        planPanel.add(new JLabel("Step 3: Plan Measurement Screen"));

        JPanel collectPanel = new JPanel();
        collectPanel.add(new JLabel("Step 4: Collect Data Screen"));

        JPanel analysePanel = new JPanel();
        analysePanel.add(new JLabel("Step 5: Analyse Screen"));

        cardPanel.add(profilePanel, "Profile");
        cardPanel.add(definePanel, "Define");
        cardPanel.add(planPanel, "Plan");
        cardPanel.add(collectPanel, "Collect");
        cardPanel.add(analysePanel, "Analyse");

        JButton nextButton = new JButton("Geçici NEXT Butonu.");
        nextButton.addActionListener(e -> cardLayout.next(cardPanel));

        add(cardPanel, BorderLayout.CENTER);
        add(nextButton, BorderLayout.SOUTH);
    }
}