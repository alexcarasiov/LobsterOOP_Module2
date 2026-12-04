package org.example.gadgets;

public class Blander extends ElectronicDevice {

    public Blander(String brand, String model, String color, double price, int powerConsumption, double weight) {
        super(brand, model, color, price, powerConsumption, weight);
    }

    @Override
    public String toString() {
        return "Blander{} " + super.toString();
    }
}
