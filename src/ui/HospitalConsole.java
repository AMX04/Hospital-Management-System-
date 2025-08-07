package ui;

import data.Patient;
import file.FileHandler;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.IOException;

public class HospitalConsole {
    private ArrayList<Patient> patients = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- Hospital Management Console ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Show Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Update Patient");
            System.out.println("6. Count Patients");
            System.out.println("7. Save to File");
            System.out.println("8. Load from File");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = getSafeIntInput();
            switch (choice) {
                case 1 -> addPatient();
                case 2 -> showPatients();
                case 3 -> searchPatient();
                case 4 -> deletePatient();
                case 5 -> updatePatient();
                case 6 -> showCount();
                case 7 -> savePatients();
                case 8 -> loadPatients();
                case 9 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private void addPatient() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        int age;
        while (true) {
            System.out.print("Enter Age: ");
            try {
                age = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid age. Please enter a valid number.");
            }
        }

        System.out.print("Enter Disease: ");
        String disease = scanner.nextLine();
        patients.add(new Patient(name, age, disease));
        System.out.println("Patient added.");
    }

    private void showPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    private void searchPatient() {
        System.out.print("Enter name to search: ");
        String name = scanner.nextLine();
        for (Patient p : patients) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + p);
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    private void deletePatient() {
        System.out.print("Enter name to delete: ");
        String name = scanner.nextLine();
        boolean removed = patients.removeIf(p -> p.getName().equalsIgnoreCase(name));
        System.out.println(removed ? "Patient deleted." : "Patient not found.");
    }

    private void updatePatient() {
        System.out.print("Enter name to update: ");
        String name = scanner.nextLine();
        for (Patient p : patients) {
            if (p.getName().equalsIgnoreCase(name)) {
                int newAge;
                while (true) {
                    System.out.print("Enter new Age: ");
                    try {
                        newAge = Integer.parseInt(scanner.nextLine());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Enter a number.");
                    }
                }
                p.setAge(newAge);
                System.out.print("Enter new Disease: ");
                p.setDisease(scanner.nextLine());
                System.out.println("Patient updated: " + p);
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    private void showCount() {
        System.out.println("Total patients: " + patients.size());
    }

    private void savePatients() {
        try {
            FileHandler.savePatients(patients);
            System.out.println("Patients saved.");
        } catch (IOException e) {
            System.out.println("Error saving patients.");
        }
    }

    private void loadPatients() {
        try {
            patients = FileHandler.loadPatients();
            System.out.println("Patients loaded.");
        } catch (IOException e) {
            System.out.println("Error loading patients.");
        }
    }

    private int getSafeIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }
}
