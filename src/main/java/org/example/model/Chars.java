package org.example.model;

public class Chars {
    private PlaneType type;
    private int crew;
    private Armament armament; // Може бути null

    public PlaneType getType() { return type; }
    public void setType(PlaneType type) { this.type = type; }

    public int getCrew() { return crew; }
    public void setCrew(int crew) { this.crew = crew; }

    public Armament getArmament() { return armament; }
    public void setArmament(Armament armament) { this.armament = armament; }

    @Override
    public String toString() {
        return "Chars{type=" + type + ", crew=" + crew +
                ", armament=" + (armament != null ? armament : "None") + "}";
    }
}