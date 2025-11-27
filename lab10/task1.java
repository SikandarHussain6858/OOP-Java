package lab10;
// creating class employee
class Employee{
    // instanse variables
    public String name;
    public int id;
    public String position;
    public int salary;
    // constructor
    Employee(String name,int id,String position,int salary){
        this.name=name;
        this.id=id;
        this.position=position;
        this.salary=salary;
    }
    // display info method to display the resutls
    public void displayinfo(){
        System.out.println("----------------Employee Details----------------");
        System.out.println("Employee Name :" + name);
        System.out.println("Employee id :"+ id);
        System.out.println("Employee position :"+position);
        System.out.println("Employee salary :"+salary);
    }
}
public class task1 {
    public static void main(String[] args) {
        // before update
        System.out.println("Before Update");
        Employee emp1 = new Employee("Sikandar", 502808, "ML Engineer", 150000);
        Employee emp2 = new Employee("Muneeb", 502898, "web developer", 100000);

        emp1.displayinfo();
        emp2.displayinfo();
        // updating the information
        emp1.position = "CEO";
        emp1.salary = 5000000;
        emp2.name = "Sheikh Muneeb Ahmed";
        emp2.id = 57468;
        // after updating
        System.out.println("After Updating");
        emp1.displayinfo();
        emp2.displayinfo();


    }
    
}
