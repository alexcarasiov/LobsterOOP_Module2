
package org.example.garage;

public class Motorcycle extends Vehicle {

    private String motorcycleType;
    private int engineCapacity;
    private boolean hasABS;
    private boolean hasSidecar;

    public Motorcycle(String manufacturer, String model,
                      int yearOfManufacture, String color,
                      int maxSpeed, double mileage,
                      String motorcycleType, int engineCapacity,
                      boolean hasABS, boolean hasSidecar) {

        super(manufacturer, model, yearOfManufacture,
                color, maxSpeed, mileage);

        this.motorcycleType = motorcycleType;
        this.engineCapacity = engineCapacity;
        this.hasABS = hasABS;
        this.hasSidecar = hasSidecar;
    }

    public String getMotorcycleType() {
        return motorcycleType;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Motorcycle type: " + motorcycleType);
        System.out.println("Engine capacity: " + engineCapacity + " cc");
        System.out.println("ABS: " + hasABS);
        System.out.println("Sidecar: " + hasSidecar);
    }
}
