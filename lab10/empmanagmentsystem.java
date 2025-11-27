package lab10;
class employee{
    public String name;
    public double salary;
    public String jobtitle;
    
    employee(String name, double salary, String jobtitle){
        this.name = name;
        this.salary = salary;
        this.jobtitle = jobtitle;
    }
    // method to display employee details
    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Job Title: " + jobtitle);
    }
    public void calculatebonus(){
        double bonus = salary * 0.1;
        System.out.println("Bonus: " + bonus);
    }

}
// manager class inheriting from employee class
class manager extends employee{
    public String department;
    manager(String name, double salary, String jobtitle, String department){
        super(name, salary, jobtitle);
        this.department = department;
    }
    public void display(){
        super.display();
        System.out.println("Department: " + department);
    }
    @Override
    public void calculatebonus(){
        double bonus = salary * 0.2;
        System.out.println("Bonus: " + bonus);
    }
}
// engineer class inheriting from employee class
class engineer extends employee{
    public String project;
    engineer(String name, double salary, String jobtitle, String project){
        super(name, salary, jobtitle);
        this.project = project;
    }
    public void display(){
        super.display();
        System.out.println("Project: " + project);
    }
    // overriding the calculatebonus method
    @Override
    public void calculatebonus(){
        double bonus = salary * 0.15;
        System.out.println("Bonus: " + bonus);
    }
}

public class empmanagmentsystem {
    public static void main(String[] args) {
        // Creating objects of employee, manager, and engineer classes
        employee emp1 = new employee("Sikandar Hussain", 50000, "Software Engineer");
        emp1.display();
        emp1.calculatebonus();
        
        manager mgr1 = new manager("Sheikh Muneeb Ahmed", 80000, "Project Manager", "IT");
        mgr1.display();
        mgr1.calculatebonus();
        
        engineer eng1 = new engineer("Sharjeel Farooq", 60000, "Data Engineer", "AI Project");
        eng1.display();
        eng1.calculatebonus();
    }
    
}
