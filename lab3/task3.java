package lab3;
import java.util.Random;
import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        try(Scanner input = new Scanner(System.in)){
        System.out.println("Enter the size of array :");
        int size = input.nextInt();
        System.out.println("size :"+size);
        int[] array= new int[size];
        populateArray(array,size);
        printarray(array,size);
        sortArray(array,size);
        System.out.println("Enter the element you want to find :");
        int key = input.nextInt();
        System.out.println("key Present :" +findElement(array, key));
        input.close();
    }
    }
    public static void populateArray(int[] array,int size){
            Random rand = new Random();
            for (int i = 0; i < size; i++) {
            array[i]=rand.nextInt(100);
        }
    }
    public static void printarray(int[] array,int size){
        for(int number:array){
            System.out.println(number);
        }
    }
    public static void sortArray(int[] array,int size) {
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[j] < array[i]) { 
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
    
        System.out.println("After sorting:");
        for (int number : array) {
            System.out.println(number); 
        }
    }
    public static boolean findElement(int[] array, int key) {
        for (int number : array) {
            if (number == key) {
                return true; 
            }
        }
        return false; 
    }
    
}
