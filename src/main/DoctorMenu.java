// package main;

// import java.util.Scanner;

// public class DoctorMenu {
//     public static void show(Scanner scanner) {
//         while (true) {
//             System.out.println("\n==== Doctor Menu ====");
//             System.out.println("1. Show Patients");
//             System.out.println("2. Show Appointments");
//             System.out.println("0. Logout");
//             System.out.print("Enter choice: ");

//             int choice = MenuUtils.safeIntInput(scanner);
//             switch (choice) {
//                 case 1 -> PatientMenu.showPatients(SuperAdminMenu.patients);
//                 case 2 -> AppointmentMenu.showAppointments();
//                 case 0 -> { return; }
//                 default -> System.out.println("Invalid choice.");
//             }
//         }
//     }
// }
