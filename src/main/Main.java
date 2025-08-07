// // // package main;

// // // import java.util.HashMap;
// // // import java.util.Scanner;

// // // // ================= LOGIN CLASS =================
// // // class Login {
// // //     private HashMap<String, String> credentials = new HashMap<>();
// // //     private HashMap<String, String> roles = new HashMap<>();

// // //     public Login() {
// // //         // Default SuperAdmin account
// // //         credentials.put("admin", "admin123");
// // //         roles.put("admin", "SuperAdmin");
// // //     }

// // //     public boolean authenticate(String username, String password) {
// // //         return credentials.containsKey(username) && credentials.get(username).equals(password);
// // //     }

// // //     public String getRole(String username) {
// // //         return roles.getOrDefault(username, "Unknown");
// // //     }

// // //     public void addUser(String username, String password, String role) {
// // //         credentials.put(username, password);
// // //         roles.put(username, role);
// // //     }
// // // }

// // // // ================= SUPER ADMIN MENU =================
// // // class SuperAdminMenu {
// // //     private Login login;

// // //     public SuperAdminMenu(Login login) {
// // //         this.login = login;
// // //     }

// // //     public void showMenu(Scanner scanner) {
// // //         while (true) {
// // //             System.out.println("\n--- Super Admin Menu ---");
// // //             System.out.println("1. Add User (Doctor/Receptionist)");
// // //             System.out.println("2. Back to Main Menu");
// // //             System.out.print("Choose option: ");
// // //             String choice = scanner.nextLine();

// // //             switch (choice) {
// // //                 case "1" -> {
// // //                     System.out.print("Enter new username: ");
// // //                     String uname = scanner.nextLine();
// // //                     System.out.print("Enter password: ");
// // //                     String pass = scanner.nextLine();
// // //                     System.out.print("Enter role (Doctor/Receptionist): ");
// // //                     String role = scanner.nextLine();

// // //                     login.addUser(uname, pass, role);
// // //                     System.out.println("User added successfully!");
// // //                 }
// // //                 case "2" -> {
// // //                     return;
// // //                 }
// // //                 default -> System.out.println("Invalid choice! Try again.");
// // //             }
// // //         }
// // //     }
// // // }

// // // // ================= DOCTOR MENU =================
// // // class DoctorMenu {
// // //     public void showMenu(Scanner scanner) {
// // //         while (true) {
// // //             System.out.println("\n--- Doctor Menu ---");
// // //             System.out.println("1. View Appointments");
// // //             System.out.println("2. Back to Main Menu");
// // //             System.out.print("Choose option: ");
// // //             String choice = scanner.nextLine();

// // //             switch (choice) {
// // //                 case "1" -> System.out.println("Showing appointments (dummy for now).");
// // //                 case "2" -> {
// // //                     return;
// // //                 }
// // //                 default -> System.out.println("Invalid choice! Try again.");
// // //             }
// // //         }
// // //     }
// // // }

// // // // ================= RECEPTIONIST MENU =================
// // // class ReceptionistMenu {
// // //     public void showMenu(Scanner scanner) {
// // //         while (true) {
// // //             System.out.println("\n--- Receptionist Menu ---");
// // //             System.out.println("1. Book Appointment");
// // //             System.out.println("2. Back to Main Menu");
// // //             System.out.print("Choose option: ");
// // //             String choice = scanner.nextLine();

// // //             switch (choice) {
// // //                 case "1" -> System.out.println("Booking appointment (dummy for now).");
// // //                 case "2" -> {
// // //                     return;
// // //                 }
// // //                 default -> System.out.println("Invalid choice! Try again.");
// // //             }
// // //         }
// // //     }
// // // }

// // // // ================= PATIENT MENU =================
// // // class PatientMenu {
// // //     private Login login;

// // //     public PatientMenu(Login login) {
// // //         this.login = login;
// // //     }

// // //     public void showMenu(Scanner scanner) {
// // //         while (true) {
// // //             System.out.println("\n--- Patient Menu ---");
// // //             System.out.println("1. Register as New Patient");
// // //             System.out.println("2. Back to Main Menu");
// // //             System.out.print("Choose option: ");
// // //             String choice = scanner.nextLine();

