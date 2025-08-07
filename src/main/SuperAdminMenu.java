// package main;

// import java.util.Scanner;
// import data.Login;

// public class SuperAdminMenu {
//     private Login login;

//     public SuperAdminMenu(Login login) {
//         this.login = login;
//     }

//     public void showMenu(Scanner scanner) {
//         while (true) {
//             System.out.println("\n--- Super Admin Menu ---");
//             System.out.println("1. Add User");
//             System.out.println("2. Back to Main Menu");
//             System.out.print("Choose option: ");
//             String choice = scanner.nextLine();

//             switch (choice) {
//                 case "1" -> {
//                     System.out.print("Enter new username: ");
//                     String uname = scanner.nextLine();
//                     System.out.print("Enter password: ");
//                     String pass = scanner.nextLine();
//                     System.out.print("Enter role (Doctor/Receptionist): ");
//                     String role = scanner.nextLine();

//                     login.addUser(uname, pass, role);
//                     System.out.println("User added successfully!");
//                 }
//                 case "2" -> {
//                     return; // exit back to main
//                 }
//                 default -> System.out.println("Invalid choice! Try again.");
//             }
//         }
//     }
// }
