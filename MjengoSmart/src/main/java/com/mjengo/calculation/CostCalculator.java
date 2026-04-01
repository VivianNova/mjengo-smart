package com.mjengo.calculation;

import com.mjengo.facts.FactBase;
import com.mjengo.model.Building;
import com.mjengo.model.Estimate;
import com.mjengo.model.Material;
import com.mjengo.model.SoilType;
import com.mjengo.model.User;

import java.util.List;

public class CostCalculator {

    private final MaterialCalculator materialCalculator;

    public CostCalculator() {
        this.materialCalculator = new MaterialCalculator();
    }

    public Estimate buildEstimate(User user, Building building,
                                  SoilType soilType, FactBase factBase) {

        // 1. Create the estimate shell
        Estimate estimate = new Estimate(user, building, soilType);

        // 2. Calculate material quantities
        List<Material> materials = materialCalculator
                .calculateMaterials(building, factBase);

        // 3. Add materials to estimate
        for (Material material : materials) {
            estimate.addMaterial(material);
        }

        // 4. Apply dynamic percentages from FactBase
        applyDynamicPercentages(estimate, factBase);

        // 5. Add foundation advisory
        String advisory = materialCalculator.getFoundationAdvisory(factBase);
        factBase.updateFact("foundationAdvisory", advisory);

        return estimate;
    }

    private void applyDynamicPercentages(Estimate estimate, FactBase factBase) {
        double subtotal = estimate.getMaterialsSubtotal();

        // Read percentages fired by CostRule — fallback to Kenya Building Code defaults
        double laborPct = getPercentage(factBase, "laborPercentage", 25.0);
        double feesPct  = getPercentage(factBase, "professionalFeesPercentage", 8.0);
        double contPct  = getPercentage(factBase, "contingencyPercentage", 10.0);

        double laborCost        = subtotal * (laborPct / 100);
        double professionalFees = subtotal * (feesPct  / 100);
        double contingency      = subtotal * (contPct  / 100);
        double totalCost        = subtotal + laborCost
                + professionalFees + contingency;

        // Inject calculated values back into estimate
        estimate.setLaborCostDirectly(laborCost);
        estimate.setProfessionalFeesDirectly(professionalFees);
        estimate.setContingencyDirectly(contingency);
        estimate.setTotalCostDirectly(totalCost);
    }

    private double getPercentage(FactBase factBase,
                                 String factName, double defaultValue) {
        String value = factBase.getFact(factName);
        if (value != null) {
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }
}