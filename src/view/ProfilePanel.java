package view;

import javax.swing.*;
import java.awt.*;

public class ProfilePanel extends JPanel {
    private JTextField usernameField;
    private JTextField schoolField;
    private JTextField sessionField;
    private JButton nextButton;

    public ProfilePanel() {
        setLayout(new BorderLayout());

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

        nextButton = new JButton("Next");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(nextButton);

        JLabel titleLabel = new JLabel("Step 1: Profile", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        add(titleLabel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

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

    public JButton getNextButton() {
        return nextButton;
    }
}