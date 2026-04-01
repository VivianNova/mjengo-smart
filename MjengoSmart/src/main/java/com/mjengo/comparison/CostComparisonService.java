package com.mjengo.comparison;

import com.mjengo.model.Estimate;
import com.mjengo.model.Material;

public class CostComparisonService {

    // Labor intensive overhead factors
    private static final double LABOR_WASTE_FACTOR     = 1.15;
    private static final double LABOR_THEFT_FACTOR     = 1.05;
    private static final double CAPITAL_QUALITY_FACTOR = 0.95;

    public ComparisonResult compare(Estimate estimate) {

        double laborIntensiveCost   = calculateLaborIntensiveCost(estimate);
        double capitalIntensiveCost = calculateCapitalIntensiveCost(estimate);

        return new ComparisonResult(laborIntensiveCost, capitalIntensiveCost);
    }

    private double calculateLaborIntensiveCost(Estimate estimate) {
        double materialsCost = 0.0;

        for (Material material : estimate.getMaterials()) {
            // Skip Ready-Mix — not used in labor intensive method
            if (material.getName().equalsIgnoreCase("Ready-Mix")) {
                continue;
            }
            materialsCost += material.getTotalCost();
        }

        // Apply waste and theft factors — real-world informal sector costs
        materialsCost = materialsCost * LABOR_WASTE_FACTOR * LABOR_THEFT_FACTOR;

        // Add labor, fees, contingency
        double labor        = materialsCost * 0.25;
        double fees         = materialsCost * 0.08;
        double contingency  = materialsCost * 0.10;

        return materialsCost + labor + fees + contingency;
    }

    private double calculateCapitalIntensiveCost(Estimate estimate) {
        double materialsCost = 0.0;

        for (Material material : estimate.getMaterials()) {
            if (material.getName().equalsIgnoreCase("Ready-Mix")) {
                // Use Ready-Mix instead of manual materials
                materialsCost += material.getTotalCost();
            } else if (material.getName().equalsIgnoreCase("Steel")) {
                // Steel still needed in capital intensive method
                materialsCost += material.getTotalCost();
            }
        }

        // Apply quality factor — less waste with Ready-Mix
        materialsCost = materialsCost * CAPITAL_QUALITY_FACTOR;

        // Add labor (lower — less manual mixing), fees, contingency
        double labor        = materialsCost * 0.18;
        double fees         = materialsCost * 0.08;
        double contingency  = materialsCost * 0.08;

        return materialsCost + labor + fees + contingency;
    }

    public String getSummary(ComparisonResult result) {
        return String.format(
                "%-30s KES %,.2f%n" +
                        "%-30s KES %,.2f%n" +
                        "%-30s KES %,.2f%n" +
                        "%-30s %s%n" +
                        "%s",
                "Labor Intensive (Manual):",  result.getLaborIntensiveCost(),
                "Capital Intensive (Ready-Mix):", result.getCapitalIntensiveCost(),
                "Savings:",                   Math.abs(result.getSavings()),
                "Recommended:",              result.getRecommendedMethod(),
                result.getRecommendation()
        );
    }
}
//```
//
//        ---
//
//        **Why the extra factors:**
//
//These come directly from the proposal's problem statement — the informal sector loses money through:
//        ```
//LABOR_WASTE_FACTOR  = 1.15  → 15% extra materials wasted in manual mixing
//LABOR_THEFT_FACTOR  = 1.05  → 5%  extra lost to material theft on site
//        CAPITAL_QUALITY_FACTOR = 0.95 → 5% savings from Ready-Mix precision
//```
//
//        **Example output from `getSummary()`:**
//        ```
//Labor Intensive (Manual):      KES 1,392,534.00
//Capital Intensive (Ready-Mix): KES 1,287,000.00
//Savings:                       KES 105,534.00
//Recommended:                   Capital Intensive (Ready-Mix)
//Ready-Mix concrete is cheaper by KES 105,534.00. Recommended for quality and speed.
//```
//
//        ---
//
//        **`comparison/` is now complete.** Both classes done:
//        ```
//        ✓ ComparisonResult.java
//✓ CostComparisonService.java