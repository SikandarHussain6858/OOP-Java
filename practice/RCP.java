package practice;

import java.util.Random;
import java.util.Scanner;

public class RCP {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
        System.out.println("0.Rock");
        System.out.println("1.Paper");
        System.out.println("2.Scissor");
        System.out.println("Enter your choice ");
        int x = input.nextInt();
        Random random = new Random();
        int y = random.nextInt(3);
        System.out.println("Computer's selection :"+y);
        if (x==0 && y==2 || x==1 && y==0 || x==2 && y==1){
            System.out.println("You won!");
        }else if(x==y){
            System.out.println("Match tied!");
        }else{
            System.out.println("You lost!");
        }
    }
  }
}
