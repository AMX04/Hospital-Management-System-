package hospital;

import java.util.ArrayList;
import java.util.List;

public class Patient {
    private String patientId;
    private String name;
    private int age;
    private String gender;
    private String contactNumber;
    private String address;
    private String bloodGroup;
    private List<String> medicalHistory;
    private List<String> prescriptionIds;
    private String emergencyContact;
    
    public Patient(String patientId, String name, int age, String gender, 
                   String contactNumber, String address, String bloodGroup, 
                   String emergencyContact) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.address = address;
        this.bloodGroup = bloodGroup;
        this.emergencyContact = emergencyContact;
        this.medicalHistory = new ArrayList<>();
        this.prescriptionIds = new ArrayList<>();
    }
    
    public void addMedicalHistory(String record) {
        medicalHistory.add(record);
    }
    
    public void addPrescriptionId(String prescriptionId) {
        prescriptionIds.add(prescriptionId);
    }
    
    public List<String> getPrescriptionIds() {
        return prescriptionIds;
    }
    
    public String getPatientId() {
        return patientId;
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getGender() {
        return gender;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public String getAddress() {
        return address;
    }
    
    public String getBloodGroup() {
        return bloodGroup;
    }
    
    public String getEmergencyContact() {
        return emergencyContact;
    }
    
    public List<String> getMedicalHistory() {
        return medicalHistory;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Patient ID: %s\nName: %s\nAge: %d\nGender: %s\nContact: %s\n" +
            "Address: %s\nBlood Group: %s\nEmergency Contact: %s",
            patientId, name, age, gender, contactNumber, address, bloodGroup, emergencyContact
        );
    }
    
    public void displayDetails() {
        System.out.println("\n========== Patient Details ==========");
        System.out.println(this.toString());
        if (!medicalHistory.isEmpty()) {
            System.out.println("\nMedical History:");
            for (int i = 0; i < medicalHistory.size(); i++) {
                System.out.println((i + 1) + ". " + medicalHistory.get(i));
            }
        }
        System.out.println("=====================================\n");
    }
}
