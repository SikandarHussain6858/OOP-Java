package lab5;

class Employee{
    public String firstname;
    public String lastname;
    public double salary;

public Employee(String firstname,String lastname,double salary){
    this.firstname=firstname;
    this.lastname=lastname;
    if (salary>0) {
        this.salary=salary;
    }else{
        this.salary=0;
    }
}
public String getfirstname(){
    return firstname;
}
public void setfirstname(String firstname){
    this.firstname=firstname;
}
public String getlastname(){
    return lastname;
}
public void setlastname(String lastname){
    this.lastname=lastname;
}
public double getsalary(){
    return salary;
}
public void setsalary(double salary){
    if (salary>0) {
        this.salary=salary;        
    }
}
public double getyearsalary(){
    return salary*12;
}
public void riseinsalary(){
    this.salary*=1.10;
}

}
public class task1 {
    public static void main(String[] args) {
        Employee Emp1 = new Employee("Sikandar", "Hussain",55000 );
        Employee Emp2 = new Employee("Umer", "Tanveer",50000 );
        Employee Emp3 = new Employee("Alap", "Gohr",54000 );
        Employee Emp4 = new Employee("Abdullah", "Farooq",55000 );
        
        
        System.out.println(Emp1.getfirstname() + " " + Emp1.getlastname() + "\tYearly Salary: " + Emp1.getyearsalary());
        System.out.println(Emp2.getfirstname() + " " + Emp2.getlastname() + "\t\tYearly Salary: " + Emp2.getyearsalary());
        System.out.println(Emp3.getfirstname() + " " + Emp3.getlastname() + "\t\tYearly Salary: " + Emp3.getyearsalary());
        System.out.println(Emp4.getfirstname() + " " + Emp4.getlastname() + "\t\tYearly Salary: " + Emp4.getyearsalary());

        Emp1.riseinsalary();
        Emp2.riseinsalary();
        Emp3.riseinsalary();
        Emp4.riseinsalary();

    
        System.out.println("Ater 10% Increase in salary");
        System.out.printf("%s %s\tYearly Salary: %.2f%n", Emp1.getfirstname(), Emp1.getlastname(), Emp1.getyearsalary());
        System.out.printf("%s %s\t\tYearly Salary: %.2f%n", Emp2.getfirstname(), Emp2.getlastname(), Emp2.getyearsalary());
        System.out.printf("%s %s\t\tYearly Salary: %.2f%n", Emp3.getfirstname(), Emp3.getlastname(), Emp3.getyearsalary());
        System.out.printf("%s %s\t\tYearly Salary: %.2f%n", Emp4.getfirstname(), Emp4.getlastname(), Emp4.getyearsalary());
    }

    
}