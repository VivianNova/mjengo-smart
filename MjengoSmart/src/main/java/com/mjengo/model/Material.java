package com.mjengo.model;

public class Material {

    private int materialId;
    private String name;
    private double unitPrice;
    private String unitType;
    private double quantity;

    public Material() {}

    public Material(int materialId, String name, double unitPrice, String unitType) {
        this.materialId = materialId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.unitType = unitType;
        this.quantity = 0.0;
    }

    public double getTotalCost() {
        return quantity * unitPrice;
    }

    public int getMaterialId() { return materialId; }
    public void setMaterialId(int materialId) { this.materialId = materialId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public String getUnitType() { return unitType; }
    public void setUnitType(String unitType) { this.unitType = unitType; }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Material{" +
                "name='" + name + '\'' +
                ", unitPrice=" + unitPrice +
                ", unitType='" + unitType + '\'' +
                ", quantity=" + quantity +
                ", totalCost=" + getTotalCost() +
                '}';
    }
}