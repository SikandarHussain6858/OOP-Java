package AnimalShelterManagementSystem;

// represents a dog in the shelter system
public class Dog extends Animal implements Adoptable {
    // specific to dogs
    private String breed;

    // sets up a new dog with its breed
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    // dogs say woof!
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof Woof!");
    }

    // shows adoption info including breed and fee
    @Override
    public void adoptionDetails() {
        System.out.println("Dog " + name + " is a " + breed + ". Adoption fee: $100.");
    }
}
