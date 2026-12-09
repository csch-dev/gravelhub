package de.zupero.gravelhub;

public class Tour {
    private final String name;
    private final String description;
    private final double distance;
    private final int elevationGain;
    private final int duration;
    public Tour(String name, String description, double distance, int elevationGain, int duration) {
        this.name = name;
        this.description = description;
        this.distance = distance;
        this.elevationGain = elevationGain;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getDistance() {
        return distance;
    }

    public int getElevationGain() {
        return elevationGain;
    }

    public int getDuration() {
        return duration;
    }
}