package AnimalShelterManagementSystem;

// base class for all animals in the shelter
public class Animal {
    // basic info all animals have
    protected String name;
    protected int age;

    // constructor to set up a new animal
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // basic getters for animal properties
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // default sound method - overridden by specific animals
    public void makeSound() {
        System.out.println("Some generic animal sound");
    }

    // shows basic info about the animal
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
