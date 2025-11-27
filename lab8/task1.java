package lab8;
// defining parent abstract class and defining abstract method in it
abstract class shape{
    abstract void calculatearea();// abstract method 
}
// child class circle 
class circle extends shape{
    private double radius;
    public circle(double radius){
       this.radius= radius;
    }
    @Override // using abstract method that is defined in parent class
    public void calculatearea(){
        double area = Math.PI*(radius*radius); 
        System.out.printf("%s %.2f %n","Circle area :", area);
    }
}
class square extends shape{
    private double length;
    public square(double length){
        this.length=length;
    }
    @Override // using abstract method that is defined in parent class
    public void calculatearea(){
        double area = length*length;
        System.out.println("Square Area :"+area);
    }
}
class triangle extends shape{
    private double base;
    private double height;
    public triangle(double base, double height){
        this.base=base;
        this.height= height;
    }
    @Override // using astract method that is defined in parent class
    void calculatearea(){
        double area =  0.5*(base*height);
        System.out.println("Triangle Area :"+area);
    }
}    
public class task1 {
    public static void main(String[] args) {
        // creating objects of the classes
        shape shape1 = new circle(5);
        shape shape2 = new square(4);
        shape shape3 = new triangle(4,5);
        // calling calculatearea() method to display the results 
        shape1.calculatearea();
        shape2.calculatearea();
        shape3.calculatearea();
    }
    
}