// // //             switch (choice) {
// // //                 case "1" -> {
// // //                     System.out.print("Enter your username: ");
// // //                     String uname = scanner.nextLine();
// // //                     System.out.print("Enter password: ");
// // //                     String pass = scanner.nextLine();

// // //                     login.addUser(uname, pass, "Patient");
// // //                     System.out.println("Registration successful! You can now log in.");
// // //                 }
// // //                 case "2" -> {
// // //                     return;
// // //                 }
// // //                 default -> System.out.println("Invalid choice! Try again.");
// // //             }
// // //         }
// // //     }
// // // }

// // // // ================= MAIN CLASS =================
// // // public class Main {
// // //     public static void main(String[] args) {
// // //         Scanner scanner = new Scanner(System.in);
// // //         Login login = new Login();

// // //         while (true) {
// // //             System.out.println("\n--- Hospital Management System ---");
// // //             System.out.print("Enter username: ");
// // //             String username = scanner.nextLine();
// // //             System.out.print("Enter password: ");
// // //             String password = scanner.nextLine();

// // //             if (login.authenticate(username, password)) {
// // //                 String role = login.getRole(username);
// // //                 System.out.println("Login successful! Welcome " + role);

// // //                 switch (role) {
// // //                     case "SuperAdmin" -> new SuperAdminMenu(login).showMenu(scanner);
// // //                     case "Doctor" -> new DoctorMenu().showMenu(scanner);
// // //                     case "Receptionist" -> new ReceptionistMenu().showMenu(scanner);
// // //                     case "Patient" -> new PatientMenu(login).showMenu(scanner);
// // //                     default -> System.out.println("Unknown role!");
// // //                 }
// // //             } else {
// // //                 System.out.println("Invalid login! Try again.");
// // //             }
// // //         }
// // //     }
// // // }
// // package main;

// // import java.util.HashMap;
// // import java.util.Scanner;

// // // ================= LOGIN CLASS =================
// // class Login {
// //     private HashMap<String, String> credentials = new HashMap<>();
// //     private HashMap<String, String> roles = new HashMap<>();

// //     public Login() {
// //         // Default SuperAdmin account
// //         credentials.put("admin", "admin123");
// //         roles.put("admin", "SuperAdmin");
// //     }

// //     public boolean authenticate(String username, String password) {
// //         return credentials.containsKey(username) && credentials.get(username).equals(password);
// //     }

// //     public String getRole(String username) {
// //         return roles.getOrDefault(username, "Unknown");
// //     }

// //     public void addUser(String username, String password, String role) {
// //         credentials.put(username, password);
// //         roles.put(username, role);
// //     }
// // }

// // // ================= MENUS =================
// // class SuperAdminMenu {
// //     private Login login;

// //     public SuperAdminMenu(Login login) {
// //         this.login = login;
// //     }

// //     public void showMenu(Scanner scanner) {
// //         while (true) {
// //             System.out.println("\n--- Super Admin Menu ---");
// //             System.out.println("1. Add Doctor/Receptionist");
// //             System.out.println("2. Back to Login Page");
// //             System.out.print("Enter choice: ");
// //             String choice = scanner.nextLine();

// //             switch (choice) {
// //                 case "1" -> {
// //                     System.out.print("Enter username: ");
// //                     String uname = scanner.nextLine();
// //                     System.out.print("Enter password: ");
// //                     String pass = scanner.nextLine();
// //                     System.out.print("Enter role (Doctor/Receptionist): ");
// //                     String role = scanner.nextLine();

// //                     login.addUser(uname, pass, role);
// //                     System.out.println(role + " account created successfully!");
// //                 }
// //                 case "2" -> { return; }
// //                 default -> System.out.println("Invalid choice! Try again.");
// //             }
// //         }
// //     }
// // }

// // class DoctorMenu {
// //     public void showMenu(Scanner scanner) {
// //         while (true) {
// //             System.out.println("\n--- Doctor Menu ---");
// //             System.out.println("1. View Appointments (coming soon)");
// //             System.out.println("2. Back to Login Page");
// //             System.out.print("Enter choice: ");
// //             String choice = scanner.nextLine();

// //             if (choice.equals("2")) return;
// //         }
// //     }
// // }

