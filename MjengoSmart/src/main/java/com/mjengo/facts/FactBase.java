package com.mjengo.facts;

import java.util.ArrayList;
import java.util.List;

public class FactBase {

    private List<Fact> facts;

    public FactBase() {
        this.facts = new ArrayList<>();
    }

    public void addFact(String name, String value) {
        facts.add(new Fact(name, value));
    }

    public String getFact(String name) {
        return facts.stream()
                .filter(f -> f.getName().equalsIgnoreCase(name))
                .map(Fact::getValue)
                .findFirst()
                .orElse(null);
    }

    public boolean hasFact(String name) {
        return facts.stream()
                .anyMatch(f -> f.getName().equalsIgnoreCase(name));
    }

    public boolean factEquals(String name, String value) {
        String found = getFact(name);
        return found != null && found.equalsIgnoreCase(value);
    }

    public void updateFact(String name, String value) {
        facts.stream()
                .filter(f -> f.getName().equalsIgnoreCase(name))
                .findFirst()
                .ifPresentOrElse(
                        f -> f.setValue(value),
                        () -> addFact(name, value)
                );
    }

    public void clearFacts() {
        facts.clear();
    }

    public List<Fact> getAllFacts() {
        return facts;
    }

    @Override
    public String toString() {
        return "FactBase{facts=" + facts + '}';
    }
}