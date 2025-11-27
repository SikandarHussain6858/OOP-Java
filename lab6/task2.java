package lab6;
class person{
    protected String name;
    protected String address;
    protected String phonenumber;
    protected String email;
    public person(String name, String address, String phonenumber, String email){
    this.name= name;
    this.address= address;
    this.phonenumber= phonenumber;
    this.email= email;
   }
   public String toString() {
   return "Class: Person, Name: " + name;
}
}
class Student extends person{
    public static final String FRESHMAN = "Freshman";
    public static final String SOPHOMORE = "Sophomore";
    public static final String JUNIOR = "Junior";
    public static final String SENIOR = "Senior";
    public String status;
    public Student(String status, String name, String address, String phonenumber, String email){
        super(name, address, phonenumber, email); 
        this.status=status;
    }
    @Override
    public String toString() {
    return "Class: Student, Name: " + name;
    }
}
class Employee extends person{
    private String office;
    private int salary;
    private Date datehired;
    public Employee(String office,int salary,Date datehired, String name, String address, String phonenumber, String email){
        super(name, address, phonenumber, email);
        this.office= office;
        this.salary= salary;
        this.datehired= datehired;
    }
    @Override
    public String toString() {
    return "Class: Employee, Name: " + name;
    }
}
class Faculty extends Employee{
    private int office_hours;
    private String rank;
    public Faculty(int office_hours, String rank, String office, int salary, Date datehired, String name, String address, String phonenumber, String email) {
        super(office, salary, datehired, name, address, phonenumber, email);
        this.office_hours = office_hours;
        this.rank = rank;
    }
    @Override
    public String toString() {
    return "Class: Faculty, Name: " + name;
    }
}
class Staff extends Employee{
    private String title;
    public Staff(String title, String office, int salary, Date datehired, String name, String address, String phonenumber, String email) {
        super(office, salary, datehired, name, address, phonenumber, email);
        this.title = title;
    }
    
    
    @Override
    public String toString() {
    return "Class: Staff, Name: " + name;
    }
}
class Date {
    private int day, month, year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    @Override
    public String toString() {
        return day + "/" + month + "/" + year;
    }
}

public class task2 {
    public static void main(String[] args) {
        person person = new person("Ali", "Islamabad", "123456789", "ali@example.com");
        Student student = new Student(Student.SOPHOMORE,"Sara", "Lahore", "987654321", "sara@example.com");
        Employee employee = new Employee("Room 101", 50000, new Date(10, 5, 2022), "Ahmed", "Karachi", "456789123", "ahmed@example.com");
        Faculty faculty = new Faculty(8, "Professor", "Room 202", 80000, new Date(15, 3, 2020), "Dr. Zain", "Peshawar", "321654987", "zain@example.com");
        Staff staff = new Staff("Office Manager", "Room 303", 40000, new Date(1, 1, 2021), "Hina", "Quetta", "159357852", "hina@example.com");
        
        System.out.println(person.toString());
        System.out.println(student.toString());
        System.out.println(employee.toString());
        System.out.println(faculty.toString());
        System.out.println(staff.toString());

        
    }
    
}
