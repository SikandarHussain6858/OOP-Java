package practice;
class Employee{
    public void work(){
       System.out.println("Yes this emplyee works here");
    }
    public void getsalary(){
        System.out.println("yes this employee gets salary from here ");
    }

}
class HR_manager extends Employee{
    public void addemployee(){
        System.out.println("employee added");
    }
}
public class question4 {
    public static void main(String[] args) {
        HR_manager c1 = new HR_manager();
        c1.addemployee();
        c1.getsalary();
        c1.work();
    }
}
