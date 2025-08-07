package ui;

import data.Patient;
import data.Doctor;
import data.Appointment;
import file.FileHandler;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;

public class HospitalGUI extends JFrame {
    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    private JTextArea outputArea;
    private JTextField nameField, ageField, diseaseField;
    private JTextField searchField;
    private JList<String> suggestionList;
    private DefaultListModel<String> listModel;
    private JScrollPane scrollPane;

    public HospitalGUI() {
        setTitle("Hospital Management System");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(6, 2));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        inputPanel.add(ageField);

        inputPanel.add(new JLabel("Disease:"));
        diseaseField = new JTextField();
        inputPanel.add(diseaseField);

        JButton addButton = new JButton("Add Patient");
        addButton.addActionListener(e -> addPatient());
        inputPanel.add(addButton);

        JButton showButton = new JButton("Show Patients");
        showButton.addActionListener(e -> showPatients());
        inputPanel.add(showButton);

        JButton saveButton = new JButton("Save Patients");
        saveButton.addActionListener(e -> savePatients());
        inputPanel.add(saveButton);

        JButton loadButton = new JButton("Load Patients");
        loadButton.addActionListener(e -> loadPatients());
        inputPanel.add(loadButton);

        JButton updateButton = new JButton("Update Patient");
        updateButton.addActionListener(e -> updatePatient());
        inputPanel.add(updateButton);

        JButton deleteButton = new JButton("Delete Patient");
        deleteButton.addActionListener(e -> deletePatient());
        inputPanel.add(deleteButton);

        JButton addDoctorButton = new JButton("Add Doctor");
        addDoctorButton.addActionListener(e -> addDoctor());
        inputPanel.add(addDoctorButton);

        JButton appointmentButton = new JButton("Schedule Appointment");
        appointmentButton.addActionListener(e -> scheduleAppointment());
        inputPanel.add(appointmentButton);

        JButton showAppointmentsButton = new JButton("Show Appointments");
        showAppointmentsButton.addActionListener(e -> showAppointments());
        inputPanel.add(showAppointmentsButton);

        add(inputPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        createSearchBar();
        setVisible(true);
    }

    private void createSearchBar() {
        JLabel searchLabel = new JLabel("Search Patient: ");
        searchField = new JTextField(20);

        listModel = new DefaultListModel<>();
        suggestionList = new JList<>(listModel);
        scrollPane = new JScrollPane(suggestionList);
        scrollPane.setPreferredSize(new Dimension(200, 100));
        scrollPane.setVisible(false);

        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updateSuggestions(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updateSuggestions(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateSuggestions(); }
        });

        suggestionList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selected = suggestionList.getSelectedValue();
                if (selected != null) {
                    searchField.setText(selected);
                    scrollPane.setVisible(false);
                    showPatientDetails(selected);
                }
            }
        });

        JPanel panel = new JPanel();
        panel.add(searchLabel);
        panel.add(searchField);
        panel.add(scrollPane);
        add(panel, BorderLayout.SOUTH);
    }

    private void updateSuggestions() {
        String text = searchField.getText().toLowerCase();
        listModel.clear();

        if (text.isEmpty()) {
            scrollPane.setVisible(false);
            return;
        }

        for (Patient p : patients) {
            if (p.getName().toLowerCase().startsWith(text)) {
                listModel.addElement(p.getName());
            }
        }

        scrollPane.setVisible(!listModel.isEmpty());
    }

    private void showPatientDetails(String name) {
        for (Patient p : patients) {
            if (p.getName().equalsIgnoreCase(name)) {
                outputArea.append("Found: " + p + "\n");
                return;
            }
        }
        outputArea.append("Patient not found.\n");
    }

    private void addPatient() {
        try {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String disease = diseaseField.getText();

            Patient p = new Patient(name, age, disease);
            patients.add(p);
            outputArea.append("Added patient: " + p + "\n");
        } catch (NumberFormatException e) {
            outputArea.append("Invalid age entered.\n");
        }
    }

    private void showPatients() {
        outputArea.append("Patient Records:\n");
        for (Patient p : patients) {
            outputArea.append(p + "\n");
        }
    }

    private void savePatients() {
        try {
            FileHandler.savePatients(patients);
            outputArea.append("Patients saved successfully!\n");
        } catch (IOException e) {
            outputArea.append("Error saving patients.\n");
        }
    }

    private void loadPatients() {
        try {
            patients = FileHandler.loadPatients();
            outputArea.append("Patients loaded successfully!\n");
        } catch (IOException e) {
            outputArea.append("Error loading patients.\n");
        }
    }

    private void updatePatient() {
        String name = JOptionPane.showInputDialog("Enter patient name to update:");
        for (Patient p : patients) {
            if (p.getName().equalsIgnoreCase(name)) {
                String newDisease = JOptionPane.showInputDialog("Enter new disease:");
                p.setDisease(newDisease);
                outputArea.append("Updated: " + p + "\n");
                return;
            }
        }
        outputArea.append("Patient not found.\n");
    }

    private void deletePatient() {
        String name = JOptionPane.showInputDialog("Enter patient name to delete:");
        patients.removeIf(p -> p.getName().equalsIgnoreCase(name));
        outputArea.append("Deleted patient (if existed): " + name + "\n");
    }

    private void addDoctor() {
        String name = JOptionPane.showInputDialog("Enter doctor's name:");
        String specialty = JOptionPane.showInputDialog("Enter specialty:");
        Doctor d = new Doctor(name, specialty);
        doctors.add(d);
        outputArea.append("Added doctor: " + d + "\n");
    }

    private void scheduleAppointment() {
        String patientName = JOptionPane.showInputDialog("Enter patient name:");
        String doctorName = JOptionPane.showInputDialog("Enter doctor name:");
        String date = JOptionPane.showInputDialog("Enter appointment date:");

        Patient patient = null;
        Doctor doctor = null;

        for (Patient p : patients) {
            if (p.getName().equalsIgnoreCase(patientName)) {
                patient = p;
                break;
            }
        }

        for (Doctor d : doctors) {
            if (d.getName().equalsIgnoreCase(doctorName)) {
                doctor = d;
                break;
            }
        }

        if (patient != null && doctor != null) {
            Appointment appt = new Appointment(patient, doctor, date);
            appointments.add(appt);
            outputArea.append("Scheduled: " + appt + "\n");
        } else {
            outputArea.append("Invalid patient or doctor.\n");
        }
    }

    private void showAppointments() {
        outputArea.append("Appointments:\n");
        for (Appointment a : appointments) {
            outputArea.append(a + "\n");
        }
    }
}
