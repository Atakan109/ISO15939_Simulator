package model;

// tek bir metrigi temsil eder (SUS score  Uptime vs)
public class Metric {
    private String name;
    private double coefficient;
    private String direction; // Higher veya Lower
    private double min, max;
    private String unit;
    private double rawValue; // toplanan ham deger

    public Metric(String name, double coefficient, String direction, double min, double max, String unit, double rawValue) {
        this.name = name;
        this.coefficient = coefficient;
        this.direction = direction;
        this.min = min;
        this.max = max;
        this.unit = unit;
        this.rawValue = rawValue;
    }

    // 1-5 arasi skor hesapla, 0.5'e yuvarla
    public double calculateScore() {
        double score;
        if (direction.contains("Higher")) {
            // yuksek olan iyiyse
            score = 1 + ((rawValue - min) / (max - min)) * 4;
        } else {
            // dusuk olan iyiyse
            score = 5 - ((rawValue - min) / (max - min)) * 4;
        }

        // 1 ile 5 arasinda tut
        score = Math.max(1.0, Math.min(5.0, score));

        // 0.5e yuvarla
        return Math.round(score * 2) / 2.0;
    }

    public String getName() { return name; }
    public String getDirection() { return direction; }
    public String getRange() { return min + "-" + max; }
    public double getRawValue() { return rawValue; }
    public double getCoefficient() { return coefficient; }
    public String getUnit() { return unit; }
}