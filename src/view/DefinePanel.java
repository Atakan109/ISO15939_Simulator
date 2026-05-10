package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

//  kalite tipi mod ve senaryo secimi yapilir
public class DefinePanel extends BaseStepPanel {
    private JRadioButton productTypeRadio;
    private JRadioButton processTypeRadio;
    private JRadioButton customModeRadio;
    private JRadioButton healthModeRadio;
    private JRadioButton educationModeRadio;
    private JComboBox<String> scenarioComboBox;

    public DefinePanel() {
        super("Step 2: Define Quality Dimensions");
        buildContent();
    }

    @Override
    protected void buildContent() {
        JPanel formPanel = new JPanel(new GridLayout(3, 1, 10, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // 2a - product/process secimi ButtonGroup ile sadece biri secili olabilir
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

        // 2b - mod secimi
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

        // 2c - senaryo secimi combobox ile tek secim
        JPanel scenarioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        scenarioPanel.setBorder(BorderFactory.createTitledBorder("2c. Scenario Selection"));
        scenarioComboBox = new JComboBox<>();
        updateScenarios();
        scenarioPanel.add(new JLabel("Select Scenario: "));
        scenarioPanel.add(scenarioComboBox);

        // mod degisince senaryolar da degissin
        ActionListener modeListener = e -> updateScenarios();
        customModeRadio.addActionListener(modeListener);
        healthModeRadio.addActionListener(modeListener);
        educationModeRadio.addActionListener(modeListener);

        formPanel.add(typePanel);
        formPanel.add(modePanel);
        formPanel.add(scenarioPanel);

        add(formPanel, BorderLayout.CENTER);
        add(createButtonPanel(true, true), BorderLayout.SOUTH);
    }

    // secili moda gore combobox icerigini guncelle
    private void updateScenarios() {
        scenarioComboBox.removeAllItems();
        if (educationModeRadio.isSelected()) {
            scenarioComboBox.addItem("Scenario C - Team Alpha");
            scenarioComboBox.addItem("Scenario D - Team Beta");
        } else if (healthModeRadio.isSelected()) {
            scenarioComboBox.addItem("Scenario A - Hospital Management");
            scenarioComboBox.addItem("Scenario B - Patient Records");
        } else if (customModeRadio.isSelected()) {
            scenarioComboBox.addItem("Custom Scenario 1");
            scenarioComboBox.addItem("Custom Scenario 2");
        }
    }

    public String getSelectedMode() {
        if (healthModeRadio.isSelected()) return "Health";
        if (educationModeRadio.isSelected()) return "Education";
        return "Custom";
    }

    public String getSelectedScenario() {
        return (String) scenarioComboBox.getSelectedItem();
    }
}