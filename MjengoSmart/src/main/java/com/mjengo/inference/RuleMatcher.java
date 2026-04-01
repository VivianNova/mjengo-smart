package com.mjengo.inference;

import com.mjengo.facts.FactBase;
import com.mjengo.knowledge.Rule;

import java.util.ArrayList;
import java.util.List;

public class RuleMatcher {

    public List<Rule> findMatchingRules(List<Rule> rules, FactBase factBase) {
        List<Rule> matchingRules = new ArrayList<>();
        for (Rule rule : rules) {
            if (rule.evaluate(factBase)) {
                matchingRules.add(rule);
            }
        }
        return matchingRules;
    }

    public boolean hasMatchingRules(List<Rule> rules, FactBase factBase) {
        for (Rule rule : rules) {
            if (rule.evaluate(factBase)) {
                return true;
            }
        }
        return false;
    }

    public Rule findFirstMatch(List<Rule> rules, FactBase factBase) {
        for (Rule rule : rules) {
            if (rule.evaluate(factBase)) {
                return rule;
            }
        }
        return null;
    }
}