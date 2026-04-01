package com.mjengo.knowledge;

import com.mjengo.facts.FactBase;

public class SoilRule extends Rule {

    private String soilName;
    private double multiplier;
    private double recommendedDepth;
    private String foundationType;

    public SoilRule(String soilName, double multiplier,
                    double recommendedDepth, String foundationType) {
        super(
                "SoilRule_" + soilName,
                "IF soilType=" + soilName +
                        " THEN depth=" + recommendedDepth +
                        "m, multiplier=" + multiplier
        );
        this.soilName = soilName;
        this.multiplier = multiplier;
        this.recommendedDepth = recommendedDepth;
        this.foundationType = foundationType;
    }

    @Override
    public boolean evaluate(FactBase factBase) {
        return factBase.factEquals("soilType", soilName);
    }

    @Override
    public void apply(FactBase factBase) {
        factBase.updateFact("multiplier", String.valueOf(multiplier));
        factBase.updateFact("foundationDepth", String.valueOf(recommendedDepth));
        factBase.updateFact("foundationType", foundationType);
        factBase.updateFact("soilRuleFired", "true");
    }

    public String getSoilName() { return soilName; }
    public double getMultiplier() { return multiplier; }
    public double getRecommendedDepth() { return recommendedDepth; }
    public String getFoundationType() { return foundationType; }
}
