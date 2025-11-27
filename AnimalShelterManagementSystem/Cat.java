package AnimalShelterManagementSystem;

// represents a cat in the shelter system
public class Cat extends Animal implements Adoptable {
    // specific to cats
    private String color;

    // sets up a new cat with its color
    public Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    // cats say meow!
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow Meow!");
    }

    // shows adoption info including color and fee
    @Override
    public void adoptionDetails() {
        System.out.println("Cat " + name + " is " + color + " colored. Adoption fee: $80.");
    }
}
