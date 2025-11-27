package lab7;
import java.util.Date;
import java.util.Scanner;

class Geometric {
    protected String color;
    protected boolean filled;
    protected Date datecreated;
    // creating default constructor for parent class
    public Geometric() {
        this.color = "white";
        this.filled = false;
        this.datecreated = new Date();
    }
    // perameterized constructor
    public Geometric(String color, boolean filled, Date datecreated) {
        this.color = color;
        this.filled = filled;
        this.datecreated = datecreated;
    }
    // making getter and setter methods 
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public Date getDateCreated() {
        return datecreated;
    }
    // toString method 
    @Override
    public String toString() {
        return "GeometricObject: color = " + color + ", filled = " + filled + ", dateCreated = " + datecreated;
    }
}

class Rectangle extends Geometric {
    private double width;
    private double height;
    // creating default constructor for rectangle
    public Rectangle() {
        super(); // Call default constructor of Geometric
        this.width = 1.0;
        this.height = 1.0;
    }
    // parameterised constructor with two variables
    public Rectangle(double width, double height) {
        super();
        this.width = width;
        this.height = height;
    }
    // parameterised constructor with multi variables
    public Rectangle(double width, double height, String color, boolean filled, Date datecreated) {
        super(color, filled, datecreated);
        this.width = width;
        this.height = height;
    }
    // getter and setter methods for rectangle class
    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }
    // calling toString method for rectangle
    @Override
    public String toString() {
        return "Rectangle: width = " + width + "\nheight = " + height + "\ncolor = " + getColor() + "\nfilled = " + isFilled();
    }
}
class Circle extends Geometric {
    private double radius;
    
    // creating default constructor
    public Circle() {
        super(); // Call default constructor of Geometric
        this.radius = 1.0;
    }

    public Circle(double radius) {
        super();
        this.radius=radius;
    }
    // constructor with parameters
    public Circle(double radius, String color, boolean filled, Date datecreated) {
        super(color, filled, datecreated);
        this.radius=radius;
    }
    // getter and setter methods
    public double getradius() {
        return radius;
    }

    public void setWidth(double radius) {
        this.radius=radius;
    }
    public double getArea() {
        return 3.14*(radius*radius);
    }

    public double getPerimeter() {
        return 2 * 3.14 * radius;
    }

    @Override
    public String toString() {
        return "Circle: \nradius = " + radius + "\ncolor = " + getColor() + "\nfilled = " + isFilled();
    }
}

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Getting user input
        System.out.print("Enter width: ");
        double width = scanner.nextDouble();

        System.out.print("Enter height: ");
        double height = scanner.nextDouble();

        System.out.print("Enter color: ");
        String color = scanner.next();

        System.out.print("Is filled? (true/false): ");
        boolean filled = scanner.nextBoolean();

        // Creating Rectangle object
        Rectangle rectangle3 = new Rectangle(width, height, color, filled, new Date());
        
        // Testing default constructor
        Rectangle rectangle1 = new Rectangle();
        System.out.println("Default Constructor:");
        System.out.println(rectangle1);
        System.out.println("Area: " + rectangle1.getArea());
        System.out.println("Perimeter: " + rectangle1.getPerimeter());
        System.out.println("--------------------------------");
       
        // Testing constructor with width and height
        Rectangle rectangle2 = new Rectangle(4.0, 5.0);
        System.out.println("Constructor with width & height:");
        System.out.println(rectangle2);
        System.out.println("Area: " + rectangle2.getArea());
        System.out.println("Perimeter: " + rectangle2.getPerimeter());
        System.out.println("--------------------------------");
        
        // Displaying rectangle details with all parameters taken as input
        System.out.println("\nRectangle Details:");
        System.out.println("Area: " + rectangle3.getArea());
        System.out.println("Perimeter: " + rectangle3.getPerimeter());
        System.out.println(rectangle3.toString());
        
        System.out.println("------Doing the same thing for Circle class-----------");
        // Now Getting user inputs for Circle 
        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();

        System.out.print("Enter color: ");
        String circlecolor = scanner.next();

        System.out.print("Is filled? (true/false): ");
        boolean circlefilled = scanner.nextBoolean();
        
        // Testing Default Constructor for Circle
        Circle c1 = new Circle();
        System.out.println("Default Constructor for Circle ");
        System.out.println(c1);
        System.out.println("Area: " + c1.getArea());
        System.out.println("Perimeter: " + c1.getPerimeter());
        System.out.println("--------------------------------");
        
        // Testing constructor with radius 
        Circle c2 = new Circle(radius);
        System.out.println("Constructor with width & height:");
        System.out.println(c2);
        System.out.println("Area: " + c2.getArea());
        System.out.println("Perimeter: " + c2.getPerimeter());
        System.out.println("--------------------------------");
        scanner.close();
 
    }
}
