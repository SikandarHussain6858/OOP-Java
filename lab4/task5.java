package lab4;

import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the loan amount :");


        double loan_amount = input.nextDouble();
        System.out.println("Enter the loan period (in years) :");


        int period = input.nextInt();
        System.out.println("Interest Rate \t Monthly Payment \t Total Payment");

        // calculation of interest rates using loop
        for(double i = 5.0 ; i <= 10.0 ; i += 0.25){

            // calculating monthly interest rate
            double monthlyInterestRate = (i / 100) / 12;
            int numberOfMonths = period * 12;

            double Monthly_payment = (loan_amount * monthlyInterestRate) /
            (1 - Math.pow(1 + monthlyInterestRate, -numberOfMonths));

            //displaying the results using loop
            double totalPayment = Monthly_payment * numberOfMonths;
            System.out.printf("%.2f%%\t\t%.2f\t\t\t%.2f\n",i, Monthly_payment, totalPayment);
        }
        input.close();
    }
}
