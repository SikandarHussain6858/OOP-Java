import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        try(Scanner input = new Scanner(System.in)){
        System.out.println("Enter the size of array :");
        int size = input.nextInt();
        System.out.println("size :"+size);
        int[] array= new int[size];
        System.out.println("Enter the elements of array :");
        for (int i = 0; i < size; i++) {
            array[i]=input.nextInt();
        }
        System.out.println("array :");
        for(int i=0 ; i<size; i++){
            System.out.println(array[i]);
        }
        input.close();
    }
    }
    
}
