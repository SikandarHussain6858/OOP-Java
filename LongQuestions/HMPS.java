package LongQuestions;
class user{
    public int id;
    public String name;
    public int age;
    user(int id, String name,int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String toString(){
        return "id: "+id+"\nname: "+name+"\nage: "+age;
    }
}
class patient extends user{
    protected String disease;
    protected boolean admitted;
    patient(int id , String name, int age, String disease,boolean admitted){
        super(id,name,age);
        this.disease = disease;
        this.admitted = admitted;
    }
    public void admit(){
        if(admitted == true){
            System.out.println("This patient is admitted");
        }else{
            System.out.println("this patient is not admitted");
        }
    }
    public void discharge(){
        if (admitted != true){
            System.out.println("this patient is discharged");
        }else{
            System.out.println("this patient is not discharged");
        }
    }
    @Override
    public String toString(){
        return super.toString()+"\ndisease: "+disease+"\nadmitted: "+admitted;
    }
}
class doctor extends user{
    protected String specialization;
    protected int maxpatient;
    doctor(int id, String name, int age, String specialization, int maxpatient){
        super(id, name, age);
        this.specialization = specialization;
        this.maxpatient = maxpatient;
    }
    void assignpatient(patient p){
        System.out.println("Patient assigned successfully!");
    }
    void dischargepatient(patient p){
        System.out.println("Patient discharged successfully!");
    }
    @Override
    public String toString(){
        return super.toString()+"\nspecialization: "+specialization+"\nmaxpatient: "+maxpatient;
    }
}
class admin extends user{
    protected String department;
    admin(int id, String name, int age, String department){
        super(id, name, age);
        this.department = department;
    }
    void adddoctor(doctor d){
        System.out.println("Doctor added successfully!");
    }
    void removedoctor(doctor d){
        System.out.println("Doctor removed successfully!");
    }
    void generatebill(patient p){
        System.out.println("Bill generated successfully!");
    }
    @Override
    public String toString(){
        return super.toString()+"\ndepartment: "+department;
    }
}
public class HMPS {
    
    public static void main(String[] args) {
        patient p1 = new patient(1, "John", 30, "Fever", true);
        doctor d1 = new doctor(2, "Dr. Smith", 45, "Cardiology", 10);
        admin a1 = new admin(3, "Alice", 35, "HR");
        
        System.out.println(p1);
        System.out.println(d1);
        System.out.println(a1);
        
        p1.admit();
        p1.discharge();
        
        d1.assignpatient(p1);
        d1.dischargepatient(p1);
        
        a1.adddoctor(d1);
        a1.removedoctor(d1);
        a1.generatebill(p1);
        
    }
}
