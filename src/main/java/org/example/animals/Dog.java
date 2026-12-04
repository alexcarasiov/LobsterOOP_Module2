package org.example.animals;


import java.util.Objects;

public class Dog extends Animal {

    private String breed;
    private boolean isTrained;
    private boolean isVaccinated;
    private String favoriteToy;

    public Dog(String name, int age, double weight, String gender,
               String breed, boolean isTrained,
               boolean isVaccinated, String favoriteToy) {

        super(name, "Dog", age, weight, gender);

        this.breed = breed;
        this.isTrained = isTrained;
        this.isVaccinated = isVaccinated;
        this.favoriteToy = favoriteToy;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Breed: " + breed);
        System.out.println("Trained: " + isTrained);
        System.out.println("Vaccinated: " + isVaccinated);
        System.out.println("Favorite toy: " + favoriteToy);
    }

    public String getBreed() {
        return breed;
    }

    public boolean isTrained() {
        return isTrained;
    }

    public boolean isVaccinated() {
        return isVaccinated;
    }

    public String getFavoriteToy() {
        return favoriteToy;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "breed='" + breed + '\'' +
                ", isTrained=" + isTrained +
                ", isVaccinated=" + isVaccinated +
                ", favoriteToy='" + favoriteToy + '\'' +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Dog dog = (Dog) o;
        return isTrained == dog.isTrained
                && isVaccinated == dog.isVaccinated
                && Objects.equals(breed, dog.breed)
                && Objects.equals(favoriteToy, dog.favoriteToy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), breed, isTrained, isVaccinated, favoriteToy);
    }

}

