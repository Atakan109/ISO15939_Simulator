package view;

import model.Dimension;
import model.Metric;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

//  ham veriler ve hesaplanan skorlar gosterilir
public class CollectPanel extends BaseStepPanel {
    private JTable collectTable;
    private DefaultTableModel tableModel;
    private List<Dimension> dimensions; // analyse panele gondermek icin sakliyoruz

    public CollectPanel() {
        super("Step 4: Collect Data");
        buildContent();
    }

    @Override
    protected void buildContent() {
        String[] columnNames = {"Metric", "Direction", "Range", "Value", "Score (1-5)", "Coeff / Unit"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        collectTable = new JTable(tableModel);
        collectTable.setRowHeight(25);
        collectTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(collectTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(scrollPane, BorderLayout.CENTER);
        add(createButtonPanel(true, true), BorderLayout.SOUTH);
    }

    // senaryodaki metrikleri tabloya ekle skor otomatik hesaplaniyor
    public void loadScenario(List<Dimension> dimensions) {
        this.dimensions = dimensions;
        tableModel.setRowCount(0);
        for (Dimension dim : dimensions) {
            for (Metric m : dim.getMetrics()) {
                Object[] row = {m.getName(), m.getDirection(), m.getRange(), m.getRawValue(), m.calculateScore(), (int) m.getCoefficient() + " / " + m.getUnit()};
                tableModel.addRow(row);
            }
        }
    }

    public List<Dimension> getDimensions() { return dimensions; }
}