package hospital;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class Billing {
    private String billId;
    private Patient patient;
    private LocalDateTime billDate;
    private Map<String, Double> services;
    private double totalAmount;
    private String paymentStatus;
    
    public Billing(String billId, Patient patient) {
        this.billId = billId;
        this.patient = patient;
        this.billDate = LocalDateTime.now();
        this.services = new HashMap<>();
        this.totalAmount = 0.0;
        this.paymentStatus = "Pending";
    }
    
    public void addService(String serviceName, double cost) {
        services.put(serviceName, cost);
        calculateTotal();
    }
    
    private void calculateTotal() {
        totalAmount = 0.0;
        for (double cost : services.values()) {
            totalAmount += cost;
        }
    }
    
    public String getBillId() {
        return billId;
    }
    
    public Patient getPatient() {
        return patient;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    public void setPaymentStatus(String status) {
        this.paymentStatus = status;
    }
    
    public void generateInvoice() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              HOSPITAL BILLING INVOICE                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("\nBill ID: " + billId);
        System.out.println("Date: " + billDate.format(formatter));
        System.out.println("\nPatient Information:");
        System.out.println("  Name: " + patient.getName());
        System.out.println("  ID: " + patient.getPatientId());
        System.out.println("  Contact: " + patient.getContactNumber());
        
        System.out.println("\n" + "─".repeat(56));
        System.out.println(String.format("%-40s %15s", "Service", "Amount"));
        System.out.println("─".repeat(56));
        
        for (Map.Entry<String, Double> entry : services.entrySet()) {
            System.out.println(String.format("%-40s $%14.2f", entry.getKey(), entry.getValue()));
        }
        
        System.out.println("─".repeat(56));
        System.out.println(String.format("%-40s $%14.2f", "TOTAL AMOUNT", totalAmount));
        System.out.println("─".repeat(56));
        System.out.println("\nPayment Status: " + paymentStatus);
        System.out.println("\n" + "═".repeat(56) + "\n");
    }
}
