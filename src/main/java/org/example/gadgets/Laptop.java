package org.example.gadgets;


import org.example.Playable;

import java.util.Objects;

public class Laptop extends ElectronicDevice implements Playable {

    private String processor;
    private int ramGB;
    private int storageGB;
    private double screenSize;
    private boolean hasDedicatedGPU;

    public Laptop(String brand, String model, String color,
                  double price, int powerConsumption, double weight,
                  String processor, int ramGB, int storageGB,
                  double screenSize, boolean hasDedicatedGPU) {

        super(brand, model, color, price, powerConsumption, weight);

        this.processor = processor;
        this.ramGB = ramGB;
        this.storageGB = storageGB;
        this.screenSize = screenSize;
        this.hasDedicatedGPU = hasDedicatedGPU;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Processor: " + processor);
        System.out.println("RAM: " + ramGB + " GB");
        System.out.println("Storage: " + storageGB + " GB");
        System.out.println("Screen size: " + screenSize + " inches");
        System.out.println("Dedicated GPU: " + hasDedicatedGPU);
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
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

    public boolean isHasDedicatedGPU() {
        return hasDedicatedGPU;
    }

    public void setHasDedicatedGPU(boolean hasDedicatedGPU) {
        this.hasDedicatedGPU = hasDedicatedGPU;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                super.toString() +
                "processor='" + processor + '\'' +
                ", ramGB=" + ramGB +
                ", storageGB=" + storageGB +
                ", screenSize=" + screenSize +
                ", hasDedicatedGPU=" + hasDedicatedGPU +
                "} ";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Laptop laptop = (Laptop) o;
        return ramGB == laptop.ramGB
                && storageGB == laptop.storageGB
                && Double.compare(screenSize, laptop.screenSize) == 0
                && hasDedicatedGPU == laptop.hasDedicatedGPU
                && Objects.equals(processor, laptop.processor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(processor, ramGB, storageGB, screenSize, hasDedicatedGPU);
    }

    @Override
    public void play() {
        System.out.println(getBrand() + " " +getModel() + " is playing.");
    }
}

