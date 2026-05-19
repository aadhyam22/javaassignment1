import java.util.ArrayList;
import java.util.Scanner;

class Patient {
    int id;
    String name;
    int age;
    String disease;
    String doctor;

    Patient(int id, String name, int age, String disease, String doctor) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.doctor = doctor;
    }
}

public class HospitalManagementSystem {

    static ArrayList<Patient> list = new ArrayList<>();
    static int idCounter = 1;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        System.out.println("Welcome to Hospital Management System");

        do {
            System.out.println("\n1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                addPatient();
            } else if (choice == 2) {
                viewPatients();
            } else if (choice == 3) {
                updatePatient();
            } else if (choice == 4) {
                deletePatient();
            } else if (choice == 5) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Wrong choice, try again");
            }

        } while (choice != 5);
    }

    static void addPatient() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter disease: ");
        String disease = sc.nextLine();
        System.out.print("Enter doctor name: ");
        String doctor = sc.nextLine();

        Patient p = new Patient(idCounter, name, age, disease, doctor);
        list.add(p);
        idCounter++;
        System.out.println("Patient added!");
    }

    static void viewPatients() {
        if (list.size() == 0) {
            System.out.println("No patients found");
            return;
        }
        System.out.println("\n--- Patient List ---");
        for (int i = 0; i < list.size(); i++) {
            Patient p = list.get(i);
            System.out.println("ID: " + p.id);
            System.out.println("Name: " + p.name);
            System.out.println("Age: " + p.age);
            System.out.println("Disease: " + p.disease);
            System.out.println("Doctor: " + p.doctor);
            System.out.println("--------------------");
        }
    }

    static void updatePatient() {
        System.out.print("Enter patient ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id == id) {
                System.out.print("Enter new name: ");
                list.get(i).name = sc.nextLine();
                System.out.print("Enter new age: ");
                list.get(i).age = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter new disease: ");
                list.get(i).disease = sc.nextLine();
                System.out.print("Enter new doctor: ");
                list.get(i).doctor = sc.nextLine();
                System.out.println("Updated successfully");
                return;
            }
        }
        System.out.println("Patient not found");
    }

    static void deletePatient() {
        System.out.print("Enter patient ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id == id) {
                list.remove(i);
                System.out.println("Patient deleted");
                return;
            }
        }
        System.out.println("Patient not found");
    }
}