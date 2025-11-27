package lab4;

import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        try(Scanner Input = new Scanner(System.in)){
        System.out.println("Enter the current tution fee :");
        double current_tutionfee = Input.nextDouble();
        System.out.println("Enter the increase rate per year :");
        double rate = Input.nextDouble();
        rate = (rate/100);
        for (int i = 0; i < 10; i++) {
            double fee_increased = (current_tutionfee * rate);
            current_tutionfee = fee_increased + current_tutionfee;
        }
        System.out.printf("Tution Fee : $%.2f" , current_tutionfee);  

        double totalCost = 0;
        for (int year = 1; year <= 4; year++) {
            totalCost += current_tutionfee;
            current_tutionfee += current_tutionfee * rate;
        }
        System.out.printf("%nTotal cost for four years after 10th year: $%.2f%n", totalCost);
        Input.close();}
    }
    
}
