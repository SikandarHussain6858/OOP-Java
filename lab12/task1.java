package lab12;


public class task1 {

    // Method that throws an exception if the number is odd
    public static void checkEven(int number) throws Exception {
        if (number % 2 != 0) {
            throw new Exception("Exception: The number is odd.");
        } else {
            System.out.println("The number is even.");
        }
    }

    public static void main(String[] args) {
        try {
            int testNumber = 5;  // Change this value to test
            checkEven(testNumber); // Call the method
        } catch (Exception e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }
}