// // class ReceptionistMenu {
// //     public void showMenu(Scanner scanner) {
// //         while (true) {
// //             System.out.println("\n--- Receptionist Menu ---");
// //             System.out.println("1. Book Appointment (coming soon)");
// //             System.out.println("2. Back to Login Page");
// //             System.out.print("Enter choice: ");
// //             String choice = scanner.nextLine();

// //             if (choice.equals("2")) return;
// //         }
// //     }
// // }

// // class PatientMenu {
// //     private Login login;

// //     public PatientMenu(Login login) {
// //         this.login = login;
// //     }

// //     public void showMenu(Scanner scanner) {
// //         while (true) {
// //             System.out.println("\n--- Patient Menu ---");
// //             System.out.println("1. Register as New Patient");
// //             System.out.println("2. Back to Login Page");
// //             System.out.print("Enter choice: ");
// //             String choice = scanner.nextLine();

// //             switch (choice) {
// //                 case "1" -> {
// //                     System.out.print("Choose a username: ");
// //                     String uname = scanner.nextLine();
// //                     System.out.print("Choose a password: ");
// //                     String pass = scanner.nextLine();
// //                     login.addUser(uname, pass, "Patient");
// //                     System.out.println("Patient registered successfully!");
// //                 }
// //                 case "2" -> { return; }
// //                 default -> System.out.println("Invalid choice! Try again.");
// //             }
// //         }
// //     }
// // }

// // // ================= MAIN APP =================
// // public class Main {
// //     public static void main(String[] args) {
// //         Scanner scanner = new Scanner(System.in);
// //         Login login = new Login();

// //         while (true) {
// //             System.out.println("\n====== Hospital Management System ======");
// //             System.out.println("Login Page:");
// //             System.out.println("1. SuperAdmin Login");
// //             System.out.println("2. Doctor Login");
// //             System.out.println("3. Receptionist Login");
// //             System.out.println("4. Patient Login");
// //             System.out.println("5. Exit");
// //             System.out.print("Enter choice: ");
// //             String choice = scanner.nextLine();

// //             if (choice.equals("5")) {
// //                 System.out.println("Exiting system. Goodbye!");
// //                 break;
// //             }

// //             if (choice.equals("4")) {
// //                 // Patient special case: option for new user
// //                 System.out.println("\n--- Patient Access ---");
// //                 System.out.println("1. Login");
// //                 System.out.println("2. New Registration");
// //                 System.out.print("Enter choice: ");
// //                 String patientChoice = scanner.nextLine();

// //                 if (patientChoice.equals("2")) {
// //                     new PatientMenu(login).showMenu(scanner);
// //                     continue;
// //                 }
// //             }

// //             // For login
// //             System.out.print("Enter username: ");
// //             String uname = scanner.nextLine();
// //             System.out.print("Enter password: ");
// //             String pass = scanner.nextLine();

// //             if (login.authenticate(uname, pass)) {
// //                 String role = login.getRole(uname);
// //                 System.out.println("✅ Login successful! Welcome " + role);

// //                 switch (role) {
// //                     case "SuperAdmin" -> new SuperAdminMenu(login).showMenu(scanner);
// //                     case "Doctor" -> new DoctorMenu().showMenu(scanner);
// //                     case "Receptionist" -> new ReceptionistMenu().showMenu(scanner);
// //                     case "Patient" -> new PatientMenu(login).showMenu(scanner);
// //                     default -> System.out.println("Unknown role!");
// //                 }
// //             } else {
// //                 System.out.println("❌ Invalid credentials! Try again.");
// //             }
// //         }
// //     }
// // }

// package main;

// import java.util.*;

// // ================= LOGIN CLASS =================
// class Login {
//     private HashMap<String, String> credentials = new HashMap<>();
//     private HashMap<String, String> roles = new HashMap<>();

//     public Login() {
//         credentials.put("admin", "admin123");
//         roles.put("admin", "SuperAdmin");
//     }

//     public boolean authenticate(String username, String password) {
//         return credentials.containsKey(username) && credentials.get(username).equals(password);
//     }

//     public String getRole(String username) {
//         return roles.getOrDefault(username, "Unknown");
//     }

