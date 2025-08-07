// package main;

// import data.Appointment;
// import data.Doctor;
// import data.Patient;
// import java.util.ArrayList;
// import java.util.Scanner;

// public class AppointmentMenu {
//     static ArrayList<Appointment> appointments = new ArrayList<>();

//     public static void scheduleAppointment(Scanner scanner, ArrayList<Patient> patients, ArrayList<Doctor> doctors) {
//         System.out.print("Enter patient name: ");
//         String patientName = scanner.nextLine();
//         System.out.print("Enter doctor name: ");
//         String doctorName = scanner.nextLine();
//         System.out.print("Enter appointment date: ");
//         String date = scanner.nextLine();

//         Patient patient = patients.stream()
//             .filter(p -> p.getName().equalsIgnoreCase(patientName))
//             .findFirst().orElse(null);

//         Doctor doctor = doctors.stream()
//             .filter(d -> d.getName().equalsIgnoreCase(doctorName))
//             .findFirst().orElse(null);

//         if (patient != null && doctor != null) {
//             appointments.add(new Appointment(patient, doctor, date));
//             System.out.println("✅ Appointment booked!");
//         } else {
//             System.out.println("❌ Invalid patient or doctor name.");
//         }
//     }

//     public static void showAppointments() {
//         System.out.println("📋 Appointments:");
//         for (Appointment a : appointments) {
//             System.out.println(a);
//         }
//     }
// }

