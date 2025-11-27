package lab10;
// creating class student
class Student{
    public String StudentId;
    public String StudentName;
    public int StudentAge;
    public String course;
    //constructor with studentID, name, and course
    Student(String StudentId, String StudentName, String course){
        this.StudentId = StudentId;
        this.StudentName = StudentName;
        this.course = course;
    }
    // constructor with studentID, name, age, and course
    Student(String StudentId, String StudentName, int StudentAge, String course){
        this.StudentId = StudentId;
        this.StudentName = StudentName;
        this.StudentAge = StudentAge;
        this.course = course;
    }
    // constructor with only name
    Student( String StudentName){
        this.StudentName = StudentName;
    }
    // method to display student details
    public void displayInfo(){
        System.out.println("--------------Student Details------------");
        System.out.println("Student ID: " + StudentId);
        System.out.println("Student Name: " + StudentName);
        System.out.println("Student Age: " + StudentAge);
        System.out.println("Course: " + course);
    }
}
public class enrollmentsystem {
    public static void main(String[] args) {
    
        // Using constructor with studentID, name, and course
        Student s1 = new Student("S101", "Ali", "Computer Science");

        // Using constructor with studentID, name, age, and course
        Student s2 = new Student("S102", "Sara", 21, "Business Management");

        // Using constructor with only name
        Student s3 = new Student("Zainab");

        // Display all student details
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
    }
    
}