package hospital;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static HospitalManagementSystem hms = new HospitalManagementSystem();
    private static UserManagement userMgmt = new UserManagement();
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;
    
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║     WELCOME TO HOSPITAL MANAGEMENT SYSTEM              ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
        
    // Load persisted users (if any)
    userMgmt.setUsers(DataPersistence.loadUsers());

    boolean systemRunning = true;
        
        while (systemRunning) {
            if (login()) {
                System.out.println("\n✅ Login successful! Welcome, " + currentUser.getName());
                
                boolean userSession = true;
                while (userSession) {
                    switch (currentUser.getRole()) {
                        case "ADMIN":
                            userSession = adminMenu();
                            break;
                        case "DOCTOR":
                            userSession = doctorMenu();
                            break;
                        case "RECEPTIONIST":
                            userSession = receptionistMenu();
                            break;
                        case "PATIENT":
                            userSession = patientMenu();
                            break;
                        default:
                            System.out.println("❌ Invalid role!");
                            userSession = false;
                    }
                }
                
                // Save all data including users
                DataPersistence.saveAllData(hms, userMgmt.getAllUsers());
                
                System.out.print("\nReturn to login page? (y/n): ");
                String response = scanner.nextLine();
                if (!response.equalsIgnoreCase("y")) {
                    systemRunning = false;
                    System.out.println("\n╔════════════════════════════════════════════════════════╗");
                    System.out.println("║     Thank you for using Hospital Management System     ║");
                    System.out.println("╚════════════════════════════════════════════════════════╝\n");
                }
            } else {
                System.out.println("\n❌ Login failed. Try again or exit.");
                System.out.print("Try again? (y/n): ");
                String response = scanner.nextLine();
                if (!response.equalsIgnoreCase("y")) {
                    systemRunning = false;
                    System.out.println("\n╔════════════════════════════════════════════════════════╗");
                    System.out.println("║     Thank you for using Hospital Management System     ║");
                    System.out.println("╚════════════════════════════════════════════════════════╝\n");
                }
            }
        }
        
        scanner.close();
    }
    
    private static boolean login() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    LOGIN PAGE                          ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        for (int attempts = 0; attempts < 3; attempts++) {
            System.out.print("\nUsername: ");
            String username = scanner.nextLine();
            
            System.out.print("Password: ");
            String password = scanner.nextLine();
            
            currentUser = userMgmt.login(username, password);
            if (currentUser != null) {
                return true;
            } else {
                System.out.println("\n❌ Invalid credentials! " + (2 - attempts) + " attempts remaining.");
            }
        }
        return false;
    }
    
    private static boolean adminMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                   ADMIN DASHBOARD                      ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Patient Management                                 ║");
        System.out.println("║  2. Doctor Management                                  ║");
        System.out.println("║  3. Appointment Management                             ║");
        System.out.println("║  4. Billing Management                                 ║");
        System.out.println("║  5. User Management                                    ║");
        System.out.println("║  6. View Statistics                                    ║");
        System.out.println("║  7. Logout                                             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: patientManagementMenu(); break;
            case 2: doctorManagementMenu(); break;
            case 3: appointmentManagementMenu(); break;
            case 4: billingManagementMenu(); break;
            case 5: userMgmt.displayAllUsers(); break;
            case 6: displayStatistics(); break;
            case 7: 
                System.out.println("\n✅ Logged out successfully.\n");
                return false;
            default:
                System.out.println("\n❌ Invalid choice!\n");
        }
        return true;
    }
    
    private static boolean doctorMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                  DOCTOR DASHBOARD                      ║");
        System.out.println("║         Dr. " + currentUser.getName() + "                              ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. View My Appointments                               ║");
        System.out.println("║  2. View Patient Details                               ║");
        System.out.println("║  3. Write Prescription                                 ║");
        System.out.println("║  4. View Patient Medical History                       ║");
        System.out.println("║  5. Add Medical History Note                           ║");
        System.out.println("║  6. View All Patients                                  ║");
        System.out.println("║  7. Logout                                             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: hms.displayAllAppointments(); break;
            case 2: searchPatient(); break;
            case 3: writePrescription(); break;
            case 4: viewPatientMedicalHistory(); break;
            case 5: addMedicalHistoryNote(); break;
            case 6: hms.displayAllPatients(); break;
            case 7:
                System.out.println("\n✅ Logged out successfully.\n");
                return false;
            default:
                System.out.println("\n❌ Invalid choice!\n");
        }
        return true;
    }
    
    private static boolean receptionistMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              RECEPTIONIST DASHBOARD                    ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Register New Patient                               ║");
        System.out.println("║  2. Search Patient                                     ║");
        System.out.println("║  3. View All Patients                                  ║");
        System.out.println("║  4. Book Appointment                                   ║");
        System.out.println("║  5. View All Appointments                              ║");
        System.out.println("║  6. View Appointment Queues                            ║");
        System.out.println("║  7. View All Doctors                                   ║");
        System.out.println("║  8. Billing                                            ║");
        System.out.println("║  9. Logout                                             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: registerPatient(); break;
            case 2: searchPatient(); break;
            case 3: hms.displayAllPatients(); break;
            case 4: bookAppointment(); break;
            case 5: hms.displayAllAppointments(); break;
            case 6: viewQueues(); break;
            case 7: hms.displayAllDoctors(); break;
            case 8: billingManagementMenu(); break;
            case 9:
                System.out.println("\n✅ Logged out successfully.\n");
                return false;
            default:
                System.out.println("\n❌ Invalid choice!\n");
        }
        return true;
    }
    
    private static boolean patientMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                  PATIENT DASHBOARD                     ║");
        System.out.println("║         Welcome, " + currentUser.getName() + "                         ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. View My Medical Records                            ║");
        System.out.println("║  2. View My Prescriptions                              ║");
        System.out.println("║  3. View My Medical History                            ║");
        System.out.println("║  4. View My Appointments                               ║");
        System.out.println("║  5. Logout                                             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: viewMyMedicalRecords(); break;
            case 2: viewMyPrescriptions(); break;
            case 3: viewMyMedicalHistory(); break;
            case 4: hms.displayAllAppointments(); break;
            case 5:
                System.out.println("\n✅ Logged out successfully.\n");
                return false;
            default:
                System.out.println("\n❌ Invalid choice!\n");
        }
        return true;
    }
    
    private static void writePrescription() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              WRITE PRESCRIPTION                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        System.out.print("\nEnter Patient ID: ");
        String patientId = scanner.nextLine();
        
        Patient patient = hms.searchPatient(patientId);
        if (patient == null) {
            System.out.println("\n❌ Patient not found!\n");
            return;
        }
        
        Doctor doctor = hms.findDoctorByName(currentUser.getName());
        if (doctor == null) {
            System.out.println("\n❌ Doctor profile not found!\n");
            return;
        }
        
        System.out.println("\nPatient: " + patient.getName() + " | Age: " + patient.getAge() + 
                         " | Blood Group: " + patient.getBloodGroup());
        
        System.out.print("\nEnter Diagnosis: ");
        String diagnosis = scanner.nextLine();
        
        String prescriptionId = hms.createPrescription(patientId, doctor.getDoctorId(), diagnosis);
        
        if (prescriptionId.startsWith("Error")) {
            System.out.println("\n❌ " + prescriptionId + "\n");
            return;
        }
        
        Prescription prescription = hms.getPrescription(prescriptionId);
        
        System.out.println("\n--- Add Medicines ---");
        boolean addingMedicines = true;
        
        while (addingMedicines) {
            System.out.print("\nMedicine Name: ");
            String medicineName = scanner.nextLine();
            
            System.out.print("Dosage (e.g., 500mg, 10ml): ");
            String dosage = scanner.nextLine();
            
            System.out.print("Frequency (e.g., 3 times daily, Twice daily): ");
            String frequency = scanner.nextLine();
            
            int duration = getIntInput("Duration (days): ");
            
            prescription.addMedicine(medicineName, dosage, frequency, duration);
            System.out.println("✅ Medicine added!");
            
            System.out.print("\nAdd another medicine? (y/n): ");
            String response = scanner.nextLine();
            if (!response.equalsIgnoreCase("y")) {
                addingMedicines = false;
            }
        }
        
        System.out.print("\nAdditional Instructions (or press Enter to skip): ");
        String instructions = scanner.nextLine();
        if (!instructions.trim().isEmpty()) {
            prescription.setAdditionalInstructions(instructions);
        }
        
        System.out.println("\n✅ Prescription created successfully!");
        System.out.println("Prescription ID: " + prescriptionId);
        
        System.out.print("\nView prescription now? (y/n): ");
        String view = scanner.nextLine();
        if (view.equalsIgnoreCase("y")) {
            prescription.displayPrescription();
        }
    }
    
    private static void viewPatientMedicalHistory() {
        System.out.print("\nEnter Patient ID: ");
        String patientId = scanner.nextLine();
        
        Patient patient = hms.searchPatient(patientId);
        if (patient == null) {
            System.out.println("\n❌ Patient not found!\n");
            return;
        }
        
        patient.displayDetails();
        
        List<Prescription> prescriptions = hms.getPatientPrescriptions(patientId);
        if (!prescriptions.isEmpty()) {
            System.out.println("\n========== Prescription History ==========");
            for (Prescription rx : prescriptions) {
                rx.displayPrescription();
            }
        } else {
            System.out.println("\nNo prescriptions found for this patient.");
        }
    }
    
    private static void addMedicalHistoryNote() {
        System.out.print("\nEnter Patient ID: ");
        String patientId = scanner.nextLine();
        
        System.out.print("Enter Medical Note: ");
        String note = scanner.nextLine();
        
        hms.addMedicalHistory(patientId, note);
    }
    
    private static void viewMyMedicalRecords() {
        Patient patient = hms.findPatientByName(currentUser.getName());
        if (patient == null) {
            System.out.println("\n❌ Patient profile not found!\n");
            return;
        }
        
        patient.displayDetails();
    }
    
    private static void viewMyPrescriptions() {
        Patient patient = hms.findPatientByName(currentUser.getName());
        if (patient == null) {
            System.out.println("\n❌ Patient profile not found!\n");
            return;
        }
        
        List<Prescription> prescriptions = hms.getPatientPrescriptions(patient.getPatientId());
        
        if (prescriptions.isEmpty()) {
            System.out.println("\n📋 No prescriptions found.\n");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              MY PRESCRIPTION HISTORY                   ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        for (int i = 0; i < prescriptions.size(); i++) {
            System.out.println("\n" + (i + 1) + ". ");
            prescriptions.get(i).displayPrescription();
        }
    }
    
    private static void viewMyMedicalHistory() {
        Patient patient = hms.findPatientByName(currentUser.getName());
        if (patient == null) {
            System.out.println("\n❌ Patient profile not found!\n");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              MY MEDICAL HISTORY                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        List<String> history = patient.getMedicalHistory();
        
        if (history.isEmpty()) {
            System.out.println("\nNo medical history recorded.\n");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.println((i + 1) + ". " + history.get(i));
            }
            System.out.println();
        }
    }
    
    private static void viewQueues() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              APPOINTMENT QUEUES                        ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. View Emergency Queue                               ║");
        System.out.println("║  2. View Regular Queue                                 ║");
        System.out.println("║  3. Back                                               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: hms.displayEmergencyQueue(); break;
            case 2: hms.displayRegularQueue(); break;
            case 3: return;
            default: System.out.println("\n❌ Invalid choice!\n");
        }
    }
    
    private static void patientManagementMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              PATIENT MANAGEMENT                        ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Register New Patient                               ║");
        System.out.println("║  2. Search Patient                                     ║");
        System.out.println("║  3. View All Patients                                  ║");
        System.out.println("║  4. Add Medical History                                ║");
        System.out.println("║  5. Back to Main Menu                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: registerPatient(); break;
            case 2: searchPatient(); break;
            case 3: hms.displayAllPatients(); break;
            case 4: addMedicalHistoryNote(); break;
            case 5: return;
            default: System.out.println("\n❌ Invalid choice!\n");
        }
    }
    
    private static void registerPatient() {
        System.out.println("\n========== Register New Patient ==========");
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();
        
        int age = getIntInput("Enter Age: ");
        
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        
        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine();
        
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();
        
        System.out.print("Enter Blood Group: ");
        String bloodGroup = scanner.nextLine();
        
        System.out.print("Enter Emergency Contact: ");
        String emergencyContact = scanner.nextLine();
        
        String patientId = hms.addPatient(name, age, gender, contact, address, bloodGroup, emergencyContact);
        
        System.out.print("\nCreate login account for patient? (y/n): ");
        String createAccount = scanner.nextLine();
        
        if (createAccount.equalsIgnoreCase("y")) {
            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            
            userMgmt.createPatientUser(username, password, patientId, name);
            System.out.println("✅ Patient account created!");
        }
        
        System.out.println("\n✅ Patient registered successfully!");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Please remember this ID for future reference.\n");
    }
    
    private static void searchPatient() {
        System.out.print("\nEnter Patient ID: ");
        String patientId = scanner.nextLine();
        
        Patient patient = hms.searchPatient(patientId);
        if (patient != null) {
            patient.displayDetails();
        } else {
            System.out.println("\n❌ Patient not found!\n");
        }
    }
    
    private static void doctorManagementMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              DOCTOR MANAGEMENT                         ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Add New Doctor                                     ║");
        System.out.println("║  2. View All Doctors                                   ║");
        System.out.println("║  3. Search Doctor by ID                                ║");
        System.out.println("║  4. Search Doctors by Specialty                        ║");
        System.out.println("║  5. Back to Main Menu                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: addDoctor(); break;
            case 2: hms.displayAllDoctors(); break;
            case 3: searchDoctor(); break;
            case 4: searchDoctorsBySpecialty(); break;
            case 5: return;
            default: System.out.println("\n❌ Invalid choice!\n");
        }
    }
    
    private static void addDoctor() {
        System.out.println("\n========== Add New Doctor ==========");
        System.out.print("Enter Doctor Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Specialty: ");
        String specialty = scanner.nextLine();
        
        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine();
        
        System.out.print("Enter Working Hours (e.g., 9:00 AM - 5:00 PM): ");
        String hours = scanner.nextLine();
        
        String doctorId = hms.addDoctor(name, specialty, contact, hours);
        
        System.out.print("\nCreate login account for doctor? (y/n): ");
        String createAccount = scanner.nextLine();
        
        if (createAccount.equalsIgnoreCase("y")) {
            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            
            userMgmt.createDoctorUser(username, password, doctorId, name);
            System.out.println("✅ Doctor account created!");
        }
        
        System.out.println("\n✅ Doctor added successfully!");
        System.out.println("Doctor ID: " + doctorId + "\n");
    }
    
    private static void searchDoctor() {
        System.out.print("\nEnter Doctor ID: ");
        String doctorId = scanner.nextLine();
        
        Doctor doctor = hms.searchDoctor(doctorId);
        if (doctor != null) {
            doctor.displayDetails();
        } else {
            System.out.println("\n❌ Doctor not found!\n");
        }
    }
    
    private static void searchDoctorsBySpecialty() {
        System.out.print("\nEnter Specialty: ");
        String specialty = scanner.nextLine();
        
        List<Doctor> doctors = hms.searchDoctorsBySpecialty(specialty);
        if (doctors.isEmpty()) {
            System.out.println("\n❌ No doctors found for this specialty!\n");
        } else {
            System.out.println("\n========== Doctors in " + specialty + " ==========");
            for (Doctor doctor : doctors) {
                doctor.displayDetails();
            }
        }
    }
    
    private static void appointmentManagementMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║            APPOINTMENT MANAGEMENT                      ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Book New Appointment                               ║");
        System.out.println("║  2. View All Appointments                              ║");
        System.out.println("║  3. View Emergency Queue                               ║");
        System.out.println("║  4. View Regular Queue                                 ║");
        System.out.println("║  5. Back to Main Menu                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: bookAppointment(); break;
            case 2: hms.displayAllAppointments(); break;
            case 3: hms.displayEmergencyQueue(); break;
            case 4: hms.displayRegularQueue(); break;
            case 5: return;
            default: System.out.println("\n❌ Invalid choice!\n");
        }
    }
    
    private static void bookAppointment() {
        System.out.println("\n========== Book New Appointment ==========");
        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();
        
        System.out.print("Enter Doctor ID: ");
        String doctorId = scanner.nextLine();
        
        System.out.print("Enter Date and Time (yyyy-MM-dd HH:mm): ");
        String dateTimeStr = scanner.nextLine();
        
        LocalDateTime dateTime;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            dateTime = LocalDateTime.parse(dateTimeStr, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("\n❌ Invalid date format! Using current time.\n");
            dateTime = LocalDateTime.now().plusHours(1);
        }
        
        System.out.println("\nPriority Level:");
        System.out.println("1. Emergency (Highest Priority)");
        System.out.println("2. Urgent");
        System.out.println("3. Regular");
        int priority = getIntInput("Enter priority: ");
        
        System.out.print("Enter Reason for Visit: ");
        String reason = scanner.nextLine();
        
        String appointmentId = hms.bookAppointment(patientId, doctorId, dateTime, priority, reason);
        if (appointmentId.startsWith("Error")) {
            System.out.println("\n❌ " + appointmentId + "\n");
        } else {
            System.out.println("\n✅ Appointment booked successfully!");
            System.out.println("Appointment ID: " + appointmentId + "\n");
        }
    }
    
    private static void billingManagementMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              BILLING MANAGEMENT                        ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Create New Bill                                    ║");
        System.out.println("║  2. Add Services to Bill                               ║");
        System.out.println("║  3. Generate Invoice                                   ║");
        System.out.println("║  4. Update Payment Status                              ║");
        System.out.println("║  5. Back to Main Menu                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: createBill(); break;
            case 2: addServicesToBill(); break;
            case 3: generateInvoice(); break;
            case 4: updatePaymentStatus(); break;
            case 5: return;
            default: System.out.println("\n❌ Invalid choice!\n");
        }
    }
    
    private static void createBill() {
        System.out.print("\nEnter Patient ID: ");
        String patientId = scanner.nextLine();
        
        String billId = hms.createBill(patientId);
        if (billId.startsWith("Error")) {
            System.out.println("\n❌ " + billId + "\n");
        } else {
            System.out.println("\n✅ Bill created successfully!");
            System.out.println("Bill ID: " + billId + "\n");
        }
    }
    
    private static void addServicesToBill() {
        System.out.print("\nEnter Bill ID: ");
        String billId = scanner.nextLine();
        
        Billing bill = hms.getBill(billId);
        if (bill == null) {
            System.out.println("\n❌ Bill not found!\n");
            return;
        }
        
        boolean addingServices = true;
        while (addingServices) {
            System.out.print("Enter Service Name: ");
            String serviceName = scanner.nextLine();
            
            double cost = getDoubleInput("Enter Service Cost: $");
            
            bill.addService(serviceName, cost);
            System.out.println("✅ Service added!");
            
            System.out.print("Add another service? (y/n): ");
            String response = scanner.nextLine();
            if (!response.equalsIgnoreCase("y")) {
                addingServices = false;
            }
        }
    }
    
    private static void generateInvoice() {
        System.out.print("\nEnter Bill ID: ");
        String billId = scanner.nextLine();
        
        Billing bill = hms.getBill(billId);
        if (bill == null) {
            System.out.println("\n❌ Bill not found!\n");
        } else {
            bill.generateInvoice();
        }
    }
    
    private static void updatePaymentStatus() {
        System.out.print("\nEnter Bill ID: ");
        String billId = scanner.nextLine();
        
        Billing bill = hms.getBill(billId);
        if (bill == null) {
            System.out.println("\n❌ Bill not found!\n");
            return;
        }
        
        System.out.println("Payment Status:");
        System.out.println("1. Paid");
        System.out.println("2. Pending");
        System.out.println("3. Partially Paid");
        int choice = getIntInput("Enter choice: ");
        
        String status = "";
        switch (choice) {
            case 1: status = "Paid"; break;
            case 2: status = "Pending"; break;
            case 3: status = "Partially Paid"; break;
            default: status = "Pending";
        }
        
        bill.setPaymentStatus(status);
        System.out.println("\n✅ Payment status updated to: " + status + "\n");
    }
    
    private static void displayStatistics() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              SYSTEM STATISTICS                         ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  Total Patients Registered: " + 
                          String.format("%-28d", hms.getTotalPatients()) + "║");
        System.out.println("║  Total Doctors Available: " + 
                          String.format("%-30d", hms.getTotalDoctors()) + "║");
        System.out.println("║  Total Appointments Scheduled: " + 
                          String.format("%-25d", hms.getTotalAppointments()) + "║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a valid number.");
            }
        }
    }
}
