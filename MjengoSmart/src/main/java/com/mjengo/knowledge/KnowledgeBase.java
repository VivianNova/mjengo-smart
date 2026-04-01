package com.mjengo.knowledge;

import java.util.ArrayList;
import java.util.List;

public class KnowledgeBase {

    private List<Rule> rules;

    public KnowledgeBase() {
        this.rules = new ArrayList<>();
        loadRules();
    }

    private void loadRules() {
        loadSoilRules();
        loadStructuralRules();
        loadCostRules();
    }

    private void loadSoilRules() {
        rules.add(new SoilRule("BlackCotton", 1.35, 1.5, "Raft Foundation"));
        rules.add(new SoilRule("RedLoam",     1.00, 0.9, "Strip Foundation"));
        rules.add(new SoilRule("Sandy",        1.15, 1.2, "Strip Foundation"));
        rules.add(new SoilRule("Murram",       1.05, 1.0, "Strip Foundation"));
    }

    private void loadStructuralRules() {
        rules.add(new StructuralRule("Basic",    0.85, 0.85, "125mm", "150mm"));
        rules.add(new StructuralRule("Standard", 1.00, 1.00, "150mm", "225mm"));
        rules.add(new StructuralRule("HighEnd",  1.25, 1.30, "175mm", "225mm"));
    }

    private void loadCostRules() {
        // Soil-based cost rules
        rules.add(new CostRule("soilType", "BlackCotton", 30.0, 10.0, 15.0,
                "High-risk soil. Use Ready-Mix. Budget extra contingency."));
        rules.add(new CostRule("soilType", "RedLoam", 25.0, 8.0, 10.0,
                "Stable soil. Manual mixing acceptable."));
        rules.add(new CostRule("soilType", "Sandy", 28.0, 9.0, 12.0,
                "Moderate risk. Consider Ready-Mix for foundation."));
        rules.add(new CostRule("soilType", "Murram", 25.0, 8.0, 10.0,
                "Stable soil. Standard construction applies."));

        // Finishing-based cost rules
        rules.add(new CostRule("finishingLevel", "Basic", 25.0, 8.0, 10.0,
                "Basic finish. Labor-intensive approach acceptable."));
        rules.add(new CostRule("finishingLevel", "Standard", 25.0, 8.0, 10.0,
                "Standard finish. Follow Kenya Building Code."));
        rules.add(new CostRule("finishingLevel", "HighEnd", 28.0, 10.0, 12.0,
                "High-end finish. Use certified contractors only."));
    }

    public List<Rule> getRules() {
        return rules;
    }

    public List<Rule> getRulesByType(Class<?> type) {
        List<Rule> filtered = new ArrayList<>();
        for (Rule rule : rules) {
            if (type.isInstance(rule)) {
                filtered.add(rule);
            }
        }
        return filtered;
    }

    public int getRuleCount() {
        return rules.size();
    }

    @Override
    public String toString() {
        return "KnowledgeBase{totalRules=" + rules.size() + "}";
    }
}

//
//        ---
//
//        **What this class does at startup:**
//
//When `ForwardChainingEngine` is created it instantiates one `KnowledgeBase` — which immediately calls `loadRules()` and populates the list with all 11 rules:
//        ```
//        4 SoilRules       → one per soil type
//3 StructuralRules → one per finishing level
//4 CostRules (soil)    → one per soil type
//3 CostRules (finish)  → one per finishing level
//─────────────────────
//        14 rules total