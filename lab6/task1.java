package lab6;
class Animal{
    // creating instance variable name
    protected  String name;
    // constructor for parent class
    public Animal(String name){
        this.name = name;
    }
    // speak method for parent class
    public void speak(){
        System.out.println("An animal makes a sound");
    }
}
// creating sub class of animal class
class Dog extends Animal{
    private String breed ;
    // constructor of parent class
    public Dog(String name, String breed){
        // using super to use name from parent class
        super(name);
        this.breed= breed;
    }
    // using override function to override speak function
    @Override
    public void speak() {
        System.out.println("A dog barks");
    }
    
}
public class task1 {
    public static void main(String[] args) {
        // creating object of dog class
        Dog mydog = new Dog("Buddy","GoldRetriever");
        mydog.speak();
    }
    
}
