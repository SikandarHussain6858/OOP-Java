package lab5;

import java.util.Scanner;

class Stack {
    private int[] stack;
    private int topofstack;
    private int sizeofstack;

    public Stack(int size) {
        this.sizeofstack = size; 
        stack = new int[sizeofstack]; 
        topofstack = -1;
    }

    public void push(int number) {
        if (topofstack == sizeofstack - 1) {
            System.out.println("Stack is full! Cannot push " + number);
        } else {
            stack[++topofstack] = number;
            System.out.println("Pushed number: " + number);
        }
    }

    public int pop() {
        if (topofstack < 0) {
            System.out.println("Stack is empty! Cannot pop.");
            return -1;
        } else {
            int number = stack[topofstack--]; 
            System.out.println("Popped: " + number);
            return number;
        }
    }

    public void displayStack() {
        if (topofstack < 0) {
            System.out.println("Stack is empty.");
        } else {
            System.out.print("Stack contents: ");
            for (int i = 0; i <= topofstack; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println(); 
        }
    }
}

public class task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the size of the stack:");
        int sizeofstack = input.nextInt();

        Stack stack = new Stack(sizeofstack); 

        for (int i = 0; i < sizeofstack; i++) {
            System.out.println("Enter number:");
            int number = input.nextInt();
            stack.push(number); 
        }

        stack.displayStack();

        while (true) {
            System.out.println("Do you want to pop a number? (1 for Yes / 2 for No)");
            int answer = input.nextInt();
            if (answer == 1) {
                stack.pop(); 
            } else {
                stack.displayStack();
                break; 
            }
        }
        stack.displayStack();
        input.close();
    }
}
