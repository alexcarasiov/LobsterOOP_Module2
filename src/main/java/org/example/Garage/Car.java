
package org.example.Garage;

public class Car extends Vehicle {

    private int numberOfDoors;
    private int numberOfSeats;
    private String fuelType;
    private String transmission;
    private int trunkCapacity;

    public Car(String manufacturer, String model,
               int yearOfManufacture, String color,
               int maxSpeed, double mileage,
               int numberOfDoors, int numberOfSeats,
               String fuelType, String transmission,
               int trunkCapacity) {

        super(manufacturer, model, yearOfManufacture,
                color, maxSpeed, mileage);

        this.numberOfDoors = numberOfDoors;
        this.numberOfSeats = numberOfSeats;
        this.fuelType = fuelType;
        this.transmission = transmission;
        this.trunkCapacity = trunkCapacity;
    }

    @Override
    public String toString() {
        return "Car{" +
                super.toString() +
                "numberOfDoors=" + numberOfDoors +
                ", numberOfSeats=" + numberOfSeats +
                ", fuelType='" + fuelType + '\'' +
                ", transmission='" + transmission + '\'' +
                ", trunkCapacity=" + trunkCapacity +
                "} ";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Number of doors: " + numberOfDoors);
        System.out.println("Number of seats: " + numberOfSeats);
        System.out.println("Fuel type: " + fuelType);
        System.out.println("Transmission: " + transmission);
        System.out.println("Trunk capacity: " + trunkCapacity + " L");
    }
}
