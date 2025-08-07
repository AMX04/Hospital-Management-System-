// package main;

// import java.util.ArrayList;
// import java.util.Scanner;

// public class PatientMenu {
//     private Login login;
//     private ArrayList<Patient> patients;
//     private ArrayList<Appointment> appointments;

//     public PatientMenu(Login login, ArrayList<Patient> patients, ArrayList<Appointment> appointments) {
//         this.login = login;
//         this.patients = patients;
//         this.appointments = appointments;
//     }

//     public void showMenu(Scanner scanner, String username) {
//         while (true) {
//             System.out.println("\n--- Patient Menu ---");
//             System.out.println("1. Enter/Update My Details");
//             System.out.println("2. Book My Appointment");
//             System.out.println("3. View My Appointments");
//             System.out.println("4. Back to Login Page");
//             System.out.print("Enter choice: ");
//             String choice = scanner.nextLine();

//             switch (choice) {
//                 case "1" -> {
//                     System.out.print("Enter age: ");
//                     int age = Integer.parseInt(scanner.nextLine());
//                     System.out.print("Enter disease: ");
//                     String disease = scanner.nextLine();
//                     System.out.print("Enter mobile number: ");
//                     String mobile = scanner.nextLine();

//                     patients.removeIf(p -> p.username.equalsIgnoreCase(username));
//                     patients.add(new Patient(username, age, disease, mobile));
//                     System.out.println("Details saved successfully!");
//                 }
//                 case "2" -> {
//                     System.out.print("Enter doctor name: ");
//                     String dname = scanner.nextLine();
//                     System.out.print("Enter date: ");
//                     String date = scanner.nextLine();
//                     appointments.add(new Appointment(username, dname, date));
//                     System.out.println("Appointment booked successfully!");
//                 }
//                 case "3" -> {
//                     System.out.println("\nYour Appointments:");
//                     for (Appointment appt : appointments) {
//                         if (appt.patientName.equalsIgnoreCase(username)) {
//                             System.out.println(appt);
//                         }
//                     }
//                 }
//                 case "4" -> { return; }
//                 default -> System.out.println("Invalid choice! Try again.");
//             }
//         }
//     }
// }
