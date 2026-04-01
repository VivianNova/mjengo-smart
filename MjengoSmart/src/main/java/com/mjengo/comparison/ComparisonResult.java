package com.mjengo.comparison;

public class ComparisonResult {

    private double laborIntensiveCost;
    private double capitalIntensiveCost;
    private double savings;
    private String recommendedMethod;
    private String recommendation;

    public ComparisonResult() {}

    public ComparisonResult(double laborIntensiveCost,
                            double capitalIntensiveCost) {
        this.laborIntensiveCost  = laborIntensiveCost;
        this.capitalIntensiveCost = capitalIntensiveCost;
        this.savings = laborIntensiveCost - capitalIntensiveCost;
        this.recommendedMethod   = determineRecommendation();
        this.recommendation      = buildRecommendationText();
    }

    private String determineRecommendation() {
        if (capitalIntensiveCost < laborIntensiveCost) {
            return "Capital Intensive (Ready-Mix)";
        } else if (laborIntensiveCost < capitalIntensiveCost) {
            return "Labor Intensive (Manual Mixing)";
        } else {
            return "Either method — costs are equal";
        }
    }

    private String buildRecommendationText() {
        if (capitalIntensiveCost < laborIntensiveCost) {
            return "Ready-Mix concrete is cheaper by KES "
                    + String.format("%.2f", Math.abs(savings))
                    + ". Recommended for quality and speed.";
        } else if (laborIntensiveCost < capitalIntensiveCost) {
            return "Manual mixing is cheaper by KES "
                    + String.format("%.2f", Math.abs(savings))
                    + ". Acceptable for stable soil conditions.";
        } else {
            return "Both methods cost the same. "
                    + "Choose Ready-Mix for better quality control.";
        }
    }

    public double getLaborIntensiveCost() { return laborIntensiveCost; }
    public void setLaborIntensiveCost(double laborIntensiveCost) {
        this.laborIntensiveCost = laborIntensiveCost;
    }

    public double getCapitalIntensiveCost() { return capitalIntensiveCost; }
    public void setCapitalIntensiveCost(double capitalIntensiveCost) {
        this.capitalIntensiveCost = capitalIntensiveCost;
    }

    public double getSavings() { return savings; }
    public String getRecommendedMethod() { return recommendedMethod; }
    public String getRecommendation() { return recommendation; }

    @Override
    public String toString() {
        return "ComparisonResult{" +
                "laborIntensive=KES " + String.format("%.2f", laborIntensiveCost) +
                ", capitalIntensive=KES " + String.format("%.2f", capitalIntensiveCost) +
                ", savings=KES " + String.format("%.2f", savings) +
                ", recommended='" + recommendedMethod + '\'' +
                '}';
    }
}
//```
//
//        ---
//
//        **What this object holds after calculation:**
//        ```
//laborIntensiveCost   = 1,392,534.00  (manual mixing total)
//capitalIntensiveCost = 1,287,000.00  (Ready-Mix total)
//savings              = 105,534.00    (labor - capital)
//recommendedMethod    = "Capital Intensive (Ready-Mix)"
//recommendation       = "Ready-Mix concrete is cheaper by KES 105,534.00.
//Recommended for quality and speed."