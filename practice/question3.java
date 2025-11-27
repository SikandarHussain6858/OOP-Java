package practice;


// Base class Shape
class Shape {
    public int getArea(int l, int w) {
        return l * w;
    }

    public int getPerimeter(int l, int w) {
        return 2 * (l + w);
    }
}

// Subclass Square
class Square extends Shape {
    private int side;

    Square(int side) {
        this.side = side;
    }

    // Override getArea for square (l and w are equal)
    @Override
    public int getArea(int l, int w) {
        return super.getArea(side, side);  // Using square's side
    }

    @Override
    public int getPerimeter(int l, int w) {
        return 4 * side;  // Square has 4 equal sides
    }
}

// Subclass Rectangle
class Rectangle extends Shape {
    private int length, width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public int getArea(int l, int w) {
        return super.getArea(length, width);
    }

    @Override
    public int getPerimeter(int l, int w) {
        return super.getPerimeter(length, width);
    }
}

// Main class
public class question3 {
    public static void main(String[] args) {
        Square s1 = new Square(5);
        Rectangle s2 = new Rectangle(4, 6);

        System.out.println("Square Area: " + s1.getArea(5, 5));
        System.out.println("Square Perimeter: " + s1.getPerimeter(5, 5));

        System.out.println("Rectangle Area: " + s2.getArea(4, 6));
        System.out.println("Rectangle Perimeter: " + s2.getPerimeter(4, 6));
    }
}
