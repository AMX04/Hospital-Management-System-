package hospital;

import java.io.*;
import java.util.*;

public class DataPersistence {
    private static final String DATA_DIR = "data/";
    
    public static void initializeDataDirectory() {
        new File(DATA_DIR).mkdirs();
    }
    
    public static void savePatients(HashMap<String, Patient> patients) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "patients.txt"));
            for (Patient patient : patients.values()) {
                writer.write(patient.getPatientId() + "|" + 
                            patient.getName() + "|" +
                            patient.getAge() + "|" +
                            patient.getGender() + "|" +
                            patient.getContactNumber() + "|" +
                            patient.getAddress() + "|" +
                            patient.getBloodGroup() + "|" +
                            patient.getEmergencyContact() + "|" +
                            String.join(";;;", patient.getMedicalHistory()) + "|" +
                            String.join(";;;", patient.getPrescriptionIds()));
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving patients: " + e.getMessage());
        }
    }
    
    public static void saveDoctors(HashMap<String, Doctor> doctors) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "doctors.txt"));
            for (Doctor doctor : doctors.values()) {
                writer.write(doctor.getDoctorId() + "|" +
                            doctor.getName() + "|" +
                            doctor.getSpecialty() + "|" +
                            doctor.getContactNumber() + "|" +
                            doctor.getWorkingHours());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving doctors: " + e.getMessage());
        }
    }
    
    public static HashMap<String, Patient> loadPatients() {
        HashMap<String, Patient> patients = new HashMap<>();
        try {
            File file = new File(DATA_DIR + "patients.txt");
            if (!file.exists()) return patients;
            
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 8) {
                    Patient patient = new Patient(parts[0], parts[1], 
                        Integer.parseInt(parts[2]), parts[3], parts[4], 
                        parts[5], parts[6], parts[7]);
                    
                    if (parts.length > 8 && !parts[8].isEmpty()) {
                        for (String history : parts[8].split(";;;")) {
                            if (!history.trim().isEmpty()) {
                                patient.addMedicalHistory(history);
                            }
                        }
                    }
                    
                    if (parts.length > 9 && !parts[9].isEmpty()) {
                        for (String prescId : parts[9].split(";;;")) {
                            if (!prescId.trim().isEmpty()) {
                                patient.addPrescriptionId(prescId);
                            }
                        }
                    }
                    
                    patients.put(patient.getPatientId(), patient);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("⚠️  No saved patient data found. Starting fresh.");
        }
        return patients;
    }
    
    public static HashMap<String, Doctor> loadDoctors() {
        HashMap<String, Doctor> doctors = new HashMap<>();
        try {
            File file = new File(DATA_DIR + "doctors.txt");
            if (!file.exists()) return doctors;
            
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 5) {
                    Doctor doctor = new Doctor(parts[0], parts[1], parts[2], parts[3], parts[4]);
                    doctors.put(doctor.getDoctorId(), doctor);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("⚠️  No saved doctor data found. Starting fresh.");
        }
        return doctors;
    }
    
    public static void saveAllData(HospitalManagementSystem hms) {
        initializeDataDirectory();
        savePatients(hms.getPatients());
        saveDoctors(hms.getDoctors());
        System.out.println("\n💾 All data saved successfully!");
    }

    public static void saveUsers(HashMap<String, User> users) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "users.txt"));
            for (User user : users.values()) {
                writer.write(user.getUserId() + "|" +
                            user.getUsername() + "|" +
                            user.getPassword() + "|" +
                            user.getRole() + "|" +
                            user.getName() + "|" +
                            user.getContactNumber());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    public static HashMap<String, User> loadUsers() {
        HashMap<String, User> users = new HashMap<>();
        try {
            File file = new File(DATA_DIR + "users.txt");
            if (!file.exists()) return users;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 6) {
                    String userId = parts[0];
                    String username = parts[1];
                    String password = parts[2];
                    String role = parts[3];
                    String name = parts[4];
                    String contact = parts[5];
                    User user = new User(userId, username, password, role, name, contact);
                    users.put(username, user);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("⚠️  No saved user data found. Starting fresh.");
        }
        return users;
    }

    public static void saveAllData(HospitalManagementSystem hms, HashMap<String, User> users) {
        initializeDataDirectory();
        savePatients(hms.getPatients());
        saveDoctors(hms.getDoctors());
        saveUsers(users);
        System.out.println("\n💾 All data saved successfully!");
    }
}
