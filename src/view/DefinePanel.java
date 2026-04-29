package view;

import javax.swing.*;
import java.awt.*;

public class DefinePanel extends JPanel {
    private JRadioButton productTypeRadio;
    private JRadioButton processTypeRadio;

    private JRadioButton customModeRadio;
    private JRadioButton healthModeRadio;
    private JRadioButton educationModeRadio;

    private JComboBox<String> scenarioComboBox;

    private JButton nextButton;
    private JButton backButton;

    public DefinePanel() {
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(3, 1, 10, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));


        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typePanel.setBorder(BorderFactory.createTitledBorder("2a. Quality Type Selection"));
        productTypeRadio = new JRadioButton("Product Quality");
        processTypeRadio = new JRadioButton("Process Quality");

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(productTypeRadio);
        typeGroup.add(processTypeRadio);
        productTypeRadio.setSelected(true);
        typePanel.add(productTypeRadio);
        typePanel.add(processTypeRadio);

        JPanel modePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        modePanel.setBorder(BorderFactory.createTitledBorder("2b. Mode Selection"));
        customModeRadio = new JRadioButton("Custom");
        healthModeRadio = new JRadioButton("Health");
        educationModeRadio = new JRadioButton("Education");

        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(customModeRadio);
        modeGroup.add(healthModeRadio);
        modeGroup.add(educationModeRadio);
        educationModeRadio.setSelected(true);
        modePanel.add(customModeRadio);
        modePanel.add(healthModeRadio);
        modePanel.add(educationModeRadio);

        JPanel scenarioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        scenarioPanel.setBorder(BorderFactory.createTitledBorder("2c. Scenario Selection"));
        // Şimdilik Education modunun senaryolarını ekliyoruz
        scenarioComboBox = new JComboBox<>(new String[]{"Scenario C - Team Alpha", "Scenario D - Team Beta"});
        scenarioPanel.add(new JLabel("Select Scenario: "));
        scenarioPanel.add(scenarioComboBox);

        formPanel.add(typePanel);
        formPanel.add(modePanel);
        formPanel.add(scenarioPanel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        backButton = new JButton("Back");
        nextButton = new JButton("Next");
        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);

        // Başlık
        JLabel titleLabel = new JLabel("Step 2: Define Quality Dimensions", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        add(titleLabel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JButton getNextButton() { return nextButton; }
    public JButton getBackButton() { return backButton; }
}