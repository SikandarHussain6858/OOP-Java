package lab10;
// creating super class shapes
class shapes{
    // defining method of calculate area
    public double calculateArea(){
        return 0.0;
    }
}
// creating subclass square
class square extends shapes{
    public int length;
    square(int length){
        this.length=length;
    }
    @Override
    public double calculateArea(){
        return (length*length);
    }
}
// creating subclass circle
class circle extends shapes{
    int radius;
    circle(int radius){
        this.radius=radius;
    }
    @Override
    public double calculateArea(){
        return 2*radius*3.14;
    }

}
// creating subclass rectangle
class rectangle extends shapes{
    int length;
    int width;
    rectangle(int length,int width){
        this.length=length;
        this.width=width;
    }
    @Override
    public double calculateArea(){
        return length*width;
    }
}

public class task2 {
    public static void main(String[] args) {
        square s = new square(5);
        System.out.println("Area of square is :"+s.calculateArea());
        circle c = new circle(5);
        System.out.printf("%s  %.2f %n","Area of circle ",c.calculateArea());
        rectangle r = new rectangle(5, 4);
        System.out.println("Area of rectangle is :"+ r.calculateArea());
        
    }
    
}
