package AnimalShelterManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

// main class to handle shelter operations
public class Main {
    // list to store all animals in shelter
    private static ArrayList<Animal> shelter = new ArrayList<>();
    // scanner for user input
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // keep running until user wants to exit
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getUserChoice();
            
            // handle user menu choices
            switch (choice) {
                case 1:
                    addNewAnimal();
                    break;
                case 2:
                    displayAllAnimals();
                    break;
                case 3:
                    processAdoption();
                    break;
                case 4:
                    searchAnimal();
                    break;
                case 5:
                    displayAdoptionDetails();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using the Animal Shelter Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    // shows main menu options to user
    private static void displayMenu() {
        System.out.println("\n=== Animal Shelter Management System ===");
        System.out.println("1. Add new animal");
        System.out.println("2. Display all animals");
        System.out.println("3. Process adoption");
        System.out.println("4. Search for animal");
        System.out.println("5. Display adoption details");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    // gets and validates user input
    private static int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // adds new pet to shelter
    private static void addNewAnimal() {
        // show options for adding pets
        System.out.println("\n=== Add New Animal ===");
        System.out.println("1. Add Dog");
        System.out.println("2. Add Cat");
        System.out.print("Enter choice: ");
        
        // get pet details from user
        int choice = getUserChoice();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine());

        // add specific type of pet
        if (choice == 1) {
            // add a dog
            System.out.print("Enter breed: ");
            String breed = scanner.nextLine();
            shelter.add(new Dog(name, age, breed));
            System.out.println("Dog added successfully!");
        } else if (choice == 2) {
            // add a cat
            System.out.print("Enter color: ");
            String color = scanner.nextLine();
            shelter.add(new Cat(name, age, color));
            System.out.println("Cat added successfully!");
        }
    }

    // shows all pets currently in shelter
    private static void displayAllAnimals() {
        // check if shelter is empty
        if (shelter.isEmpty()) {
            System.out.println("\nNo animals in the shelter.");
            return;
        }

        // list all pets with their details
        System.out.println("\n=== All Animals in Shelter ===");
        for (int i = 0; i < shelter.size(); i++) {
            System.out.println("\nAnimal #" + (i + 1));
            shelter.get(i).displayInfo();
            shelter.get(i).makeSound();
        }
    }

    // handles the adoption process
    private static void processAdoption() {
        // make sure there are pets to adopt
        if (shelter.isEmpty()) {
            System.out.println("\nNo animals available for adoption.");
            return;
        }

        // show available pets and process adoption
        System.out.println("\n=== Process Adoption ===");
        displayAllAnimals();
        System.out.print("Enter the number of the animal to adopt (1-" + shelter.size() + "): ");
        try {
            int choice = Integer.parseInt(scanner.nextLine()) - 1;
            if (choice >= 0 && choice < shelter.size()) {
                // remove adopted pet from shelter
                Animal adoptedAnimal = shelter.remove(choice);
                System.out.println("\nCongratulations! You've adopted " + adoptedAnimal.getName());
                if (adoptedAnimal instanceof Adoptable) {
                    ((Adoptable) adoptedAnimal).adoptionDetails();
                }
            } else {
                System.out.println("Invalid animal number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    // searches for a pet by name
    private static void searchAnimal() {
        System.out.println("\n=== Search Animal ===");
        System.out.print("Enter animal name to search: ");
        String searchName = scanner.nextLine().toLowerCase();
        
        // look for matching pets
        boolean found = false;
        for (Animal animal : shelter) {
            if (animal.getName().toLowerCase().contains(searchName)) {
                System.out.println("\nFound animal:");
                animal.displayInfo();
                animal.makeSound();
                if (animal instanceof Adoptable) {
                    ((Adoptable) animal).adoptionDetails();
                }
                found = true;
            }
        }
        
        // let user know if no matches found
        if (!found) {
            System.out.println("No animals found with that name.");
        }
    }

    // shows adoption info for all available pets
    private static void displayAdoptionDetails() {
        if (shelter.isEmpty()) {
            System.out.println("\nNo animals available for adoption.");
            return;
        }

        // display adoption details for each pet
        System.out.println("\n=== Adoption Details ===");
        for (Animal animal : shelter) {
            if (animal instanceof Adoptable) {
                animal.displayInfo();
                ((Adoptable) animal).adoptionDetails();
                System.out.println();
            }
        }
    }
}
