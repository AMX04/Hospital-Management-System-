package hospital;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Appointment implements Comparable<Appointment> {
    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime appointmentDateTime;
    private String status;
    private int priority;
    private String reasonForVisit;
    
    public Appointment(String appointmentId, Patient patient, Doctor doctor, 
                      LocalDateTime appointmentDateTime, int priority, String reasonForVisit) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDateTime = appointmentDateTime;
        this.priority = priority;
        this.status = "Scheduled";
        this.reasonForVisit = reasonForVisit;
    }
    
    public String getAppointmentId() {
        return appointmentId;
    }
    
    public Patient getPatient() {
        return patient;
    }
    
    public Doctor getDoctor() {
        return doctor;
    }
    
    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public int getPriority() {
        return priority;
    }
    
    public String getReasonForVisit() {
        return reasonForVisit;
    }
    
    @Override
    public int compareTo(Appointment other) {
        return Integer.compare(this.priority, other.priority);
    }
    
    public void displayDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.println("\n========== Appointment Details ==========");
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient: " + patient.getName() + " (ID: " + patient.getPatientId() + ")");
        System.out.println("Doctor: Dr. " + doctor.getName() + " (" + doctor.getSpecialty() + ")");
        System.out.println("Date & Time: " + appointmentDateTime.format(formatter));
        System.out.println("Status: " + status);
        System.out.println("Priority: " + (priority == 1 ? "Emergency" : priority == 2 ? "Urgent" : "Regular"));
        System.out.println("Reason: " + reasonForVisit);
        System.out.println("=========================================\n");
    }
}
