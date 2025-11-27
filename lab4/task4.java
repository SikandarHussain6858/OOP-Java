package lab4;

import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    System.out.println("Enter the number of students :");    
    int students = input.nextInt();
    
    String topStudent = "";
    int highestScore = 0;
    
    for (int i = 1; i <= students; i++) {
        System.out.println("Enter the Name of student :");
        String name = input.next();
        System.out.println("Enter "+name+"'s score :");
        int score = input.nextInt();
        
        if (score > highestScore) {
            highestScore = score;
            topStudent = name;
        }
    }
    System.out.println("The student with the highest score is " + topStudent + " with a score of " + highestScore);

    input.close();
    }
    
}
