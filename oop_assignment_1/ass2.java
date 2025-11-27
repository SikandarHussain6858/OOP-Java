package oop_assignment_1;
import java.util.Scanner;

// User Management Module
abstract class User {
    protected String name;
    protected int id;
    protected String role;

    public User(String name, int id, String role) {
        this.name = name;
        this.id = id;
        this.role = role;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public String getRole() { return role; }
}

class Patient extends User {
    public Patient(String name, int id) {
        super(name, id, "Patient");
    }

    public void uploadVitals() {
        System.out.println(name + " uploaded vitals.");
    }

    public void viewFeedback() {
        System.out.println(name + " is viewing doctor feedback.");
    }

    public void scheduleAppointment() {
        System.out.println(name + " is scheduling an appointment.");
    }
}

class Doctor extends User {
    public Doctor(String name, int id) {
        super(name, id, "Doctor");
    }

    public void viewPatientData() {
        System.out.println("Doctor " + name + " is viewing patient data.");
    }

    public void provideFeedback() {
        System.out.println("Doctor " + name + " is providing feedback.");
    }

    public void manageAppointments() {
        System.out.println("Doctor " + name + " is managing appointments.");
    }
}

class Administrator extends User {
    public Administrator(String name, int id) {
        super(name, id, "Administrator");
    }

    public void manageUsers() {
        System.out.println("Administrator " + name + " is managing users.");
    }

    public void viewSystemLogs() {
        System.out.println("Administrator " + name + " is viewing system logs.");
    }
}

// Appointment Scheduling Module
class Appointment {
    private String date;
    private Doctor doctor;
    private Patient patient;
    private String status;

    public Appointment(String date, Doctor doctor, Patient patient, String status) {
        this.date = date;
        this.doctor = doctor;
        this.patient = patient;
        this.status = status;
    }

    public void displayAppointment() {
        System.out.println("Appointment on " + date + " with Dr. " + doctor.getName() +
                " for patient " + patient.getName() + " - Status: " + status);
    }
}

public class ass2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create users dynamically
        System.out.print("Enter Patient Name: ");
        String patientName = scanner.nextLine();
        System.out.print("Enter Patient ID: ");
        int patientId = Integer.parseInt(scanner.nextLine());
        Patient patient = new Patient(patientName, patientId);

        System.out.print("Enter Doctor Name: ");
        String doctorName = scanner.nextLine();
        System.out.print("Enter Doctor ID: ");
        int doctorId = Integer.parseInt(scanner.nextLine());
        Doctor doctor = new Doctor(doctorName, doctorId);

        System.out.print("Enter Administrator Name: ");
        String adminName = scanner.nextLine();
        System.out.print("Enter Administrator ID: ");
        int adminId = Integer.parseInt(scanner.nextLine());
        Administrator admin = new Administrator(adminName, adminId);

        while (true) {
            System.out.println("\n=== Welcome to the Healthcare System ===");
            System.out.println("1. Login as Patient");
            System.out.println("2. Login as Doctor");
            System.out.println("3. Login as Administrator");
            System.out.println("4. Exit");
            System.out.print("Choose your role: ");

            int roleChoice;
            try {
                roleChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            if (roleChoice == 1) {
                // Patient Menu
                while (true) {
                    System.out.println("\n--- Patient Menu ---");
                    System.out.println("1. Upload Vitals");
                    System.out.println("2. View Feedback");
                    System.out.println("3. Schedule Appointment");
                    System.out.println("4. Logout");
                    System.out.print("Enter your choice: ");
                    int patientChoice;
                    try {
                        patientChoice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        continue;
                    }

                    if (patientChoice == 1) {
                        patient.uploadVitals();
                    } else if (patientChoice == 2) {
                        patient.viewFeedback();
                    } else if (patientChoice == 3) {
                        patient.scheduleAppointment();
                    } else if (patientChoice == 4) {
                        break;
                    } else {
                        System.out.println("Invalid choice! Try again.");
                    }
                }

            } else if (roleChoice == 2) {
                // Doctor Menu
                while (true) {
                    System.out.println("\n--- Doctor Menu ---");
                    System.out.println("1. View Patient Data");
                    System.out.println("2. Provide Feedback");
                    System.out.println("3. Manage Appointments");
                    System.out.println("4. Logout");
                    System.out.print("Enter your choice: ");
                    int doctorChoice;
                    try {
                        doctorChoice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        continue;
                    }

                    if (doctorChoice == 1) {
                        doctor.viewPatientData();
                    } else if (doctorChoice == 2) {
                        doctor.provideFeedback();
                    } else if (doctorChoice == 3) {
                        doctor.manageAppointments();
                    } else if (doctorChoice == 4) {
                        break;
                    } else {
                        System.out.println("Invalid choice! Try again.");
                    }
                }

            } else if (roleChoice == 3) {
                // Administrator Menu
                while (true) {
                    System.out.println("\n--- Administrator Menu ---");
                    System.out.println("1. Manage Users");
                    System.out.println("2. View System Logs");
                    System.out.println("3. Logout");
                    System.out.print("Enter your choice: ");
                    int adminChoice;
                    try {
                        adminChoice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        continue;
                    }

                    if (adminChoice == 1) {
                        admin.manageUsers();
                    } else if (adminChoice == 2) {
                        admin.viewSystemLogs();
                    } else if (adminChoice == 3) {
                        break;
                    } else {
                        System.out.println("Invalid choice! Try again.");
                    }
                }

            } else if (roleChoice == 4) {
                System.out.println("Exiting... Thank you!");
                break;
            } else {
                System.out.println("Invalid choice! Try again.");
            }
        }

        scanner.close();
    }
}