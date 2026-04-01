package com.mjengo.knowledge;

import com.mjengo.facts.FactBase;

public class CostRule extends Rule {

    private String conditionName;
    private String conditionValue;
    private double laborPercentage;
    private double professionalFeesPercentage;
    private double contingencyPercentage;
    private String recommendation;

    public CostRule(String conditionName, String conditionValue,
                    double laborPercentage, double professionalFeesPercentage,
                    double contingencyPercentage, String recommendation) {
        super(
                "CostRule_" + conditionName + "_" + conditionValue,
                "IF " + conditionName + "=" + conditionValue +
                        " THEN labor=" + laborPercentage + "%" +
                        ", fees=" + professionalFeesPercentage + "%" +
                        ", contingency=" + contingencyPercentage + "%"
        );
        this.conditionName = conditionName;
        this.conditionValue = conditionValue;
        this.laborPercentage = laborPercentage;
        this.professionalFeesPercentage = professionalFeesPercentage;
        this.contingencyPercentage = contingencyPercentage;
        this.recommendation = recommendation;
    }

    @Override
    public boolean evaluate(FactBase factBase) {
        return factBase.factEquals(conditionName, conditionValue);
    }

    @Override
    public void apply(FactBase factBase) {
        factBase.updateFact("laborPercentage",
                String.valueOf(laborPercentage));
        factBase.updateFact("professionalFeesPercentage",
                String.valueOf(professionalFeesPercentage));
        factBase.updateFact("contingencyPercentage",
                String.valueOf(contingencyPercentage));
        factBase.updateFact("costRecommendation", recommendation);
        factBase.updateFact("costRuleFired", "true");
    }

    public String getConditionName() { return conditionName; }
    public String getConditionValue() { return conditionValue; }
    public double getLaborPercentage() { return laborPercentage; }
    public double getProfessionalFeesPercentage() { return professionalFeesPercentage; }
    public double getContingencyPercentage() { return contingencyPercentage; }
    public String getRecommendation() { return recommendation; }
}
//```
//
//        ---
//
//        **What happens at runtime for Black Cotton soil:**
//        ```
//evaluate() checks:  factBase.factEquals("soilType", "BlackCotton") → true
//
//apply() fires:
//        factBase.updateFact("laborPercentage",            "30.0")
//  factBase.updateFact("professionalFeesPercentage", "10.0")
//  factBase.updateFact("contingencyPercentage",      "15.0")
//  factBase.updateFact("costRecommendation",
//                              "High-risk soil. Use Ready-Mix concrete. Budget extra contingency.")
//  factBase.updateFact("costRuleFired", "true")