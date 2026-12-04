
package org.example.garage;

public class Vehicle {

    private String manufacturer;
    private String model;
    private int yearOfManufacture;
    private String color;
    private int maxSpeed;
    private double mileage;

    public Vehicle(String manufacturer, String model,
                   int yearOfManufacture, String color,
                   int maxSpeed, double mileage) {

        this.manufacturer = manufacturer;
        this.model = model;
        this.yearOfManufacture = yearOfManufacture;
        this.color = color;
        this.maxSpeed = maxSpeed;
        this.mileage = mileage;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }

    public String getColor() {
        return color;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public double getMileage() {
        return mileage;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", yearOfManufacture=" + yearOfManufacture +
                ", color='" + color + '\'' +
                ", maxSpeed=" + maxSpeed +
                ", mileage=" + mileage +
                '}';
    }

    public void displayInfo() {
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Year: " + yearOfManufacture);
        System.out.println("Color: " + color);
        System.out.println("Maximum speed: " + maxSpeed + " km/h");
        System.out.println("Mileage: " + mileage + " km");
    }
}
