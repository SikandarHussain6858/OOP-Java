public class practiceq1 {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        int[] b = {0,2,3,4,5};
        for (int i = 0; i < a.length; i++) {
           try{
           int result = a[i]/b[i];
           System.out.println(result);
           }
           catch (ArithmeticException e){
            System.out.println("ArithmeticException");
           }
        }
    }
    
}
