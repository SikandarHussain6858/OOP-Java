package lab10;
class Bank{
    private String accountNumber;
    private String accholder;
    private double balance;
    
    Bank(String accountNumber,String accholder,double balance){
        this.accountNumber=accountNumber;
        this.accholder= accholder;
        this.balance=balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    // setter for accountNumber
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    // getter for balance
    public double getBalance() {
        return balance;
    }

    // setter for balance with non-negative check
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }

    // getter for accountHolder
    public String getAccountHolder() {
        return accholder;
    }

    // setter for accountHolder
    public void setAccountHolder(String accholder) {
        this.accholder = accholder;
    }

    // method to display account details
    public void displayAccountInfo() {
        System.out.println("Account Holder: " + accholder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }
}
public class bankingsystem {
    public static void main(String[] args) {
       
        // Creating a BankAccount object
        Bank acc1 = new Bank("123456","Sikandar", 200000);

        // Display initial info
        System.out.println("-----------------Initial Account Details--------------");
        acc1.displayAccountInfo();

        // Update values using setters
        acc1.setBalance(1500.50);
        acc1.setAccountHolder("Sikandar Hussain");

        // Attempting to set a negative balance
        acc1.setBalance(-500);

        // Display updated info
        System.out.println("\n----------------Updated Account Details-------------");
        acc1.displayAccountInfo();
    }
}