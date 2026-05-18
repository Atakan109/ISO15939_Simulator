==================================================
ISO 15939 Measurement Process Simulator
==================================================

Student Name: Atakan Yurdasucu
Student ID: 202328062

--------------------------------------------------
Compile & Run
--------------------------------------------------

javac -d out src/model/*.java src/view/*.java src/main/App.java
java -cp out main.App

--------------------------------------------------
Project Structure
--------------------------------------------------

src/
  model/
    Dimension.java
    Metric.java
    ScenarioData.java
  view/
    BaseStepPanel.java
    ProfilePanel.java
    DefinePanel.java
    PlanPanel.java
    CollectPanel.java
    AnalysePanel.java
    RadarChartPanel.java
    StepIndicatorPanel.java
    MainFrame.java
  main/
    App.java

--------------------------------------------------
Description
--------------------------------------------------

Bu uygulama ISO/IEC 15939 olcum surecinin 5 adimini
simule eden bir Java Swing masaustu uygulamasidir.

Adimlar:
1. Profile - Kullanici bilgileri
2. Define - Kalite tipi, mod ve senaryo secimi
3. Plan - Metrik tablosu (read-only)
4. Collect - Ham veri ve skor hesaplama
5. Analyse - Weighted average, radar chart, gap analysis

3 mod (Education, Health, Custom) ve
her mod icin 2 senaryo tanimlanmistir.

--------------------------------------------------
AI Usage Disclosure
--------------------------------------------------

Bu projede gemini ve claude gibi aı araclarindan
kodun bazi kisimlarini anlamak ve hatalari bulmak icin
yardim aldim. Ozellikle:

- RadarChartPanel kısmında
- Swing layout yapisini anlamak icin sorular sordum
- Kodu yazarken aldıgım hatalarda yardım aldım.


## 🎥 Proje Tanıtım Videosu
https://drive.google.com/file/d/1Td5KQ7qiuv6PzzI8Xkl4MO8R5jZlU3Hk/view?usp=sharing
