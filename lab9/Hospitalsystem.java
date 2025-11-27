import java.util.Date;
import java.util.ArrayList;

// Removed the Hospital class as it is now in its own file.
    // Creating Department class
class Department {
    private String departmentName;
    private ArrayList<TeamMember> staff;

    Department(String departmentName, ArrayList<TeamMember> team) {
        this.departmentName = departmentName;
        setTeam(team);
    }
    // Getters for all attributes
    public String getDepartmentName() {
        return departmentName;
    }

    public ArrayList<TeamMember> getTeam() {
        return staff;
    }
    // Setters for all attributes
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setTeam(ArrayList<TeamMember> team) {
        this.staff = team;
    }
    // step no 4 : Adding and removing team members
    public void addTeamMembers(TeamMember...members) {
        for (TeamMember member : members) {
            staff.add(member);
        }
    }

    public void removeTeamMembers(TeamMember...members) {
        for (TeamMember member : members) {
            staff.remove(member);
        }
    }

    @Override
    public String toString() {
        return String.format("Department Name: %s", getDepartmentName());
    }
}
// Creating TeamMember class step no 5
abstract class TeamMember {
    //step no 6 
    protected String fullName;
    protected String uniqueId;
    protected String gender;
    protected Date joiningDate;
    protected final Integer MAX_HOURS = 12;//step no 7
    
    TeamMember(String fullName, String uniqueId, String gender, Date joiningDate) {
        this.fullName = fullName;
        this.uniqueId = uniqueId;
        this.gender = gender;
        this.joiningDate = joiningDate;
    }
    // Getters for all attributes
    public String getFullName() {
        return fullName;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public String getGender() {
        return gender;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public Integer getMaxHours() {
        return MAX_HOURS;
    }
    // Setters for all attributes
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }

    @Override
    public String toString() {
        return String.format("Name: %s, ID: %s, Gender: %s, Joining Date: %s", 
            getFullName(), getUniqueId(), getGender(), getJoiningDate().toString());
    }
}
// Creating Nurse class step no 5
class Nurse extends TeamMember {
    
    Nurse(String fullName, String uniqueId, String gender, Date joiningDate) {
        super(fullName, uniqueId, gender, joiningDate);
    }

    @Override
    public String toString() {
        return String.format("Nurse - %s\n", super.toString());
    }
}
// Creating Doctor class step no 5
abstract class Doctor extends TeamMember {
    protected String expertise;

    Doctor(String fullName, String uniqueId, String gender, Date joiningDate, String expertise) {
        super(fullName, uniqueId, gender, joiningDate);
        this.expertise = expertise;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    @Override
    public String toString() {
        return String.format("Doctor - Name: %s, ID: %s, Gender: %s, Joining Date: %s, Expertise: %s", 
            getFullName(), getUniqueId(), getGender(), getJoiningDate().toString(), getExpertise());
    }

    public void reviewReport(Patient patient) {
        System.out.printf("Doctor %s is reviewing the report of Patient: %s\nReport: %s\n", 
            getFullName(), patient.getName(), patient.getReport());
    }

    public abstract void provideTreatment(Patient patient);
}
// Creating Surgeon class step no 8
class Surgeon extends Doctor {
    private ArrayList<Patient> assignedPatients;
    
    Surgeon(String fullName, String uniqueId, String gender, Date joiningDate, String expertise) {
        super(fullName, uniqueId, gender, joiningDate, expertise);
        this.assignedPatients = new ArrayList<>();
    }

    Surgeon(String fullName, String uniqueId, String gender, Date joiningDate, String expertise, ArrayList<Patient> assignedPatients) {
        super(fullName, uniqueId, gender, joiningDate, expertise);
        setAssignedPatients(assignedPatients);
    }
    // each surgeon can have multiple patients step no 10
    public ArrayList<Patient> getAssignedPatients() {
        return assignedPatients;
    }

    public void setAssignedPatients(ArrayList<Patient> assignedPatients) {
        this.assignedPatients = assignedPatients;
    }

    public void addAssignedPatients(Patient...patients) {
        for (Patient patient : patients) {
            this.assignedPatients.add(patient);
        }
    }

    public void removeAssignedPatients(Patient...patients) {
        for (Patient patient : patients) {
            this.assignedPatients.remove(patient);
        }
    }

    @Override
    public void provideTreatment(Patient patient) {
        patient.setReport(String.format("Surgical procedure by Dr. %s - Requires further observation", getFullName()));
        addAssignedPatients(patient);
        patient.setAssignedDoctor(this);
    }
}
// Creating SeniorDoctor class step no 8
class SeniorDoctor extends Doctor {
    private ArrayList<Patient> assignedPatients;
    
