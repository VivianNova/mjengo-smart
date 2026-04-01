package com.mjengo.model;


public class Building {

    private double floorArea;
    private int numberOfFloors;
    private String finishingLevel;

    public Building() {}

    public Building(double floorArea, int numberOfFloors, String finishingLevel) {
        this.floorArea = floorArea;
        this.numberOfFloors = numberOfFloors;
        this.finishingLevel = finishingLevel;
    }

    public double getTotalArea() {
        return floorArea * numberOfFloors;
    }

    public double getFloorArea() { return floorArea; }
    public void setFloorArea(double floorArea) { this.floorArea = floorArea; }

    public int getNumberOfFloors() { return numberOfFloors; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }

    public String getFinishingLevel() { return finishingLevel; }
    public void setFinishingLevel(String finishingLevel) { this.finishingLevel = finishingLevel; }

    @Override
    public String toString() {
        return "Building{" +
                "floorArea=" + floorArea +
                ", numberOfFloors=" + numberOfFloors +
                ", finishingLevel='" + finishingLevel + '\'' +
                ", totalArea=" + getTotalArea() +
                '}';
    }
}