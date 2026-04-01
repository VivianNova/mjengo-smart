package com.mjengo.facts;

public class UserInputFacts {

    private double floorArea;
    private int numberOfFloors;
    private String soilType;
    private String finishingLevel;
    private String location;
    private String userName;

    public UserInputFacts() {}

    public UserInputFacts(double floorArea, int numberOfFloors,
                          String soilType, String finishingLevel,
                          String location, String userName) {
        this.floorArea = floorArea;
        this.numberOfFloors = numberOfFloors;
        this.soilType = soilType;
        this.finishingLevel = finishingLevel;
        this.location = location;
        this.userName = userName;
    }

    public FactBase toFactBase() {
        FactBase factBase = new FactBase();
        factBase.addFact("floorArea", String.valueOf(floorArea));
        factBase.addFact("numberOfFloors", String.valueOf(numberOfFloors));
        factBase.addFact("soilType", soilType);
        factBase.addFact("finishingLevel", finishingLevel);
        factBase.addFact("location", location);
        factBase.addFact("userName", userName);
        return factBase;
    }

    public double getFloorArea() { return floorArea; }
    public void setFloorArea(double floorArea) { this.floorArea = floorArea; }

    public int getNumberOfFloors() { return numberOfFloors; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }

    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }

    public String getFinishingLevel() { return finishingLevel; }
    public void setFinishingLevel(String finishingLevel) { this.finishingLevel = finishingLevel; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    @Override
    public String toString() {
        return "UserInputFacts{" +
                "floorArea=" + floorArea +
                ", numberOfFloors=" + numberOfFloors +
                ", soilType='" + soilType + '\'' +
                ", finishingLevel='" + finishingLevel + '\'' +
                ", location='" + location + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }
}