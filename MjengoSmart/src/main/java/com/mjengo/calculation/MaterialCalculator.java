package com.mjengo.calculation;

import com.mjengo.facts.FactBase;
import com.mjengo.model.Building;
import com.mjengo.model.Material;

import java.util.ArrayList;
import java.util.List;

public class MaterialCalculator {

    public List<Material> calculateMaterials(Building building, FactBase factBase) {
        List<Material> materials = new ArrayList<>();

        double totalArea    = building.getTotalArea();
        String finishing    = building.getFinishingLevel();
        double soilMultiplier = getSoilMultiplier(factBase);

        // Cement
        double cementQty = QuantityFormulas.getCementBagsPerSqm(finishing)
                * totalArea * soilMultiplier;
        Material cement = new Material(1, "Cement", 750.0, "Bags");
        cement.setQuantity(Math.ceil(cementQty));
        materials.add(cement);

        // Steel
        double steelQty = QuantityFormulas.getSteelKgPerSqm(finishing)
                * totalArea * soilMultiplier;
        Material steel = new Material(2, "Steel", 120.0, "kg");
        steel.setQuantity(Math.ceil(steelQty));
        materials.add(steel);

        // Sand
        double sandQty = QuantityFormulas.getSandTonsPerSqm()
                * totalArea * soilMultiplier;
        Material sand = new Material(3, "Sand", 3500.0, "Tons");
        sand.setQuantity(Math.ceil(sandQty));
        materials.add(sand);

        // Ballast
        double ballastQty = QuantityFormulas.getBallastTonsPerSqm()
                * totalArea * soilMultiplier;
        Material ballast = new Material(4, "Ballast", 4000.0, "Tons");
        ballast.setQuantity(Math.ceil(ballastQty));
        materials.add(ballast);

        // Ready-Mix (capital intensive alternative)
        double readyMixQty = QuantityFormulas.getReadyMixM3PerSqm()
                * totalArea * soilMultiplier;
        Material readyMix = new Material(5, "Ready-Mix", 18000.0, "m³");
        readyMix.setQuantity(Math.ceil(readyMixQty));
        materials.add(readyMix);

        return materials;
    }

    private double getSoilMultiplier(FactBase factBase) {
        String multiplier = factBase.getFact("multiplier");
        if (multiplier != null) {
            try {
                return Double.parseDouble(multiplier);
            } catch (NumberFormatException e) {
                return 1.0;
            }
        }
        return 1.0;
    }

    public String getFoundationAdvisory(FactBase factBase) {
        String foundationType = factBase.getFact("foundationType");
        String foundationDepth = factBase.getFact("foundationDepth");
        String recommendation = factBase.getFact("costRecommendation");

        if (foundationType != null && foundationDepth != null) {
            return "Foundation: " + foundationType
                    + " | Depth: " + foundationDepth + "m"
                    + (recommendation != null ? " | " + recommendation : "");
        }
        return "Foundation advisory not available.";
    }
}

//        **Example run — Black Cotton soil, Standard finish, 45m² × 2 floors:**
//        ```
//totalArea     = 45 × 2    = 90m²
//soilMultiplier = 1.35     (from FactBase — fired by SoilRule)
//
//Cement  = 7.0  × 90 × 1.35 = 850.5  → ceil → 851 bags
//        Steel   = 104  × 90 × 1.35 = 12,636 → ceil → 12,636 kg
//        Sand    = 0.5  × 90 × 1.35 = 60.75  → ceil → 61 tons
//        Ballast = 0.8  × 90 × 1.35 = 97.2   → ceil → 98 tons
//        ReadyMix= 0.15 × 90 × 1.35 = 18.225 → ceil → 19 m³