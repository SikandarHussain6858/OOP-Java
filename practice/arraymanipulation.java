package practice;
import java.util.Arrays;
public class arraymanipulation {
    public static void main(String[] args) {
    
        double[] arr = {5.0,4.0,6.0,1.0,2.0};
        Arrays.sort(arr);

        for(double i :arr){
            System.out.printf("%.1f ",i);
        }
        // int[] filledarray= new int[10];
        // Arrays.fill(filledarray,5);
        // for(int i :filledarray){
        //     System.out.println(i);
        // }
        int location = Arrays.binarySearch(arr, 6);
        System.out.println(location);
    }
}
