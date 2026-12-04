package org.example;

import org.example.animals.Animal;
import org.example.animals.Dog;
import org.example.counter.Calculator;
import org.example.counter.Counter;
import org.example.gadgets.*;
import org.example.gadgets.controller.MediaController;
import org.example.garage.Car;
import org.example.garage.Motorcycle;
import org.example.garage.Vehicle;
import org.example.humans.Human;
import org.example.humans.Person;

import java.util.ArrayList;
import java.util.List;


public class Main {
    static void main() {
//        callWorld();
//        calculate();

        Playable playerMusic = new MusicPlayer("Bose", "Sound4MusicPro", "Black", 78.99, 10, 0.09);
        playerMusic.play();

        MusicPlayer musicPlayer = new MusicPlayer("Apple", "iPod", "White", 78.99, 10, 0.09);
        musicPlayer.play();

        Playable playerVideo = new VideoPlayer("Apple", "VideoPro", "Black", 60.99, 9, 0.09);
        playerVideo.play();

        VideoPlayer videoPlayer = new VideoPlayer("Samsung", "S26VideoPro", "Black", 60.99, 9, 0.09);
        videoPlayer.play();

        Blander toshibaBlander = new Blander("Toshiba", "BlendUltra", "Red", 47.99, 10, 0.28);
        ElectronicDevice toshibaBlanderDevice = new Blander("Samsung", "BlandPro", "Yellow", 67.99, 9, 0.25);
        ElectronicDevice xiaomiDevice = new ElectronicDevice("Xiaomi", "Hero 5", "Blue", 23.99, 10, 0.15);

        List<Playable> playables = new ArrayList<>();
        playables.add(musicPlayer);
        playables.add(videoPlayer);
        playables.add(playerVideo);
        playables.add(playerMusic);
//        playables.add(toshibaBlanderDevice);

        List<ElectronicDevice> electronicDevices = new ArrayList<>();
        electronicDevices.add(toshibaBlander);
        electronicDevices.add(toshibaBlanderDevice);
        electronicDevices.add(musicPlayer);
        electronicDevices.add(videoPlayer);
        electronicDevices.add(xiaomiDevice);
//        electronicDevices.add(playerVideo);

        List<MusicPlayer> musicPlayers = new ArrayList<>();
        musicPlayers.add(musicPlayer);
//        musicPlayers.add(playerMusic);
//        musicPlayers.add(videoPlayer);
//        musicPlayers.add(toshibaBlander);
//        musicPlayers.add(toshibaBlanderDevice);

        System.out.println("------Playing...-------");
        MediaController mediaController = new MediaController();
        mediaController.playMedia(playables);
//        mediaController.playMedia(electronicDevices);
//        mediaController.playMedia(musicPlayers);
        System.out.println("---------------");

    }

    private static void calculate() {
        Counter counter1 = new  Counter();
        Counter counter2 = new Counter();
        Counter counter3 = new Counter();

        counter1.incrementInstanceCount();
        Counter.incrementTotalCount();
        System.out.println(counter1);

        counter2.incrementInstanceCount();
        counter2.incrementInstanceCount();
        counter2.incrementInstanceCount();
//        Counter.incrementTotalCount();
        System.out.println(counter2);

        counter3.incrementInstanceCount();
        Counter.incrementTotalCount();
        System.out.println(counter3);


        double add = Calculator.add(2,3);
        double div = Calculator.div(2,3);
        double mul = Calculator.mul(2,3);
        double sub = Calculator.sub(2,3);
        System.out.println(add+" ; "+div+" ; "+mul+" ; "+sub);

//        Calculator calculator = new Calculator();

        double addCalc = Calculator.add(2,3);
        double divCalc = Calculator.div(2,3);
        double mulCalc = Calculator.mul(2,3);
        double subCalc = Calculator.sub(2,3);
        System.out.println(addCalc+" ; "+divCalc+" ; "+mulCalc+" ; "+subCalc);

    }


    private static void callWorld() {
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
