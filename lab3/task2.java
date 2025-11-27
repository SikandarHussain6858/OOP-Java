package lab3;
import java.util.Scanner;
public class task2{
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)){
        System.out.println("Enter the size of array :");
        int size = input.nextInt();
        System.out.println("size :"+size);
        int[] array= new int[size];
        System.out.println("Enter the elements of array :");
        for (int i = 0; i < size; i++) {
            array[i]=input.nextInt();
        }
        int greaterthan10 = 0;
        int equalto10 = 0;
        int lessthan10=0;
        for (int i = 0; i < size; i++) {
            if (array[i]>10) {
                greaterthan10++;
            }
            else if(array[i]==10){
                equalto10++;
            }
            else{
                lessthan10++;
            }
        }
        System.out.println("Count of number greater than 10:"+greaterthan10);
        System.out.println("Count of numbers equal to 10 :"+equalto10);
        System.out.println("Count of numbers less than 10 :"+lessthan10);
        input.close();
    }
    }
}