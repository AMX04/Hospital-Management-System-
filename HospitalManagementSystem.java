package hospital;

import java.time.LocalDateTime;
import java.util.*;

public class HospitalManagementSystem {
    private HashMap<String, Patient> patients;
    private HashMap<String, Doctor> doctors;
    private HashMap<String, Appointment> appointments;
    private HashMap<String, Billing> bills;
    private HashMap<String, Prescription> prescriptions;
    private PriorityQueue<Appointment> emergencyQueue;
    private Queue<Appointment> regularQueue;
    private int patientCounter;
    private int doctorCounter;
    private int appointmentCounter;
    private int billCounter;
    private int prescriptionCounter;
    
    public HospitalManagementSystem() {
        DataPersistence.initializeDataDirectory();
        
        patients = DataPersistence.loadPatients();
        doctors = DataPersistence.loadDoctors();
        appointments = new HashMap<>();
        bills = new HashMap<>();
        prescriptions = new HashMap<>();
        emergencyQueue = new PriorityQueue<>();
        regularQueue = new LinkedList<>();
        
        patientCounter = 1001 + patients.size();
        doctorCounter = 501 + doctors.size();
        appointmentCounter = 1;
        billCounter = 1;
        prescriptionCounter = 1;
        
        if (doctors.isEmpty()) {
            initializeSampleDoctors();
        }
        
        if (patients.isEmpty()) {
            initializeSamplePatients();
        }
    }
    
    private void initializeSamplePatients() {
        addPatient("John Doe", 30, "Male", "555-1001", "123 Main St", "O+", "555-9999");
    }
    
    private void initializeSampleDoctors() {
        addDoctor("Dr. Sarah Johnson", "Cardiology", "555-0101", "9:00 AM - 5:00 PM");
        addDoctor("Dr. Michael Chen", "Neurology", "555-0102", "10:00 AM - 6:00 PM");
        addDoctor("Dr. Emily Davis", "Pediatrics", "555-0103", "8:00 AM - 4:00 PM");
        addDoctor("Dr. Robert Wilson", "Orthopedics", "555-0104", "9:00 AM - 5:00 PM");
        addDoctor("Dr. Jennifer Brown", "General Medicine", "555-0105", "8:00 AM - 8:00 PM");
    }
    
    public String addPatient(String name, int age, String gender, String contactNumber,
                           String address, String bloodGroup, String emergencyContact) {
        String patientId = "P" + patientCounter++;
        Patient patient = new Patient(patientId, name, age, gender, contactNumber, 
                                     address, bloodGroup, emergencyContact);
        patients.put(patientId, patient);
        DataPersistence.savePatients(patients);
        return patientId;
    }
    
    public String addDoctor(String name, String specialty, String contactNumber, String workingHours) {
        String doctorId = "D" + doctorCounter++;
        Doctor doctor = new Doctor(doctorId, name, specialty, contactNumber, workingHours);
        doctors.put(doctorId, doctor);
        DataPersistence.saveDoctors(doctors);
        return doctorId;
    }
    
    public Patient searchPatient(String patientId) {
        return patients.get(patientId);
    }
    
    public Doctor searchDoctor(String doctorId) {
        return doctors.get(doctorId);
    }
    
    public List<Doctor> searchDoctorsBySpecialty(String specialty) {
        List<Doctor> result = new ArrayList<>();
        for (Doctor doctor : doctors.values()) {
            if (doctor.getSpecialty().equalsIgnoreCase(specialty)) {
                result.add(doctor);
            }
        }
        return result;
    }
    
    public String bookAppointment(String patientId, String doctorId, LocalDateTime dateTime,
                                 int priority, String reasonForVisit) {
        Patient patient = searchPatient(patientId);
        Doctor doctor = searchDoctor(doctorId);
        
        if (patient == null) {
            return "Error: Patient not found!";
        }
        if (doctor == null) {
            return "Error: Doctor not found!";
        }
        
        String appointmentId = "APT" + appointmentCounter++;
        Appointment appointment = new Appointment(appointmentId, patient, doctor, 
                                                  dateTime, priority, reasonForVisit);
        appointments.put(appointmentId, appointment);
        
        if (priority <= 2) {
            emergencyQueue.offer(appointment);
        } else {
            regularQueue.offer(appointment);
        }
        
        return appointmentId;
    }
    
