package org.example.Gadgets;

import java.util.Objects;

public class Smartphone extends ElectronicDevice {

    private String operatingSystem;
    private int ramGB;
    private int storageGB;
    private int batteryCapacity;
    private int cameraMP;
    private boolean has5G;

    public Smartphone(String brand, String model, String color,
                      double price, int powerConsumption, double weight,
                      String operatingSystem, int ramGB, int storageGB,
                      int batteryCapacity, int cameraMP, boolean has5G) {

        super(brand, model, color, price, powerConsumption, weight);

        this.operatingSystem = operatingSystem;
        this.ramGB = ramGB;
        this.storageGB = storageGB;
        this.batteryCapacity = batteryCapacity;
        this.cameraMP = cameraMP;
        this.has5G = has5G;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Operating system: " + operatingSystem);
        System.out.println("RAM: " + ramGB + " GB");
        System.out.println("Storage: " + storageGB + " GB");
        System.out.println("Battery: " + batteryCapacity + " mAh");
        System.out.println("Camera: " + cameraMP + " MP");
        System.out.println("5G support: " + has5G);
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

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public int getCameraMP() {
        return cameraMP;
    }

    public void setCameraMP(int cameraMP) {
        this.cameraMP = cameraMP;
    }

    public boolean isHas5G() {
        return has5G;
    }

    public void setHas5G(boolean has5G) {
        this.has5G = has5G;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Smartphone that = (Smartphone) o;
        return ramGB == that.ramGB
                && storageGB == that.storageGB
                && batteryCapacity == that.batteryCapacity
                && cameraMP == that.cameraMP
                && has5G == that.has5G
                && Objects.equals(operatingSystem, that.operatingSystem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(operatingSystem, ramGB, storageGB, batteryCapacity, cameraMP, has5G);
    }

    @Override
    public String toString() {
        return "Smartphone{" +
                super.toString() +
                "operatingSystem='" + operatingSystem + '\'' +
                ", ramGB=" + ramGB +
                ", storageGB=" + storageGB +
                ", batteryCapacity=" + batteryCapacity +
                ", cameraMP=" + cameraMP +
                ", has5G=" + has5G +
                "} ";
    }
}
