package org.example.humans;

import org.example.Employable;
import org.example.animals.Dog;
import org.example.gadgets.ElectronicDevice;
import org.example.garage.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Person extends Human implements Employable {

    private String profession;
    private String nationality;
    private String city;
    private boolean employed;
    private Car car;
    private List<ElectronicDevice> electronicDevices = new ArrayList<>();
    private Dog dog;

    public Person(String firstName, String lastName, int age, String gender,
                  String profession, String nationality, String city,
                  boolean employed, Dog dog, Car car, List<ElectronicDevice> electronicDevices) {

        super(firstName, lastName, age, gender);

        this.profession = profession;
        this.nationality = nationality;
        this.city = city;
        this.employed = employed;
        this.dog = dog;
        this.car = car;
        this.electronicDevices.addAll(electronicDevices);
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public Dog getDog() {
        if (dog == null) {

        }
        return dog;
    }

    public void setDog(Dog dog) {
        this.dog = dog;
    }

    public List<ElectronicDevice> getElectronicDevices() {
        return electronicDevices;
    }

    public void setElectronicDevices(List<ElectronicDevice> electronicDevices) {
        this.electronicDevices = electronicDevices;
    }

    public String getProfession() {
        return profession;
    }

    public String getNationality() {
        return nationality;
    }

    public String getCity() {
        return city;
    }

    public boolean isEmployed() {
        return employed;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Profession: " + profession);
        System.out.println("Nationality: " + nationality);
        System.out.println("City: " + city);
        System.out.println("Employed: " + employed);

        System.out.println("Auto: " + car);
        System.out.println("Dog: " + dog);
        System.out.println("Gadgets: " + electronicDevices);
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", age=" + getAge() +
                ", gender='" + getGender() + '\'' +
                ", profession='" + profession + '\'' +
                ", nationality='" + nationality + '\'' +
                ", city='" + city + '\'' +
                ", employed=" + employed +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Person person = (Person) o;

        return employed == person.employed
                && Objects.equals(profession, person.profession)
                && Objects.equals(nationality, person.nationality)
                && Objects.equals(city, person.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                super.hashCode(),
                profession,
                nationality,
                city,
                employed
        );
    }

    @Override
    public void work() {
        System.out.println("Person " + getFirstName() + " " + getLastName() + " is working.");
    }
}
