package GUI;
import javax.swing.JOptionPane;
public class gui1 {
    public static void main(String[] args) {
        String firstnum = JOptionPane.showInputDialog("Enter first number");
        String secondnum = JOptionPane.showInputDialog("Enter second number");
        int num1 = Integer.parseInt(firstnum);
        int num2 = Integer.parseInt(secondnum);
        int sum = num1 + num2;
        JOptionPane.showMessageDialog(null, "Sum of two numbers is " + sum);
    }
}
