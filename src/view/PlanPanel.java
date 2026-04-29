package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PlanPanel extends JPanel {
    private JTable metricsTable;
    private JButton nextButton;
    private JButton backButton;

    public PlanPanel() {
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Step 3: Plan Measurement", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        String[] columnNames = {"Dimension", "Metric", "Coeff", "Direction", "Range", "Unit"};

        Object[][] data = {
                {"Usability (25)", "SUS score", 50, "Higher↑", "0-100", "points"},
                {"", "Onboarding time", 50, "Lower↓", "0-60", "min"},
                {"Perf. Efficiency (20)", "Video start time", 50, "Lower↓", "0-15", "sec"},
                {"", "Concurrent exams", 50, "Higher↑", "0-600", "users"},
                {"Accessibility (20)", "WCAG compliance", 50, "Higher↑", "0-100", "%"},
                {"", "Screen reader score", 50, "Higher↑", "0-100", "%"},
                {"Reliability (20)", "Uptime", 50, "Higher↑", "95-100", "%"},
                {"", "MTTR", 50, "Lower↓", "0-120", "min"},
                {"Func. Suitability (15)", "Feature completion", 50, "Higher↑", "0-100", "%"},
                {"", "Assignment submit rate", 50, "Higher↑", "0-100", "%"}
        };

        DefaultTableModel tableModel = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        metricsTable = new JTable(tableModel);
        metricsTable.setRowHeight(25);
        metricsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(metricsTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        backButton = new JButton("Back");
        nextButton = new JButton("Next");
        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);

        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JButton getNextButton() { return nextButton; }
    public JButton getBackButton() { return backButton; }
}