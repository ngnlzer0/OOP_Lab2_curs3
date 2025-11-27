package org.example.model;

public class Armament {
    private int rockets;
    private boolean hasRadar;

    public int getRockets() { return rockets; }
    public void setRockets(int rockets) { this.rockets = rockets; }

    public boolean isHasRadar() { return hasRadar; }
    public void setHasRadar(boolean hasRadar) { this.hasRadar = hasRadar; }

    @Override
    public String toString() {
        return "{rockets=" + rockets + ", radar=" + hasRadar + "}";
    }
}