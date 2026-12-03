package org.example.Gadgets;

import java.util.Objects;

public class Tablet extends ElectronicDevice {

    private String operatingSystem;
    private int ramGB;
    private int storageGB;
    private double screenSize;
    private boolean supportsStylus;
    private boolean hasCellular;

    public Tablet(String brand, String model, String color,
                  double price, int powerConsumption, double weight,
                  String operatingSystem, int ramGB, int storageGB,
                  double screenSize, boolean supportsStylus,
                  boolean hasCellular) {

        super(brand, model, color, price, powerConsumption, weight);

        this.operatingSystem = operatingSystem;
        this.ramGB = ramGB;
        this.storageGB = storageGB;
        this.screenSize = screenSize;
        this.supportsStylus = supportsStylus;
        this.hasCellular = hasCellular;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Operating system: " + operatingSystem);
        System.out.println("RAM: " + ramGB + " GB");
        System.out.println("Storage: " + storageGB + " GB");
        System.out.println("Screen size: " + screenSize + " inches");
        System.out.println("Stylus support: " + supportsStylus);
        System.out.println("Cellular support: " + hasCellular);
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public int getRamGB() {
        return ramGB;
    }

    public void setRamGB(int ramGB) {
        this.ramGB = ramGB;
    }

    public int getStorageGB() {
        return storageGB;
    }

    public void setStorageGB(int storageGB) {
        this.storageGB = storageGB;
    }

    public double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(double screenSize) {
        this.screenSize = screenSize;
    }

    public boolean isSupportsStylus() {
        return supportsStylus;
    }

    public void setSupportsStylus(boolean supportsStylus) {
        this.supportsStylus = supportsStylus;
    }

    public boolean isHasCellular() {
        return hasCellular;
    }

    public void setHasCellular(boolean hasCellular) {
        this.hasCellular = hasCellular;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tablet tablet = (Tablet) o;
        return ramGB == tablet.ramGB
                && storageGB == tablet.storageGB
                && Double.compare(screenSize, tablet.screenSize) == 0
                && supportsStylus == tablet.supportsStylus
                && hasCellular == tablet.hasCellular
                && Objects.equals(operatingSystem, tablet.operatingSystem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(operatingSystem, ramGB, storageGB, screenSize, supportsStylus, hasCellular);
    }

    @Override
    public String toString() {
        return "Tablet{" +
                super.toString() +
                "operatingSystem='" + operatingSystem + '\'' +
                ", ramGB=" + ramGB +
                ", storageGB=" + storageGB +
                ", screenSize=" + screenSize +
                ", supportsStylus=" + supportsStylus +
                ", hasCellular=" + hasCellular +
                "} " ;
    }
}