    SeniorDoctor(String fullName, String uniqueId, String gender, Date joiningDate, String expertise) {
        super(fullName, uniqueId, gender, joiningDate, expertise);
        this.assignedPatients = new ArrayList<>();
    }
    SeniorDoctor(String fullName, String uniqueId, String gender, Date joiningDate, String expertise, ArrayList<Patient> assignedPatients) {
        super(fullName, uniqueId, gender, joiningDate, expertise);
        setAssignedPatients(assignedPatients);
    }
    // each senior doctor can have multiple patients step no 10
    public ArrayList<Patient> getAssignedPatients() {
        return assignedPatients;
    }

    public void addAssignedPatients(Patient...patients) {
        for (Patient patient : patients) {
            this.assignedPatients.add(patient);
        }
    }

    public void removeAssignedPatients(Patient...patients) {
        for (Patient patient : patients) {
            this.assignedPatients.remove(patient);
        }
    }

    public void setAssignedPatients(ArrayList<Patient> assignedPatients) {
        this.assignedPatients = assignedPatients;
    }

    @Override
    public void provideTreatment(Patient patient) {
        patient.setReport(String.format("General checkup by Dr. %s - Prescribed medication", getFullName()));
        addAssignedPatients(patient);
        patient.setAssignedDoctor(this);
    }
}
// Creating Intern class step no 8
class Intern extends Doctor {
    // Interns are supervised by a senior doctor step no 9
    private SeniorDoctor mentor;

    Intern(String fullName, String uniqueId, String gender, Date joiningDate, String expertise, SeniorDoctor mentor) {
        super(fullName, uniqueId, gender, joiningDate, expertise);
        this.mentor = mentor;
    }

    public void setMentor(SeniorDoctor mentor) {
        this.mentor = mentor;
    }

    public SeniorDoctor getMentor() {
        return mentor;
    }

    @Override
    public String toString() {
        return String.format("Intern\n" + super.toString() + "Mentor: %s", mentor.getFullName());
    }

    @Override
    public void provideTreatment(Patient patient) {
        patient.setReport(String.format("Initial assessment by Intern %s under supervision of Dr. %s", 
            getFullName(), mentor.getFullName()));
        patient.setAssignedDoctor(this);
    }
}
// Creating Patient class step no 13
class Patient {
    private String name;
    private Date birthDate;
    private String gender;
    private Date admissionDate;
    private String report;
    private Doctor assignedDoctor;
    private int daysOfStay;

    Patient(String name, Date birthDate, String gender, Date admissionDate, int daysOfStay) {
        this.name = name;
        this.birthDate = birthDate;
        this.gender = gender;
        this.admissionDate = admissionDate;
        this.daysOfStay = daysOfStay;
        this.report = "";
    }

    // getters and setters
    public String getName() { 
        return name;
    }
    public Date getBirthDate() { 
        return birthDate; 
    }
    public String getGender() { 
        return gender; 
    }
    public Date getAdmissionDate() { 
        return admissionDate; 
    }
    public String getReport() { 
        return report; 
    }
    public Doctor getAssignedDoctor() {
        return assignedDoctor; 
    }
    public int getDaysOfStay() { 
        return daysOfStay; 
    }

    public void setReport(String report) { 
        this.report = report; 
    }
    public void setAssignedDoctor(Doctor doctor) { 
        this.assignedDoctor = doctor; 
    }
}

public class Hospitalsystem {
    public static void main(String[] args) {
        // Create doctors 
        SeniorDoctor drKhalil = new SeniorDoctor("Dr. Khalil Ahmed", "SD001", "male", new Date(), "General Medicine");
        Surgeon drZainab = new Surgeon("Dr. Zainab Khan", "SG001", "female", new Date(), "Cardiac Surgery");
        Intern drImran = new Intern("Dr. Imran Ali", "IN001", "male", new Date(), "General Medicine", drKhalil);

        // Create patients
        Patient patient1 = new Patient("Ahmed Raza", new Date(1980, 5, 15), "male", new Date(), 7);
        Patient patient2 = new Patient("Fatima Malik", new Date(1992, 8, 20), "female", new Date(), 3);
        Patient patient3 = new Patient("Bilal Khan", new Date(1975, 3, 10), "male", new Date(), 1);

        // Scenario 1: Cardiac surgery case
        System.out.println("=== Scenario 1: Cardiac Surgery ===");
        drZainab.provideTreatment(patient1);
        System.out.println("Patient Name: " + patient1.getName());
        System.out.println("Treatment Details: " + patient1.getReport());
        System.out.println();

        // Scenario 2: General checkup with senior doctor
        System.out.println("=== Scenario 2: General Checkup ===");
        drKhalil.provideTreatment(patient2);
        System.out.println("Patient Name: " + patient2.getName());
        System.out.println("Treatment Details: " + patient2.getReport());
        System.out.println();

        // Scenario 3: Initial assessment by intern
        System.out.println("=== Scenario 3: Intern's Assessment ===");
        drImran.provideTreatment(patient3);
        System.out.println("Patient Name: " + patient3.getName());
        System.out.println("Treatment Details: " + patient3.getReport());
    }
}