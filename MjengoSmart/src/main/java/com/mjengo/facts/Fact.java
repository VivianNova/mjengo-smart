package com.mjengo.facts;

public class Fact {

    private String name;
    private String value;

    public Fact() {}

    public Fact(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    @Override
    public String toString() {
        return "Fact{" +
                "name='" + name + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}
