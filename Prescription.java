package hospital;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Prescription {
    private String prescriptionId;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime prescriptionDate;
    private String diagnosis;
    private List<Medicine> medicines;
    private String additionalInstructions;
    
    public Prescription(String prescriptionId, Patient patient, Doctor doctor, String diagnosis) {
        this.prescriptionId = prescriptionId;
        this.patient = patient;
        this.doctor = doctor;
        this.prescriptionDate = LocalDateTime.now();
        this.diagnosis = diagnosis;
        this.medicines = new ArrayList<>();
        this.additionalInstructions = "";
    }
    
    public void addMedicine(String medicineName, String dosage, String frequency, int duration) {
        medicines.add(new Medicine(medicineName, dosage, frequency, duration));
    }
    
    public void setAdditionalInstructions(String instructions) {
        this.additionalInstructions = instructions;
    }
    
    public String getPrescriptionId() {
        return prescriptionId;
    }
    
    public Patient getPatient() {
        return patient;
    }
    
    public Doctor getDoctor() {
        return doctor;
    }
    
    public LocalDateTime getPrescriptionDate() {
        return prescriptionDate;
    }
    
    public String getDiagnosis() {
        return diagnosis;
    }
    
    public List<Medicine> getMedicines() {
        return medicines;
    }
    
    public String getAdditionalInstructions() {
        return additionalInstructions;
    }
    
    public void displayPrescription() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              MEDICAL PRESCRIPTION                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("\nPrescription ID: " + prescriptionId);
        System.out.println("Date: " + prescriptionDate.format(formatter));
        System.out.println("\nPatient Details:");
        System.out.println("  Name: " + patient.getName());
        System.out.println("  ID: " + patient.getPatientId());
        System.out.println("  Age: " + patient.getAge() + " | Gender: " + patient.getGender());
        System.out.println("  Blood Group: " + patient.getBloodGroup());
        
        System.out.println("\nDoctor Details:");
        System.out.println("  Dr. " + doctor.getName());
        System.out.println("  " + doctor.getSpecialty());
        System.out.println("  Contact: " + doctor.getContactNumber());
        
        System.out.println("\n" + "─".repeat(56));
        System.out.println("DIAGNOSIS: " + diagnosis);
        System.out.println("─".repeat(56));
        
        System.out.println("\nPRESCRIPTION:");
        if (medicines.isEmpty()) {
            System.out.println("  No medicines prescribed.");
        } else {
            for (int i = 0; i < medicines.size(); i++) {
                Medicine med = medicines.get(i);
                System.out.println("\n" + (i + 1) + ". " + med.getName());
                System.out.println("   Dosage: " + med.getDosage());
                System.out.println("   Frequency: " + med.getFrequency());
                System.out.println("   Duration: " + med.getDuration() + " days");
            }
        }
        
        if (!additionalInstructions.isEmpty()) {
            System.out.println("\n" + "─".repeat(56));
            System.out.println("ADDITIONAL INSTRUCTIONS:");
            System.out.println(additionalInstructions);
        }
        
        System.out.println("\n" + "═".repeat(56));
        System.out.println("Doctor's Signature: Dr. " + doctor.getName());
        System.out.println("═".repeat(56) + "\n");
    }
    
    private static class Medicine {
        private String name;
        private String dosage;
        private String frequency;
        private int duration;
        
        public Medicine(String name, String dosage, String frequency, int duration) {
            this.name = name;
            this.dosage = dosage;
            this.frequency = frequency;
            this.duration = duration;
        }
        
        public String getName() { return name; }
        public String getDosage() { return dosage; }
        public String getFrequency() { return frequency; }
        public int getDuration() { return duration; }
    }
}
