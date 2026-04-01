package com.mjengo.knowledge;

import com.mjengo.facts.FactBase;

public abstract class Rule {

    private String ruleName;
    private String description;

    public Rule(String ruleName, String description) {
        this.ruleName = ruleName;
        this.description = description;
    }

    public abstract boolean evaluate(FactBase factBase);

    public abstract void apply(FactBase factBase);

    public String getRuleName() { return ruleName; }
    public void setRuleName(String ruleName) { this.ruleName = ruleName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Rule{" +
                "ruleName='" + ruleName + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}