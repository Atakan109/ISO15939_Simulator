package model;

import java.util.ArrayList;
import java.util.List;

// bir kalite boyutunu temsil eder (ornegin Usability, Reliability vs)
public class Dimension {
    private String name;
    private double dimensionCoefficient; // boyutun agirligi
    private List<Metric> metrics;

    public Dimension(String name, double dimensionCoefficient) {
        this.name = name;
        this.dimensionCoefficient = dimensionCoefficient;
        this.metrics = new ArrayList<>();
    }

    public void addMetric(Metric m) {
        metrics.add(m);
    }

    // dimension skoru = metriklerin agirlikli ortalamasi
    public double calculateDimensionScore() {
        if (metrics.isEmpty()) return 0;
        double totalWeightedScore = 0;
        double totalCoeff = 0;
        for (Metric m : metrics) {
            totalWeightedScore += (m.calculateScore() * m.getCoefficient());
            totalCoeff += m.getCoefficient();
        }
        return totalWeightedScore / totalCoeff;
    }

    public String getName() { return name; }
    public double getDimensionCoefficient() { return dimensionCoefficient; }
    public List<Metric> getMetrics() { return metrics; }
}