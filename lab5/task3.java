package lab5;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

class HealthProfile{
    private String firstname;
    private String lastname;
    private String gender;
    private int Bdate;
    private int Bmonth;
    private int Byear;
    private int height;
    private int weight;

    public HealthProfile( String firstname, String lastname, String gender, int Bdate, int Bmonth, int Byear, int height, int weight) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.gender = gender;
        if(Bdate>0 && Bdate<32) {
            this.Bdate = Bdate;
        }
        if (Bmonth<13 && Bmonth> 0) {
            this.Bmonth = Bmonth;
        }
        this.Byear = Byear;
        this.height = height;
        this.weight = weight;
    }
    public String getfirstname(){
        return firstname;
    }
    public void setfirstname(String firstname){
        this.firstname = firstname;
    }
    public String getlastname(){
        return lastname;
    }
    public void setlastname(String lastname){
        this.lastname = lastname;
    }
    public String getgender(){
        return gender;
    }
    public void setgender(String gender){
        this.gender = gender;
    }
    public int getBdate(){
        return Bdate;
    }
    public void setBdate(int Bdate){
        this.Bdate = Bdate;
    }
    public int getmonth(){
        return Bmonth;
    }
    public void setBmonth(int Bmonth){
        this.Bmonth = Bmonth;
    }
    public int getByear(){
        return Byear;
    }
    public void setByear(int Byear){
        this.Byear = Byear;
    }
    public int getheight(){
        return height;
    }
    public void setheight(int height){
        this.height = height;
    }
    public int getweight(){
        return weight;
    }
    public void setweight(int weight){
        this.weight = weight;
    }
    public int getAge() {
        LocalDate birthDate = LocalDate.of(Byear, Bmonth, Bdate);
        LocalDate currentDate = LocalDate.now();
        int age = Period.between(birthDate, currentDate).getYears();
        return age;
    }
    public int maxheartrate(){
        return 220 - getAge();
    }
    public String currentheartrate() {
        double lowerBound = maxheartrate() * 0.5;
        double upperBound = maxheartrate() * 0.85;
        return String.format("%.1f - %.1f", lowerBound, upperBound);
    }
    public double getBMI() {
        double heightInMeters = height / 100.0; 
        double bmi = weight / (heightInMeters * heightInMeters);
        return Math.round(bmi * 10.0) / 10.0; // Rounds to 1 decimal place
    }
    
    public void displayBMIChart() {
        System.out.println("\nBMI VALUES");
        System.out.println("Underweight: less than 18.5");
        System.out.println("Normal: between 18.5 and 24.9");
        System.out.println("Overweight: between 25 and 29.9");
        System.out.println("Obese: 30 or greater");
    }
    public void displayinfo(){
        System.out.println("--------------- Health Profile ---------------");
        System.out.printf("Name              : %s %s%n", firstname, lastname);
        System.out.printf("Gender            : %s%n", gender);
        System.out.printf("Date of Birth     : %02d/%02d/%d%n", Bmonth, Bdate, Byear);
        System.out.printf("Age               : %d Years%n", getAge());
        System.out.printf("Max Heart Rate    : %d bpm%n", maxheartrate());
        System.out.printf("Target Heart Range: %s bpm%n", currentheartrate());
        System.out.printf("BMI               : %.1f%n", getBMI());
        System.out.println("----------------------------------------------");
        displayBMIChart();
    }
}

public class task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter patient's first name :");
        String firstname = input.nextLine();
        System.out.println("Enter patient's last name :");
        String lastname = input.nextLine();
        System.out.println("Gender(Male/Female):");
        String gender = input.nextLine();
        System.out.println("Enter Birth Date(1-31):");
        int Bdate = input.nextInt();
        System.out.println("Enter Birth Month(1-12):");
        int Bmonth = input.nextInt();
        System.out.println("Enter Birth Year :");
        int Byear = input.nextInt();
        System.out.println("Enter Height(cm):");
        int height = input.nextInt();
        System.out.println("Enter Weight(KG) :");
        int weight = input.nextInt();

        HealthProfile person = new HealthProfile(firstname,lastname,gender,Bdate,Bmonth,Byear,height,weight);
        person.displayinfo();
        input.close();

    }

}
