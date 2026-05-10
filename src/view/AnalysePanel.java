package view;

import model.Dimension;
import javax.swing.*;
import java.awt.*;
import java.util.List;

//   sonuclari gosterir: progress bar + radar chart + gap analysis
public class AnalysePanel extends BaseStepPanel {
    private JPanel progressPanel;
    private RadarChartPanel radarChart;
    private JTextArea gapAnalysisArea;

    public AnalysePanel() {
        super("Step 5: Analyse Results");
        buildContent();
    }

    @Override
    protected void buildContent() {
        // 5a - dimension skorlarini bar olarak goster
        progressPanel = new JPanel();
        progressPanel.setLayout(new BoxLayout(progressPanel, BoxLayout.Y_AXIS));
        progressPanel.setBorder(BorderFactory.createTitledBorder("5a. Dimension-Based Weighted Average"));

        // 5b - radar chart
        radarChart = new RadarChartPanel();

        // 5c - gap analysis
        gapAnalysisArea = new JTextArea(5, 40);
        gapAnalysisArea.setEditable(false);
        gapAnalysisArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JPanel gapPanel = new JPanel(new BorderLayout());
        gapPanel.setBorder(BorderFactory.createTitledBorder("5c. Gap Analysis"));
        gapPanel.add(new JScrollPane(gapAnalysisArea), BorderLayout.CENTER);

        // ust: solda progress barlar, sagda radar chart
        JPanel topPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        topPanel.add(new JScrollPane(progressPanel));
        topPanel.add(radarChart);

        // alt: gap analysis
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        centerPanel.add(topPanel);
        centerPanel.add(gapPanel);

        add(centerPanel, BorderLayout.CENTER);
        add(createButtonPanel(true, false), BorderLayout.SOUTH);
    }

    // dimension verisiyle tum analiz ekranini guncelle
    public void updateAnalysis(List<Dimension> dimensions) {
        progressPanel.removeAll();

        Dimension lowestDimension = dimensions.get(0);
        double lowestScore = lowestDimension.calculateDimensionScore();

        for (Dimension dim : dimensions) {
            double score = dim.calculateDimensionScore();

            // en dusuk skoru follow
            if (score < lowestScore) {
                lowestScore = score;
                lowestDimension = dim;
            }

            JPanel itemPanel = new JPanel(new BorderLayout());
            itemPanel.setMaximumSize(new java.awt.Dimension(700, 40));

            String label = dim.getName() + " (Coeff: " + (int) dim.getDimensionCoefficient() + ") - Score: " + String.format("%.1f", score);
            itemPanel.add(new JLabel(label), BorderLayout.NORTH);

            JProgressBar bar = new JProgressBar(0, 50);
            bar.setValue((int) (score * 10));
            bar.setStringPainted(true);
            bar.setString(String.format("%.1f", score) + " / 5.0");
            bar.setForeground(getBarColor(score));
            itemPanel.add(bar, BorderLayout.CENTER);

            progressPanel.add(itemPanel);
            progressPanel.add(Box.createVerticalStrut(10));
        }

        // radar charti guncelle
        radarChart.setDimensions(dimensions);

        // gap analysis hesapla
        double gapValue = 5.0 - lowestScore;
        String level = getQualityLevel(lowestScore);

        StringBuilder gapText = new StringBuilder();
        gapText.append("Lowest Dimension: ").append(lowestDimension.getName()).append("\n");
        gapText.append("Score: ").append(String.format("%.1f", lowestScore)).append("\n");
        gapText.append("Gap Value: ").append(String.format("%.1f", gapValue)).append("\n");
        gapText.append("Quality Level: ").append(level).append("\n");
        gapText.append("Note: This dimension has the lowest score and requires the most improvement.");

        gapAnalysisArea.setText(gapText.toString());
        revalidate();
        repaint();
    }

    // skora gore bar rengi
    private Color getBarColor(double score) {
        if (score >= 4.0) return Color.GREEN;
        if (score >= 3.0) return Color.ORANGE;
        return Color.RED;
    }

    private String getQualityLevel(double score) {
        if (score >= 4.5) return "Excellent";
        if (score >= 3.5) return "Good";
        if (score >= 2.5) return "Needs Improvement";
        return "Poor";
    }
}