//     public void addUser(String username, String password, String role) {
//         credentials.put(username, password);
//         roles.put(username, role);
//     }
// }

// // ================= PATIENT CLASS =================
// class Patient {
//     String username;
//     int age;
//     String disease;

//     public Patient(String username, int age, String disease) {
//         this.username = username;
//         this.age = age;
//         this.disease = disease;
//     }

//     @Override
//     public String toString() {
//         return username + " (Age: " + age + ", Disease: " + disease + ")";
//     }
// }

// // ================= APPOINTMENT CLASS =================
// class Appointment {
//     String patientName;
//     String doctorName;
//     String date;

//     public Appointment(String patientName, String doctorName, String date) {
//         this.patientName = patientName;
//         this.doctorName = doctorName;
//         this.date = date;
//     }

//     @Override
//     public String toString() {
//         return "Patient: " + patientName + " | Doctor: " + doctorName + " | Date: " + date;
//     }
// }

// // ================= SUPER ADMIN MENU =================
// class SuperAdminMenu {
//     private Login login;

//     public SuperAdminMenu(Login login) {
//         this.login = login;
//     }

//     public void showMenu(Scanner scanner) {
//         while (true) {
//             System.out.println("\n--- Super Admin Menu ---");
//             System.out.println("1. Add Doctor/Receptionist");
//             System.out.println("2. Back to Login Page");
//             System.out.print("Enter choice: ");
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
//                     System.out.println(role + " account created successfully!");
//                 }
//                 case "2" -> { return; }
//                 default -> System.out.println("Invalid choice! Try again.");
//             }
//         }
//     }
// }

// // ================= DOCTOR MENU =================
// class DoctorMenu {
//     private ArrayList<Appointment> appointments;

//     public DoctorMenu(ArrayList<Appointment> appointments) {
//         this.appointments = appointments;
//     }

//     public void showMenu(Scanner scanner, String doctorName) {
//         while (true) {
//             System.out.println("\n--- Doctor Menu ---");
//             System.out.println("1. View My Appointments");
//             System.out.println("2. Back to Login Page");
//             System.out.print("Enter choice: ");
//             String choice = scanner.nextLine();

//             switch (choice) {
//                 case "1" -> {
//                     System.out.println("\nAppointments for Dr. " + doctorName + ":");
//                     for (Appointment appt : appointments) {
//                         if (appt.doctorName.equalsIgnoreCase(doctorName)) {
//                             System.out.println(appt);
//                         }
//                     }
//                 }
//                 case "2" -> { return; }
//                 default -> System.out.println("Invalid choice! Try again.");
//             }
//         }
//     }
// }

// // ================= RECEPTIONIST MENU =================
// class ReceptionistMenu {
//     private ArrayList<Appointment> appointments;

//     public ReceptionistMenu(ArrayList<Appointment> appointments) {
//         this.appointments = appointments;
//     }

//     public void showMenu(Scanner scanner) {
//         while (true) {
//             System.out.println("\n--- Receptionist Menu ---");
//             System.out.println("1. Book Appointment for Patient");
//             System.out.println("2. Show All Appointments");
//             System.out.println("3. Back to Login Page");
//             System.out.print("Enter choice: ");
//             String choice = scanner.nextLine();

//             switch (choice) {
//                 case "1" -> {
//                     System.out.print("Enter patient name: ");
//                     String pname = scanner.nextLine();
//                     System.out.print("Enter doctor name: ");
//                     String dname = scanner.nextLine();
//                     System.out.print("Enter date: ");
//                     String date = scanner.nextLine();
//                     appointments.add(new Appointment(pname, dname, date));
//                     System.out.println("Appointment booked successfully!");
//                 }
//                 case "2" -> {
//                     System.out.println("\nAll Appointments:");
//                     for (Appointment appt : appointments) {
//                         System.out.println(appt);
//                     }
//                 }
//                 case "3" -> { return; }
//                 default -> System.out.println("Invalid choice! Try again.");
//             }
//         }
//     }
// }

// // ================= PATIENT MENU =================
// class PatientMenu {
//     private Login login;
// //     private ArrayList<Patient> patients;
// //     private ArrayList<Appointment> appointments;

