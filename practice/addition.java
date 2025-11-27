package practice;
import javax.swing.JOptionPane;



public class addition {
    public static void main(String[] args) {
        String input1 = JOptionPane.showInputDialog("Enter the first number:");
        String input2 = JOptionPane.showInputDialog("Enter the second number:");
        int number1 = Integer.parseInt(input1);
        int number2 = Integer.parseInt(input2);
        int sum = number1 + number2;
        JOptionPane.showMessageDialog(null, "The sum is: " + sum);
    }
}
