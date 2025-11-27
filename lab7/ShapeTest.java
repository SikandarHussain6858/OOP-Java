package lab7;
// Abstract base class
abstract class Shape {
    public abstract String getType();
}

// Two-Dimensional Shape abstract class
abstract class TwoDimensionalShape extends Shape {
    public abstract double getArea();
}

// Three-Dimensional Shape abstract class
abstract class ThreeDimensionalShape extends Shape {
    public abstract double getArea();
    public abstract double getVolume();
}

// 2D Shapes
class Circle extends TwoDimensionalShape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String getType() {
        return "Circle";
    }

    @Override
    public String toString() {
        return getType() + " with radius " + radius;
    }
}

class Square extends TwoDimensionalShape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public String getType() {
        return "Square";
    }

    @Override
    public String toString() {
        return getType() + " with side " + side;
    }
}

class Triangle extends TwoDimensionalShape {
    private double base, height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public String getType() {
        return "Triangle";
    }

    @Override
    public String toString() {
        return getType() + " with base " + base + " and height " + height;
    }
}

// 3D Shapes
class Sphere extends ThreeDimensionalShape {
    private double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return 4 * Math.PI * radius * radius;
    }

    @Override
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    @Override
    public String getType() {
        return "Sphere";
    }

    @Override
    public String toString() {
        return getType() + " with radius " + radius;
    }
}

class Cube extends ThreeDimensionalShape {
    private double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return 6 * side * side;
    }

    @Override
    public double getVolume() {
        return side * side * side;
    }

    @Override
    public String getType() {
        return "Cube";
    }

    @Override
    public String toString() {
        return getType() + " with side " + side;
    }
}

class Tetrahedron extends ThreeDimensionalShape {
    private double edge;

    public Tetrahedron(double edge) {
        this.edge = edge;
    }

    @Override
    public double getArea() {
        return Math.sqrt(3) * edge * edge;
    }

    @Override
    public double getVolume() {
        return (Math.pow(edge, 3)) / (6 * Math.sqrt(2));
    }

    @Override
    public String getType() {
        return "Tetrahedron";
    }

    @Override
    public String toString() {
        return getType() + " with edge " + edge;
    }
}

// Main program to test the hierarchy
public class ShapeTest {
    public static void main(String[] args) {
        // Using an array of Shape references to store objects of different types
        Shape[] shapes = new Shape[6];

        // Storing objects in the array
        shapes[0] = new Circle(5.0);
        shapes[1] = new Square(4.0);
        shapes[2] = new Triangle(3.0, 6.0);
        shapes[3] = new Sphere(3.0);
        shapes[4] = new Cube(2.0);
        shapes[5] = new Tetrahedron(4.0);

        // Processing the array and displaying details
        for (Shape shape : shapes) {
            System.out.println(shape);

            if (shape instanceof TwoDimensionalShape) {
                System.out.println("Area: " + ((TwoDimensionalShape) shape).getArea());
            } else if (shape instanceof ThreeDimensionalShape) {
                System.out.println("Surface Area: " + ((ThreeDimensionalShape) shape).getArea());
                System.out.println("Volume: " + ((ThreeDimensionalShape) shape).getVolume());
            }

            System.out.println("--------------------------------");
        }
    }
}
