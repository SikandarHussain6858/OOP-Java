package lab4;
import java.util.Scanner;

public class task2{
    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);
        System.out.println("This Program will give solution for equation s = s' + v't + (1/2)a(t*t)");
        // Getting inputs from user
        System.out.println("value of s' :");
        int s0 = Input.nextInt();
        System.out.println("Value of v' :");
        int v0 = Input.nextInt();
        System.out.println("Value of a :");
        int a = Input.nextInt();
        System.out.println("value of t :");
        int t = Input.nextInt();
        // calculating the final output
        double s = s0 + (v0 * t) + (0.5 * a * t * t);
        // displaying the results
        System.out.println("The Solution of this equation using given values is :"+s);
        Input.close();
    }
}