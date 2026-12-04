package org.example.gadgets;

import org.example.Playable;
import org.example.counter.Calculator;

public class ElectronicDevice {
    private String brand;
    private String model;
    private String color;
    private double price;
    private int powerConsumption;
    private double weight;

    public ElectronicDevice(String brand, String model, String color,
                      double price, int powerConsumption,
                      double weight) {

        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
        this.powerConsumption = powerConsumption;
        this.weight = weight;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public double getPrice() {
        return price;
    }

    public int getPowerConsumption() {
        return powerConsumption;
    }

    public double getWeight() {
        return weight;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price + " EUR");
        System.out.println("Power consumption: "
                + powerConsumption + " W");
        System.out.println("Weight: " + weight + " kg");
    }
}
