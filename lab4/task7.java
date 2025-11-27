package lab4;
import java.util.Scanner;

public class task7{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the numbers :");
        int size = input.nextInt();
        System.out.println("Enter the elements of array :");
        Double[] array = new Double[size];
        for (int i = 0; i < size; i++) {
            array[i]=input.nextDouble();
        }
        int sum=0;
        for (int i = 0; i < size; i++) {
            sum+=array[i];
        }
        double mean = sum/size;
        System.out.println("Mean :"+ mean);
        double sumSquaredDifferences = 0;
        for (int i = 0; i < size; i++) {
            sumSquaredDifferences += Math.pow(array[i] - mean, 2);
        }
        
        double standardDeviation = Math.sqrt(sumSquaredDifferences / size);
        
        // Display the result
        System.out.printf("Standard Deviation: %.2f\n", standardDeviation);
        
        input.close();
    }
}