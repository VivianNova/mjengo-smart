package com.mjengo.model;

public class SoilType {

    private int soilId;
    private String soilName;
    private String region;
    private double multiplier;
    private double recommendedDepth;

    public SoilType() {}

    public SoilType(int soilId, String soilName, String region, double multiplier, double recommendedDepth) {
        this.soilId = soilId;
        this.soilName = soilName;
        this.region = region;
        this.multiplier = multiplier;
        this.recommendedDepth = recommendedDepth;
    }

    public int getSoilId() { return soilId; }
    public void setSoilId(int soilId) { this.soilId = soilId; }

    public String getSoilName() { return soilName; }
    public void setSoilName(String soilName) { this.soilName = soilName; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public double getMultiplier() { return multiplier; }
    public void setMultiplier(double multiplier) { this.multiplier = multiplier; }

    public double getRecommendedDepth() { return recommendedDepth; }
    public void setRecommendedDepth(double recommendedDepth) { this.recommendedDepth = recommendedDepth; }

    @Override
    public String toString() {
        return "SoilType{" +
                "soilName='" + soilName + '\'' +
                ", region='" + region + '\'' +
                ", multiplier=" + multiplier +
                ", recommendedDepth=" + recommendedDepth +
                '}';
    }
}