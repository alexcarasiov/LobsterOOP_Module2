package org.example;

import org.example.Animals.Animal;
import org.example.Animals.Dog;
import org.example.Gadgets.ElectronicDevice;
import org.example.Gadgets.Laptop;
import org.example.Gadgets.Smartphone;
import org.example.Gadgets.Tablet;
import org.example.Garage.Car;
import org.example.Garage.Motorcycle;
import org.example.Garage.Vehicle;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        // ========== ANIMALS ==========
        List<Animal> animalsList = new ArrayList<>();
        System.out.println("===== ANIMALS =====");

        Animal animal = new Animal(
                "Leo", "Lion", 5, 190.5, "Male");

        Dog dog = new Dog(
                "Buddy", 3, 18.5, "Male",
                "Golden Retriever", true, true, "Ball");

        Dog dog1 = new Dog(
                "Hudy", 5, 21.0, "Female",
                "Red Retriever", true, false, "Ball");

        animal.displayInfo();

        System.out.println("\n--- Dogs ---");
        dog.displayInfo();
        System.out.println("\n------");
        dog1.displayInfo();

        animalsList.add(animal);
        animalsList.add(dog);
        animalsList.add(dog1);


        // ========== GADGETS ==========
        List<ElectronicDevice> gadgetsList = new ArrayList<>();
        System.out.println("\n===== GADGETS =====");

        Laptop laptop = new Laptop("Apple", "MacBook Pro", "Silver",
                2499.99, 96, 1.6,
                "M4 Pro", 24, 512, 14.0, true);

        Smartphone smartphone = new Smartphone("Samsung", "Galaxy S25", "Black",
                999.99, 10, 0.19,
                "Android", 12, 256, 4000, 50, true);

        Tablet tablet = new Tablet("Apple", "iPad Air", "Blue",
                699.99, 20, 0.46,
                "iPadOS", 8, 128, 11.0, true, true);

        System.out.println("\n--- Laptop ---");
        laptop.displayInfo();

        System.out.println("\n--- Smartphone ---");
        smartphone.displayInfo();

        System.out.println("\n--- Tablet ---");
        tablet.displayInfo();

        gadgetsList.add(laptop);
        gadgetsList.add(smartphone);
        gadgetsList.add(tablet);


        // ========== VEHICLES ==========
        List<Vehicle> vehiclesList = new ArrayList<>();
        System.out.println("\n===== VEHICLES =====");

        Vehicle vehicle = new Vehicle("Mercedes-Benz", "Sprinter",
                2022, "White", 160, 85000);

        Car car = new Car("BMW", "320d", 2023,
                "Black", 240, 15000,
                4, 5, "Diesel", "Automatic", 480);

        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", "Sportster",
                2021, "Black", 180, 12000,
                "Cruiser", 1200, true, false);

        System.out.println("\n--- Vehicle ---");
        vehicle.displayInfo();

        System.out.println("\n--- Auto ---");
        car.displayInfo();

        System.out.println("\n--- Motorcycle ---");
        motorcycle.displayInfo();

//        vehiclesList.add(vehicle);
        vehiclesList.add(car);
        vehiclesList.add(motorcycle);


        // ========== HUMAN ==========
        List<Human> humanList = new ArrayList<>();
        System.out.println("\n===== HUMAN =====");

        Human human = new Human("Alex", "Müller",
                22, "Male");

        Person person = new Person("Anna", "Meier", 28,
                "Female", "Zahnmedizin", "UA",
                "Köln", true, dog, car, gadgetsList);

        Person person1 = new Person("Anna", "Meier", 28,
                "Female", "Zahnmedizin", "UA",
                "Köln", true, null, car, List.of(smartphone));

        System.out.println("\n--- Human ---");
        human.displayInfo();

        System.out.println("\n--- Person ---");
        person.displayInfo();
        person.getCar().displayInfo();
        person.getDog().displayInfo();

        System.out.println("\n--- Person1 ---");
        person1.displayInfo();
//        person1.getDog().displayInfo();


        humanList.add(human);
        humanList.add(person);
        humanList.add(person1);

        System.out.println("----------H----------");
        humanList.get(1).displayInfo();
        System.out.println("----------P----------");
        humanList.get(2).displayInfo();
        System.out.println("----------P1----------");
        humanList.get(3).displayInfo();



    }
}