// //     public PatientMenu(Login login, ArrayList<Patient> patients, ArrayList<Appointment> appointments) {
// //         this.login = login;
// //         this.patients = patients;
// //         this.appointments = appointments;
// //     }

// //     public void showMenu(Scanner scanner, String username) {
// //         while (true) {
// //             System.out.println("\n--- Patient Menu ---");
// //             System.out.println("1. Enter/Update My Details");
// //             System.out.println("2. Book My Appointment");
// //             System.out.println("3. View My Appointments");
// //             System.out.println("4. Back to Login Page");
// //             System.out.print("Enter choice: ");
// //             String choice = scanner.nextLine();

// //             switch (choice) {
// //                 case "1" -> {
// //                     System.out.print("Enter age: ");
// //                     int age = Integer.parseInt(scanner.nextLine());
// //                     System.out.print("Enter disease: ");
// //                     String disease = scanner.nextLine();
// //                     patients.add(new Patient(username, age, disease));
// //                     System.out.println("Details saved successfully!");
// //                 }
// //                 case "2" -> {
// //                     System.out.print("Enter doctor name: ");
// //                     String dname = scanner.nextLine();
// //                     System.out.print("Enter date: ");
// //                     String date = scanner.nextLine();
// //                     appointments.add(new Appointment(username, dname, date));
// //                     System.out.println("Appointment booked successfully!");
// //                 }
// //                 case "3" -> {
// //                     System.out.println("\nYour Appointments:");
// //                     for (Appointment appt : appointments) {
// //                         if (appt.patientName.equalsIgnoreCase(username)) {
// //                             System.out.println(appt);
// //                         }
// //                     }
// //                 }
// //                 case "4" -> { return; }
// //                 default -> System.out.println("Invalid choice! Try again.");
// //             }
// //         }
// //     }
// // }

// // // ================= MAIN CLASS =================
// // public class Main {
// //     public static void main(String[] args) {
// //         Scanner scanner = new Scanner(System.in);
// //         Login login = new Login();
// //         ArrayList<Patient> patients = new ArrayList<>();
// //         ArrayList<Appointment> appointments = new ArrayList<>();

// //         while (true) {
// //             System.out.println("\n====== Hospital Management System ======");
// //             System.out.println("1. SuperAdmin Login");
// //             System.out.println("2. Doctor Login");
// //             System.out.println("3. Receptionist Login");
// //             System.out.println("4. Patient Login / Register");
// //             System.out.println("5. Exit");
// //             System.out.print("Enter choice: ");
// //             String choice = scanner.nextLine();

// //             if (choice.equals("5")) {
// //                 System.out.println("Goodbye!");
// //                 break;
// //             }

// //             // Patient special case: Registration
// //             if (choice.equals("4")) {
// //                 System.out.println("\n--- Patient Access ---");
// //                 System.out.println("1. Login");
// //                 System.out.println("2. Register New");
// //                 String patientChoice = scanner.nextLine();

// //                 if (patientChoice.equals("2")) {
// //                     System.out.print("Choose username: ");
// //                     String uname = scanner.nextLine();
// //                     System.out.print("Choose password: ");
// //                     String pass = scanner.nextLine();
// //                     login.addUser(uname, pass, "Patient");
// //                     System.out.println("Patient registered successfully!");
// //                     continue;
// //                 }
// //             }

// //             System.out.print("Enter username: ");
// //             String uname = scanner.nextLine();
// //             System.out.print("Enter password: ");
// //             String pass = scanner.nextLine();

// //             if (login.authenticate(uname, pass)) {
// //                 String role = login.getRole(uname);
// //                 switch (role) {
// //                     case "SuperAdmin" -> new SuperAdminMenu(login).showMenu(scanner);
// //                     case "Doctor" -> new DoctorMenu(appointments).showMenu(scanner, uname);
// //                     case "Receptionist" -> new ReceptionistMenu(appointments).showMenu(scanner);
// //                     case "Patient" -> new PatientMenu(login, patients, appointments).showMenu(scanner, uname);
// //                     default -> System.out.println("Unknown role!");
// //                 }
// //             } else {
// //                 System.out.println("Invalid login! Try again.");
// //             }
// //         }
// //     }
// // }
// package main;

// import java.util.ArrayList;
// import java.util.Scanner;

