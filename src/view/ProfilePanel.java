package view;

import javax.swing.*;
import java.awt.*;

//  kullanici bilgileri alinir
public class ProfilePanel extends BaseStepPanel {
    private JTextField usernameField;
    private JTextField schoolField;
    private JTextField sessionField;

    public ProfilePanel() {
        super("Step 1: Profile");
        buildContent();
    }

    @Override
    protected void buildContent() {
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        formPanel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        formPanel.add(usernameField);

        formPanel.add(new JLabel("School:"));
        schoolField = new JTextField();
        formPanel.add(schoolField);

        formPanel.add(new JLabel("Session Name:"));
        sessionField = new JTextField();
        formPanel.add(sessionField);

        add(formPanel, BorderLayout.CENTER);
        add(createButtonPanel(false, true), BorderLayout.SOUTH);
    }

    // alanlar bos mu kontrol et  bossa uyari goster
    public boolean validateFields() {
        if (usernameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter your username to continue.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (schoolField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter your school name to continue.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (sessionField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a session name to continue.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}