    public void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("\nNo patients registered in the system.");
            return;
        }
        
        System.out.println("\n========== All Registered Patients ==========");
        for (Patient patient : patients.values()) {
            System.out.println(patient.toString());
            System.out.println("─".repeat(50));
        }
    }
    
    public void displayAllDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("\nNo doctors available in the system.");
            return;
        }
        
        System.out.println("\n========== All Available Doctors ==========");
        for (Doctor doctor : doctors.values()) {
            System.out.println(doctor.toString());
        }
        System.out.println("=".repeat(100));
    }
    
    public void displayAllAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("\nNo appointments scheduled.");
            return;
        }
        
        System.out.println("\n========== All Appointments ==========");
        for (Appointment appointment : appointments.values()) {
            appointment.displayDetails();
        }
    }
    
    public void displayEmergencyQueue() {
        if (emergencyQueue.isEmpty()) {
            System.out.println("\nNo emergency appointments in queue.");
            return;
        }
        
        System.out.println("\n========== Emergency Queue (Priority Order) ==========");
        PriorityQueue<Appointment> tempQueue = new PriorityQueue<>(emergencyQueue);
        int position = 1;
        while (!tempQueue.isEmpty()) {
            Appointment apt = tempQueue.poll();
            System.out.println("Position " + position++ + ":");
            apt.displayDetails();
        }
    }
    
    public void displayRegularQueue() {
        if (regularQueue.isEmpty()) {
            System.out.println("\nNo regular appointments in queue.");
            return;
        }
        
        System.out.println("\n========== Regular Appointment Queue ==========");
        int position = 1;
        for (Appointment apt : regularQueue) {
            System.out.println("Position " + position++ + ":");
            apt.displayDetails();
        }
    }
    
    public String createBill(String patientId) {
        Patient patient = searchPatient(patientId);
        if (patient == null) {
            return "Error: Patient not found!";
        }
        
        String billId = "BILL" + billCounter++;
        Billing bill = new Billing(billId, patient);
        bills.put(billId, bill);
        return billId;
    }
    
    public Billing getBill(String billId) {
        return bills.get(billId);
    }
    
    public void addMedicalHistory(String patientId, String record) {
        Patient patient = searchPatient(patientId);
        if (patient != null) {
            patient.addMedicalHistory(record);
            System.out.println("Medical history updated successfully!");
        } else {
            System.out.println("Patient not found!");
        }
    }
    
    public int getTotalPatients() {
        return patients.size();
    }
    
    public int getTotalDoctors() {
        return doctors.size();
    }
    
    public int getTotalAppointments() {
        return appointments.size();
    }
    
    public String createPrescription(String patientId, String doctorId, String diagnosis) {
        Patient patient = searchPatient(patientId);
        Doctor doctor = searchDoctor(doctorId);
        
        if (patient == null) {
            return "Error: Patient not found!";
        }
        if (doctor == null) {
            return "Error: Doctor not found!";
        }
        
        String prescriptionId = "RX" + prescriptionCounter++;
        Prescription prescription = new Prescription(prescriptionId, patient, doctor, diagnosis);
        prescriptions.put(prescriptionId, prescription);
        patient.addPrescriptionId(prescriptionId);
        
        return prescriptionId;
    }
    
    public Prescription getPrescription(String prescriptionId) {
        return prescriptions.get(prescriptionId);
    }
    
    public List<Prescription> getPatientPrescriptions(String patientId) {
        Patient patient = searchPatient(patientId);
        List<Prescription> result = new ArrayList<>();
        
        if (patient != null) {
            for (String rxId : patient.getPrescriptionIds()) {
                Prescription rx = prescriptions.get(rxId);
                if (rx != null) {
                    result.add(rx);
                }
            }
        }
        
        return result;
    }
    
    public Doctor findDoctorByName(String doctorName) {
        for (Doctor doctor : doctors.values()) {
            if (doctor.getName().equalsIgnoreCase(doctorName)) {
                return doctor;
            }
        }
        return null;
    }
    
    public Patient findPatientByName(String patientName) {
        for (Patient patient : patients.values()) {
            if (patient.getName().equalsIgnoreCase(patientName)) {
                return patient;
            }
        }
        return null;
    }
    
    public HashMap<String, Patient> getPatients() {
        return patients;
    }
    
    public HashMap<String, Doctor> getDoctors() {
        return doctors;
    }
}
