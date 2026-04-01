package com.mjengo.inference;

import com.mjengo.facts.FactBase;
import com.mjengo.knowledge.KnowledgeBase;
import com.mjengo.knowledge.Rule;

import java.util.ArrayList;
import java.util.List;

public class ForwardChainingEngine implements InferenceEngine {

    private KnowledgeBase knowledgeBase;
    private RuleMatcher ruleMatcher;
    private List<String> firedRuleNames;
    private int rulesFiredCount;

    public ForwardChainingEngine() {
        this.knowledgeBase = new KnowledgeBase();
        this.ruleMatcher = new RuleMatcher();
        this.firedRuleNames = new ArrayList<>();
        this.rulesFiredCount = 0;
    }

    @Override
    public FactBase run(FactBase factBase) {
        reset();
        List<Rule> allRules = knowledgeBase.getRules();
        List<Rule> unfiredRules = new ArrayList<>(allRules);
        boolean ruleWasFired = true;

        while (ruleWasFired && !unfiredRules.isEmpty()) {
            ruleWasFired = false;
            List<Rule> matchedRules = ruleMatcher.findMatchingRules(
                    unfiredRules, factBase);

            for (Rule rule : matchedRules) {
                rule.apply(factBase);
                firedRuleNames.add(rule.getRuleName());
                unfiredRules.remove(rule);
                rulesFiredCount++;
                ruleWasFired = true;
            }
        }

        return factBase;
    }

    @Override
    public boolean isComplete(FactBase factBase) {
        return factBase.hasFact("soilRuleFired")
                && factBase.hasFact("structuralRuleFired")
                && factBase.hasFact("costRuleFired");
    }

    @Override
    public int getRulesFiredCount() {
        return rulesFiredCount;
    }

    @Override
    public void reset() {
        this.firedRuleNames = new ArrayList<>();
        this.rulesFiredCount = 0;
    }

    public List<String> getFiredRuleNames() {
        return firedRuleNames;
    }

    public KnowledgeBase getKnowledgeBase() {
        return knowledgeBase;
    }
}
//        ---
//
//        **The engine loop — step by step:**
//        ```
//        1. reset()  →  clear fired rules from previous run
//
//2. get all rules from KnowledgeBase into unfiredRules list
//
//3. LOOP:
//a. RuleMatcher checks every unfired rule against current facts
//b. Every matching rule fires → apply() adds new facts to FactBase
//c. Fired rules removed from unfiredRules list
//d. Loop repeats until no rules fire in a full cycle
//
//4. Return enriched FactBase to MaterialCalculator
//```
//
//        **Example run for Black Cotton soil, Standard finish:**
//        ```
//Cycle 1 matches:
//        ✓ SoilRule_BlackCotton       → adds foundationDepth=1.5, multiplier=1.35
//  ✓ StructuralRule_Standard    → adds cementMultiplier=1.0, slabThickness=150mm
//  ✓ CostRule_soilType_BlackCotton → adds laborPercentage=30.0
//
//Cycle 2:
//No more unfired rules match → loop stops
//
//Result FactBase contains:
//soilType=BlackCotton, floorArea=45.0, floors=2
//foundationDepth=1.5, foundationType=Raft Foundation
//multiplier=1.35, cementMultiplier=1.0
//laborPercentage=30.0, contingencyPercentage=15.0
//costRecommendation=High-risk soil. Use Ready-Mix...
//        ```
//
//        ---
//
//        **`inference/` is now complete.** All 3 classes done:
//        ```
//        ✓ InferenceEngine.java   (interface)
//✓ RuleMatcher.java
//✓ ForwardChainingEngine.java