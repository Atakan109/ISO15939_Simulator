package view;

import model.Dimension;
import model.ScenarioData;
import javax.swing.*;
import java.awt.*;
import java.util.List;

// ana pencere - tum panelleri CardLayout ile yonetiyor
public class MainFrame extends JFrame {
    private JPanel cardPanel;
    private CardLayout cardLayout;
    private StepIndicatorPanel stepIndicator;
    private int currentStepIndex = 0;

    private ScenarioData scenarioData; // senaryo verilerini tutan nesne

    public MainFrame() {
        setTitle("ISO 15939 Measurement Process Simulator");
        setSize(850, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        scenarioData = new ScenarioData();

        stepIndicator = new StepIndicatorPanel();
        add(stepIndicator, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // panelleri olustur
        ProfilePanel profilePanel = new ProfilePanel();
        DefinePanel definePanel = new DefinePanel();
        PlanPanel planPanel = new PlanPanel();
        CollectPanel collectPanel = new CollectPanel();
        AnalysePanel analysePanel = new AnalysePanel();

        // step 1 -> step 2 (validation gecerse)
        profilePanel.getNextButton().addActionListener(e -> {
            if (profilePanel.validateFields()) {
                currentStepIndex++;
                stepIndicator.updateStep(currentStepIndex);
                cardLayout.next(cardPanel);
            }
        });

        // step 2 -> step 3 (secilen senaryoyu plan panele yukle)
        definePanel.getNextButton().addActionListener(e -> {
            String selectedScenario = definePanel.getSelectedScenario();
            List<Dimension> dimensions = scenarioData.getScenario(selectedScenario);
            planPanel.loadScenario(dimensions);

            currentStepIndex++;
            stepIndicator.updateStep(currentStepIndex);
            cardLayout.next(cardPanel);
        });
        definePanel.getBackButton().addActionListener(e -> {
            currentStepIndex--;
            stepIndicator.updateStep(currentStepIndex);
            cardLayout.previous(cardPanel);
        });

        // step 3 -> step 4 (ayni veriyi collect panele aktar)
        planPanel.getNextButton().addActionListener(e -> {
            String selectedScenario = definePanel.getSelectedScenario();
            List<Dimension> dimensions = scenarioData.getScenario(selectedScenario);
            collectPanel.loadScenario(dimensions);

            currentStepIndex++;
            stepIndicator.updateStep(currentStepIndex);
            cardLayout.next(cardPanel);
        });
        planPanel.getBackButton().addActionListener(e -> {
            currentStepIndex--;
            stepIndicator.updateStep(currentStepIndex);
            cardLayout.previous(cardPanel);
        });

        // step 4 -> step 5 (analiz ekranini guncelle)
        collectPanel.getNextButton().addActionListener(e -> {
            analysePanel.updateAnalysis(collectPanel.getDimensions());
            currentStepIndex++;
            stepIndicator.updateStep(currentStepIndex);
            cardLayout.next(cardPanel);
        });
        collectPanel.getBackButton().addActionListener(e -> {
            currentStepIndex--;
            stepIndicator.updateStep(currentStepIndex);
            cardLayout.previous(cardPanel);
        });

        analysePanel.getBackButton().addActionListener(e -> {
            currentStepIndex--;
            stepIndicator.updateStep(currentStepIndex);
            cardLayout.previous(cardPanel);
        });

        // panelleri cardlayouta ekle
        cardPanel.add(profilePanel, "Profile");
        cardPanel.add(definePanel, "Define");
        cardPanel.add(planPanel, "Plan");
        cardPanel.add(collectPanel, "Collect");
        cardPanel.add(analysePanel, "Analyse");

        add(cardPanel, BorderLayout.CENTER);
    }
}