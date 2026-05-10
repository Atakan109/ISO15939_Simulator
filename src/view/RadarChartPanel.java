package view;

import model.Dimension;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.util.List;

// Graphics2D ile radar chart cizen panel
public class RadarChartPanel extends JPanel {
    private List<Dimension> dimensions;

    public RadarChartPanel() {
        setPreferredSize(new java.awt.Dimension(300, 300));
        setBorder(BorderFactory.createTitledBorder("5b. Radar Chart"));
    }

    public void setDimensions(List<Dimension> dimensions) {
        this.dimensions = dimensions;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (dimensions == null || dimensions.isEmpty()) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int n = dimensions.size();
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        int radius = Math.min(centerX, centerY) - 40; // kenarlardan bosluk birak

        // arkaplan cokgenlerini ciz (5 katman, her biri 1 puan)
        g2.setColor(Color.LIGHT_GRAY);
        for (int level = 1; level <= 5; level++) {
            int r = radius * level / 5;
            int[] xPoints = new int[n];
            int[] yPoints = new int[n];
            for (int i = 0; i < n; i++) {
                double angle = Math.PI / 2 + 2 * Math.PI * i / n;
                xPoints[i] = centerX + (int) (r * Math.cos(angle));
                yPoints[i] = centerY - (int) (r * Math.sin(angle));
            }
            g2.drawPolygon(xPoints, yPoints, n);
        }

        // merkezden disari eksen cizgileri + dimension isimleri
        g2.setColor(Color.GRAY);
        g2.setFont(new Font("Arial", Font.PLAIN, 11));
        for (int i = 0; i < n; i++) {
            double angle = Math.PI / 2 + 2 * Math.PI * i / n;
            int lineX = centerX + (int) (radius * Math.cos(angle));
            int lineY = centerY - (int) (radius * Math.sin(angle));
            g2.drawLine(centerX, centerY, lineX, lineY);

            // ismi biraz daha disariya yaz ki cizgiyle karismasin
            int labelX = centerX + (int) ((radius + 20) * Math.cos(angle));
            int labelY = centerY - (int) ((radius + 20) * Math.sin(angle));
            String name = dimensions.get(i).getName();
            FontMetrics fm = g2.getFontMetrics();
            int textW = fm.stringWidth(name);
            g2.setColor(Color.BLACK);
            g2.drawString(name, labelX - textW / 2, labelY + 5);
            g2.setColor(Color.GRAY);
        }

        // skorlari birlestiren poligon
        Path2D scorePath = new Path2D.Double();
        for (int i = 0; i < n; i++) {
            double score = dimensions.get(i).calculateDimensionScore();
            double angle = Math.PI / 2 + 2 * Math.PI * i / n;
            double r = radius * score / 5.0;
            double px = centerX + r * Math.cos(angle);
            double py = centerY - r * Math.sin(angle);
            if (i == 0) {
                scorePath.moveTo(px, py);
            } else {
                scorePath.lineTo(px, py);
            }
        }
        scorePath.closePath();

        // ici yari saydam mavi doldur
        g2.setColor(new Color(0, 120, 215, 60));
        g2.fill(scorePath);

        // kenarlari ciz
        g2.setColor(new Color(0, 120, 215));
        g2.setStroke(new BasicStroke(2));
        g2.draw(scorePath);

        // her koseye nokta koy
        for (int i = 0; i < n; i++) {
            double score = dimensions.get(i).calculateDimensionScore();
            double angle = Math.PI / 2 + 2 * Math.PI * i / n;
            double r = radius * score / 5.0;
            int dotX = (int) (centerX + r * Math.cos(angle));
            int dotY = (int) (centerY - r * Math.sin(angle));
            g2.fillOval(dotX - 4, dotY - 4, 8, 8);
        }
    }
}