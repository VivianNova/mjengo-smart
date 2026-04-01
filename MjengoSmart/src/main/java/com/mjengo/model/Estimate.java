package com.mjengo.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Estimate {

    private int estimateId;
    private User user;
    private Building building;
    private SoilType soilType;
    private List<Material> materials;
    private double laborCost;
    private double professionalFees;
    private double contingency;
    private double totalCost;
    private LocalDateTime dateGenerated;

    public Estimate() {
        this.materials = new ArrayList<>();
        this.dateGenerated = LocalDateTime.now();
    }

    public Estimate(User user, Building building, SoilType soilType) {
        this.user = user;
        this.building = building;
        this.soilType = soilType;
        this.materials = new ArrayList<>();
        this.dateGenerated = LocalDateTime.now();
    }

    public double getMaterialsSubtotal() {
        return materials.stream()
                .mapToDouble(Material::getTotalCost)
                .sum();
    }

    public void calculateTotals() {
        double subtotal = getMaterialsSubtotal();
        this.laborCost = subtotal * 0.25;
        this.professionalFees = subtotal * 0.08;
        this.contingency = subtotal * 0.10;
        this.totalCost = subtotal + laborCost + professionalFees + contingency;
    }

    public void addMaterial(Material material) {
        this.materials.add(material);
    }

    public int getEstimateId() { return estimateId; }
    public void setEstimateId(int estimateId) { this.estimateId = estimateId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Building getBuilding() { return building; }
    public void setBuilding(Building building) { this.building = building; }

    public SoilType getSoilType() { return soilType; }
    public void setSoilType(SoilType soilType) { this.soilType = soilType; }

    public List<Material> getMaterials() { return materials; }
    public void setMaterials(List<Material> materials) { this.materials = materials; }

    public double getLaborCost() { return laborCost; }
    public double getProfessionalFees() { return professionalFees; }
    public double getContingency() { return contingency; }
    public double getTotalCost() { return totalCost; }

    public LocalDateTime getDateGenerated() { return dateGenerated; }
    public void setDateGenerated(LocalDateTime dateGenerated) { this.dateGenerated = dateGenerated; }

    @Override
    public String toString() {
        return "Estimate{" +
                "estimateId=" + estimateId +
                ", building=" + building +
                ", soilType=" + soilType +
                ", materialsSubtotal=" + getMaterialsSubtotal() +
                ", laborCost=" + laborCost +
                ", professionalFees=" + professionalFees +
                ", contingency=" + contingency +
                ", totalCost=" + totalCost +
                ", dateGenerated=" + dateGenerated +
                '}';
    }

    public void setLaborCostDirectly(double laborCost) {
        this.laborCost = laborCost;
    }

    public void setProfessionalFeesDirectly(double professionalFees) {
        this.professionalFees = professionalFees;
    }

    public void setContingencyDirectly(double contingency) {
        this.contingency = contingency;
    }

    public void setTotalCostDirectly(double totalCost) {
        this.totalCost = totalCost;
    }


//        **Full flow in one picture:**
//            ```
//    HomeownerUI
//    ↓ UserInputFacts
//    ↓ toFactBase()
//ForwardChainingEngine.run(factBase)
//            ↓ enriched FactBase
//CostCalculator.buildEstimate(user, building, soilType, factBase)
//            ↓ calls MaterialCalculator.calculateMaterials()
//    ↓ calls applyDynamicPercentages()
//    ↓ returns completed Estimate
//ContractorUI.loadEstimate(estimate)
//            ```
//
//            ---
//
//            **`calculation/` is now complete.** All 3 classes done:
//            ```
//            ✓ QuantityFormulas.java
//✓ MaterialCalculator.java
//✓ CostCalculator.java
}