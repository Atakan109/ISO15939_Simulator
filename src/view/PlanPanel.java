package view;

import model.Dimension;
import model.Metric;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

//  secilen senaryonun metriklerini tablo olarak gosterir (read-only)
public class PlanPanel extends BaseStepPanel {
    private JTable metricsTable;
    private DefaultTableModel tableModel;

    public PlanPanel() {
        super("Step 3: Plan Measurement");
        buildContent();
    }

    @Override
    protected void buildContent() {
        String[] columnNames = {"Dimension", "Metric", "Coeff", "Direction", "Range", "Unit"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tablo duzenlenemez
            }
        };

        metricsTable = new JTable(tableModel);
        metricsTable.setRowHeight(25);
        metricsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(metricsTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(scrollPane, BorderLayout.CENTER);
        add(createButtonPanel(true, true), BorderLayout.SOUTH);
    }

    // gelen dimension listesinden tabloyu doldur
    // ilk metrikte dimension adini goster sonrakilerde bos birak
    public void loadScenario(List<Dimension> dimensions) {
        tableModel.setRowCount(0);
        for (Dimension dim : dimensions) {
            boolean firstMetric = true;
            for (Metric m : dim.getMetrics()) {
                String dimLabel = firstMetric ? dim.getName() + " (" + (int) dim.getDimensionCoefficient() + ")" : "";
                Object[] row = {dimLabel, m.getName(), (int) m.getCoefficient(), m.getDirection(), m.getRange(), m.getUnit()};
                tableModel.addRow(row);
                firstMetric = false;
            }
        }
    }
}