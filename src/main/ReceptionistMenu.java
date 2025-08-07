// package main;

// import java.util.Scanner;

// public class ReceptionistMenu {
//     public static void show(Scanner scanner) {
//         while (true) {
//             System.out.println("\n==== Receptionist Menu ====");
//             System.out.println("1. Add Patient");
//             System.out.println("2. Book Appointment");
//             System.out.println("3. Show Appointments");
//             System.out.println("0. Logout");
//             System.out.print("Enter choice: ");

//             int choice = MenuUtils.safeIntInput(scanner);
//             switch (choice) {
//                 case 1 -> PatientMenu.addPatient(scanner, SuperAdminMenu.patients);
//                 case 2 -> AppointmentMenu.scheduleAppointment(scanner, SuperAdminMenu.patients, SuperAdminMenu.doctors);
//                 case 3 -> AppointmentMenu.showAppointments();
//                 case 0 -> { return; }
//                 default -> System.out.println("Invalid choice.");
//             }
//         }
//     }
// }
