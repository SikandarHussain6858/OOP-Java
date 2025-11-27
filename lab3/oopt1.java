package lab3;

import java.util.Scanner;

public class oopt1 {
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
        System.out.println("After Swaping :");
        int temp =array[0];
        array[0]=array[size-1];
        array[size-1]=temp;
        for(int i = 0; i<size;i++){
            System.out.println(array[i]);
        }
        input.close();
    }
    }
    
}