// import main.Patient;
// import main.Appointment;
// import main.Login;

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

//                     // Remove old patient entry if exists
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
package main;

import java.util.*;

// ======================== MAIN CLASS ========================
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login login = new Login();
        ArrayList<Patient> patients = new ArrayList<>();
        ArrayList<Appointment> appointments = new ArrayList<>();

        while (true) {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. SuperAdmin Login");
            System.out.println("2. Doctor Login");
            System.out.println("3. Receptionist Login");
            System.out.println("4. Patient Login / Register");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine();

            if (choice.equals("5")) break;

            System.out.print("Enter username: ");
            String uname = scanner.nextLine();
            System.out.print("Enter password: ");
            String pass = scanner.nextLine();

            String role = login.authenticate(uname, pass);

            if (role == null) {
                System.out.println("❌ Invalid credentials! Try again.");
                continue;
            }

            switch (role) {
                case "SuperAdmin" -> System.out.println("SuperAdmin Menu Coming Soon...");
                case "Doctor" -> System.out.println("Doctor Menu Coming Soon...");
                case "Receptionist" -> System.out.println("Receptionist Menu Coming Soon...");
                case "Patient" -> new PatientMenu(login, patients, appointments).showMenu(scanner, uname);
            }
        }
    }
}

// ======================== LOGIN CLASS ========================
class Login {
    private HashMap<String, String> credentials = new HashMap<>();
    private HashMap<String, String> roles = new HashMap<>();

    public Login() {
        credentials.put("admin", "admin123");
        roles.put("admin", "SuperAdmin");
    }

    public String authenticate(String username, String password) {
        if (credentials.containsKey(username) && credentials.get(username).equals(password)) {
            return roles.get(username);
        }
        return null;
    }

    public void addUser(String username, String password, String role) {
        credentials.put(username, password);
        roles.put(username, role);
    }
}

// ======================== PATIENT CLASS ========================
class Patient {
    String username;
    int age;
    String disease;
    String mobile;

    public Patient(String username, int age, String disease, String mobile) {
        this.username = username;
        this.age = age;
        this.disease = disease;
        this.mobile = mobile;
    }

    @Override
    public String toString() {
        return username + " (Age: " + age + ", Disease: " + disease + ", Mobile: " + mobile + ")";
    }
}

// ======================== APPOINTMENT CLASS ========================
class Appointment {
    String patientName;
    String doctorName;
    String date;

    public Appointment(String patientName, String doctorName, String date) {
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
    }

    @Override
    public String toString() {
        return patientName + " with Dr. " + doctorName + " on " + date;
    }
}

// ======================== PATIENT MENU CLASS ========================
class PatientMenu {
    private Login login;
    private ArrayList<Patient> patients;
    private ArrayList<Appointment> appointments;

    public PatientMenu(Login login, ArrayList<Patient> patients, ArrayList<Appointment> appointments) {
        this.login = login;
        this.patients = patients;
        this.appointments = appointments;
    }

    public void showMenu(Scanner scanner, String username) {
        while (true) {
            System.out.println("\n--- Patient Menu ---");
            System.out.println("1. Enter/Update My Details");
            System.out.println("2. Book My Appointment");
            System.out.println("3. View My Appointments");
            System.out.println("4. Back to Login Page");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter age: ");
                    int age = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter disease: ");
                    String disease = scanner.nextLine();
                    System.out.print("Enter mobile number: ");
                    String mobile = scanner.nextLine();

                    patients.removeIf(p -> p.username.equalsIgnoreCase(username));
                    patients.add(new Patient(username, age, disease, mobile));
                    System.out.println("✅ Details saved successfully!");
                }
                case "2" -> {
                    System.out.print("Enter doctor name: ");
                    String dname = scanner.nextLine();
                    System.out.print("Enter date: ");
                    String date = scanner.nextLine();
                    appointments.add(new Appointment(username, dname, date));
                    System.out.println("✅ Appointment booked successfully!");
                }
                case "3" -> {
                    System.out.println("\nYour Appointments:");
                    for (Appointment appt : appointments) {
                        if (appt.patientName.equalsIgnoreCase(username)) {
                            System.out.println(appt);
                        }
                    }
                }
                case "4" -> { return; }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
