package hospital;

import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private String doctorId;
    private String name;
    private String specialty;
    private String contactNumber;
    private boolean available;
    private List<String> workingDays;
    private String workingHours;
    
    public Doctor(String doctorId, String name, String specialty, 
                  String contactNumber, String workingHours) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialty = specialty;
        this.contactNumber = contactNumber;
        this.available = true;
        this.workingHours = workingHours;
        this.workingDays = new ArrayList<>();
        this.workingDays.add("Monday");
        this.workingDays.add("Tuesday");
        this.workingDays.add("Wednesday");
        this.workingDays.add("Thursday");
        this.workingDays.add("Friday");
    }
    
    public String getDoctorId() {
        return doctorId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getSpecialty() {
        return specialty;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public boolean isAvailable() {
        return available;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public String getWorkingHours() {
        return workingHours;
    }
    
    public List<String> getWorkingDays() {
        return workingDays;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Doctor ID: %s | Name: Dr. %s | Specialty: %s | Contact: %s | Status: %s | Hours: %s",
            doctorId, name, specialty, contactNumber, 
            (available ? "Available" : "Not Available"), workingHours
        );
    }
    
    public void displayDetails() {
        System.out.println("\n========== Doctor Details ==========");
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Name: Dr. " + name);
        System.out.println("Specialty: " + specialty);
        System.out.println("Contact: " + contactNumber);
        System.out.println("Status: " + (available ? "Available" : "Not Available"));
        System.out.println("Working Hours: " + workingHours);
        System.out.print("Working Days: ");
        for (String day : workingDays) {
            System.out.print(day + " ");
        }
        System.out.println("\n====================================\n");
    }
}
