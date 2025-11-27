package lab4;

public class task6 {
    
    public static void main(String[] args) {
        System.out.println("This program will display all the possible combination picking two numbers from 1 to 7");
        int count=0;
        for (int i = 1; i <= 7 ; i++) {
            for(int j = i+1; j <= 7; j++){
                System.out.println(i+" "+j);
                count++;
            }
        }
        System.out.println("Total number of combination :"+count);
        }
}
