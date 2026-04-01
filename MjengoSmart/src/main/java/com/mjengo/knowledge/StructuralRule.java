package com.mjengo.knowledge;

import com.mjengo.facts.FactBase;

public class StructuralRule extends Rule {

    private String finishingLevel;
    private double cementMultiplier;
    private double steelMultiplier;
    private String slabThickness;
    private String wallThickness;

    public StructuralRule(String finishingLevel, double cementMultiplier,
                          double steelMultiplier, String slabThickness,
                          String wallThickness) {
        super(
                "StructuralRule_" + finishingLevel,
                "IF finishingLevel=" + finishingLevel +
                        " THEN cementMult=" + cementMultiplier +
                        ", steelMult=" + steelMultiplier
        );
        this.finishingLevel = finishingLevel;
        this.cementMultiplier = cementMultiplier;
        this.steelMultiplier = steelMultiplier;
        this.slabThickness = slabThickness;
        this.wallThickness = wallThickness;
    }

    @Override
    public boolean evaluate(FactBase factBase) {
        return factBase.factEquals("finishingLevel", finishingLevel);
    }

    @Override
    public void apply(FactBase factBase) {
        factBase.updateFact("cementMultiplier", String.valueOf(cementMultiplier));
        factBase.updateFact("steelMultiplier", String.valueOf(steelMultiplier));
        factBase.updateFact("slabThickness", slabThickness);
        factBase.updateFact("wallThickness", wallThickness);
        factBase.updateFact("structuralRuleFired", "true");
    }

    public String getFinishingLevel() { return finishingLevel; }
    public double getCementMultiplier() { return cementMultiplier; }
    public double getSteelMultiplier() { return steelMultiplier; }
    public String getSlabThickness() { return slabThickness; }
    public String getWallThickness() { return wallThickness; }
}
//```
//
//        ---
//
//        **What happens at runtime for Standard finishing:**
//        ```
//evaluate() checks:  factBase.factEquals("finishingLevel", "Standard") → true
//
//apply() fires:
//        factBase.updateFact("cementMultiplier", "1.0")
//  factBase.updateFact("steelMultiplier",  "1.0")
//  factBase.updateFact("slabThickness",    "150mm")
//  factBase.updateFact("wallThickness",    "225mm")
//  factBase.updateFact("structuralRuleFired", "true")