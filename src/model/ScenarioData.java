package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// tum senaryolari hashmap ile saklayan sinif
// her senaryo ismi bir key, deger olarak dimension listesi tutuyor
public class ScenarioData {
    private Map<String, List<Dimension>> scenarioMap;

    public ScenarioData() {
        scenarioMap = new HashMap<>();
        loadScenarios();
    }

    // senaryolari olusturup map e ekle
    private void loadScenarios() {

        // -Education modu senaryolari-

        // Scenario C - basarili takim
        List<Dimension> scenarioC = new ArrayList<>();

        Dimension usability = new Dimension("Usability", 25);
        usability.addMetric(new Metric("SUS score", 50, "Higher↑", 0, 100, "points", 89));
        usability.addMetric(new Metric("Onboarding time", 50, "Lower↓", 0, 60, "min", 5));
        scenarioC.add(usability);

        Dimension perfEfficiency = new Dimension("Perf. Efficiency", 20);
        perfEfficiency.addMetric(new Metric("Video start time", 50, "Lower↓", 0, 15, "sec", 2));
        perfEfficiency.addMetric(new Metric("Concurrent exams", 50, "Higher↑", 0, 600, "users", 500));
        scenarioC.add(perfEfficiency);

        Dimension accessibility = new Dimension("Accessibility", 20);
        accessibility.addMetric(new Metric("WCAG compliance", 50, "Higher↑", 0, 100, "%", 95));
        accessibility.addMetric(new Metric("Screen reader score", 50, "Higher↑", 0, 100, "%", 80));
        scenarioC.add(accessibility);

        Dimension reliability = new Dimension("Reliability", 20);
        reliability.addMetric(new Metric("Uptime", 50, "Higher↑", 95, 100, "%", 99.5));
        reliability.addMetric(new Metric("MTTR", 50, "Lower↓", 0, 120, "min", 15));
        scenarioC.add(reliability);

        Dimension funcSuitability = new Dimension("Func. Suitability", 15);
        funcSuitability.addMetric(new Metric("Feature completion", 50, "Higher↑", 0, 100, "%", 92));
        funcSuitability.addMetric(new Metric("Assignment submit rate", 50, "Higher↑", 0, 100, "%", 88));
        scenarioC.add(funcSuitability);

        scenarioMap.put("Scenario C - Team Alpha", scenarioC);

        // Scenario D - daha dusuk performansli takim
        List<Dimension> scenarioD = new ArrayList<>();

        Dimension betaUsability = new Dimension("Usability", 25);
        betaUsability.addMetric(new Metric("SUS score", 50, "Higher↑", 0, 100, "points", 72));
        betaUsability.addMetric(new Metric("Onboarding time", 50, "Lower↓", 0, 60, "min", 20));
        scenarioD.add(betaUsability);

        Dimension betaPerf = new Dimension("Perf. Efficiency", 20);
        betaPerf.addMetric(new Metric("Video start time", 50, "Lower↓", 0, 15, "sec", 6));
        betaPerf.addMetric(new Metric("Concurrent exams", 50, "Higher↑", 0, 600, "users", 300));
        scenarioD.add(betaPerf);

        Dimension betaAccess = new Dimension("Accessibility", 20);
        betaAccess.addMetric(new Metric("WCAG compliance", 50, "Higher↑", 0, 100, "%", 78));
        betaAccess.addMetric(new Metric("Screen reader score", 50, "Higher↑", 0, 100, "%", 65));
        scenarioD.add(betaAccess);

        Dimension betaReliability = new Dimension("Reliability", 20);
        betaReliability.addMetric(new Metric("Uptime", 50, "Higher↑", 95, 100, "%", 97));
        betaReliability.addMetric(new Metric("MTTR", 50, "Lower↓", 0, 120, "min", 45));
        scenarioD.add(betaReliability);

        Dimension betaFunc = new Dimension("Func. Suitability", 15);
        betaFunc.addMetric(new Metric("Feature completion", 50, "Higher↑", 0, 100, "%", 70));
        betaFunc.addMetric(new Metric("Assignment submit rate", 50, "Higher↑", 0, 100, "%", 75));
        scenarioD.add(betaFunc);

        scenarioMap.put("Scenario D - Team Beta", scenarioD);

        // -Health modu senaryolari-

        // Scenario A - hastane yonetim sistemi
        List<Dimension> scenarioA = new ArrayList<>();

        Dimension hospSecurity = new Dimension("Security", 30);
        hospSecurity.addMetric(new Metric("Auth success rate", 50, "Higher↑", 0, 100, "%", 98));
        hospSecurity.addMetric(new Metric("Data breach incidents", 50, "Lower↓", 0, 10, "count", 0));
        scenarioA.add(hospSecurity);

        Dimension hospPerf = new Dimension("Perf. Efficiency", 25);
        hospPerf.addMetric(new Metric("Page load time", 50, "Lower↓", 0, 10, "sec", 1.5));
        hospPerf.addMetric(new Metric("Concurrent users", 50, "Higher↑", 0, 500, "users", 400));
        scenarioA.add(hospPerf);

        Dimension hospReliability = new Dimension("Reliability", 25);
        hospReliability.addMetric(new Metric("Uptime", 50, "Higher↑", 95, 100, "%", 99.9));
        hospReliability.addMetric(new Metric("MTTR", 50, "Lower↓", 0, 120, "min", 10));
        scenarioA.add(hospReliability);

        Dimension hospUsability = new Dimension("Usability", 20);
        hospUsability.addMetric(new Metric("SUS score", 50, "Higher↑", 0, 100, "points", 82));
        hospUsability.addMetric(new Metric("Task completion rate", 50, "Higher↑", 0, 100, "%", 90));
        scenarioA.add(hospUsability);

        scenarioMap.put("Scenario A - Hospital Management", scenarioA);

        // Scenario B - hasta kayit sistemi
        List<Dimension> scenarioB = new ArrayList<>();

        Dimension patientSecurity = new Dimension("Security", 30);
        patientSecurity.addMetric(new Metric("Auth success rate", 50, "Higher↑", 0, 100, "%", 95));
        patientSecurity.addMetric(new Metric("Data breach incidents", 50, "Lower↓", 0, 10, "count", 2));
        scenarioB.add(patientSecurity);

        Dimension patientPerf = new Dimension("Perf. Efficiency", 25);
        patientPerf.addMetric(new Metric("Page load time", 50, "Lower↓", 0, 10, "sec", 3));
        patientPerf.addMetric(new Metric("Concurrent users", 50, "Higher↑", 0, 500, "users", 250));
        scenarioB.add(patientPerf);

        Dimension patientReliability = new Dimension("Reliability", 25);
        patientReliability.addMetric(new Metric("Uptime", 50, "Higher↑", 95, 100, "%", 98));
        patientReliability.addMetric(new Metric("MTTR", 50, "Lower↓", 0, 120, "min", 30));
        scenarioB.add(patientReliability);

        Dimension patientUsability = new Dimension("Usability", 20);
        patientUsability.addMetric(new Metric("SUS score", 50, "Higher↑", 0, 100, "points", 68));
        patientUsability.addMetric(new Metric("Task completion rate", 50, "Higher↑", 0, 100, "%", 78));
        scenarioB.add(patientUsability);

        scenarioMap.put("Scenario B - Patient Records", scenarioB);

        // -Custom mod senaryolari-

        // Custom 1 - kaliteli proje
        List<Dimension> custom1 = new ArrayList<>();

        Dimension maintainability = new Dimension("Maintainability", 30);
        maintainability.addMetric(new Metric("Code duplication rate", 50, "Lower↓", 0, 50, "%", 8));
        maintainability.addMetric(new Metric("Tech debt ratio", 50, "Lower↓", 0, 100, "%", 22));
        custom1.add(maintainability);

        Dimension testability = new Dimension("Testability", 25);
        testability.addMetric(new Metric("Code coverage", 50, "Higher↑", 0, 100, "%", 85));
        testability.addMetric(new Metric("Test pass rate", 50, "Higher↑", 0, 100, "%", 97));
        custom1.add(testability);

        Dimension portability = new Dimension("Portability", 25);
        portability.addMetric(new Metric("Platform support", 50, "Higher↑", 0, 10, "platforms", 7));
        portability.addMetric(new Metric("Migration time", 50, "Lower↓", 0, 48, "hours", 6));
        custom1.add(portability);

        Dimension customSec = new Dimension("Security", 20);
        customSec.addMetric(new Metric("Vulnerability count", 50, "Lower↓", 0, 50, "count", 3));
        customSec.addMetric(new Metric("Patch response time", 50, "Lower↓", 0, 72, "hours", 12));
        custom1.add(customSec);

        scenarioMap.put("Custom Scenario 1", custom1);

        // Custom 2 - sorunlu proje
        List<Dimension> custom2 = new ArrayList<>();

        Dimension weakMaint = new Dimension("Maintainability", 30);
        weakMaint.addMetric(new Metric("Code duplication rate", 50, "Lower↓", 0, 50, "%", 25));
        weakMaint.addMetric(new Metric("Tech debt ratio", 50, "Lower↓", 0, 100, "%", 55));
        custom2.add(weakMaint);

        Dimension weakTest = new Dimension("Testability", 25);
        weakTest.addMetric(new Metric("Code coverage", 50, "Higher↑", 0, 100, "%", 60));
        weakTest.addMetric(new Metric("Test pass rate", 50, "Higher↑", 0, 100, "%", 82));
        custom2.add(weakTest);

        Dimension weakPort = new Dimension("Portability", 25);
        weakPort.addMetric(new Metric("Platform support", 50, "Higher↑", 0, 10, "platforms", 4));
        weakPort.addMetric(new Metric("Migration time", 50, "Lower↓", 0, 48, "hours", 20));
        custom2.add(weakPort);

        Dimension weakSec = new Dimension("Security", 20);
        weakSec.addMetric(new Metric("Vulnerability count", 50, "Lower↓", 0, 50, "count", 18));
        weakSec.addMetric(new Metric("Patch response time", 50, "Lower↓", 0, 72, "hours", 36));
        custom2.add(weakSec);

        scenarioMap.put("Custom Scenario 2", custom2);
    }

    // senaryo ismine gore dimension listesi dondur
    public List<Dimension> getScenario(String scenarioName) {
        return scenarioMap.getOrDefault(scenarioName, new ArrayList<>());
    }

    public Map<String, List<Dimension>> getScenarioMap() {
        return scenarioMap;
    }
}