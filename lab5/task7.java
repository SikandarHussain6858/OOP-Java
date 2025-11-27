package lab5;

import java.util.Scanner;

class QuadraticEquation {
    private double a;
    private double b;
    private double c;

    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    //getter methods for each attribute
    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }
    //methods for calculating discriminent
    public double getDiscriminant() {
        return (b * b) - (4 * a * c);
    }

    public double getRoot1() {
        double discriminant = getDiscriminant();
        if (discriminant < 0) {
            return Double.NaN; 
        }
        return (-b + Math.sqrt(discriminant)) / (2 * a);
    }

    //method to get second root
    public double getRoot2() {
        double discriminant = getDiscriminant();
        if (discriminant < 0) {
            return Double.NaN;
        }
        return (-b - Math.sqrt(discriminant)) / (2 * a);
    }
}

public class task7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter values for a:");
        double a = input.nextDouble();
        System.out.println("Enter values for b:");
        double b = input.nextDouble();
        System.out.println("Enter values for c:");
        double c = input.nextDouble();

        // creating object of class QuadraticEquation
        QuadraticEquation equation = new QuadraticEquation(a, b, c);


        double discriminant = equation.getDiscriminant();
        if (discriminant > 0) {
            System.out.println("The equation has two roots: " + equation.getRoot1() + " and " + equation.getRoot2());
        } else if (discriminant == 0) {
            System.out.println("The equation has one root: " + equation.getRoot1());
        } else {
            System.out.println("The equation has no real roots.");
        }

        input.close();
    }
    
}
