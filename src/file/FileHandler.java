// package file;

// import data.Patient;
// import java.io.*;
// import java.util.ArrayList;

// public class FileHandler {
//     private static final String FILE_NAME = "patients.txt";

//     public static void savePatients(ArrayList<Patient> patients) throws IOException {
//         try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
//             for (Patient p : patients) {
//                 writer.write(p.toString() + "\n");
//             }
//         }
//     }

//     public static ArrayList<String> loadPatients() throws IOException {
//         ArrayList<String> lines = new ArrayList<>();
//         try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
//             String line;
//             while ((line = reader.readLine()) != null) {
//                 lines.add(line);
//             }
//         }
//         return lines;
//     }
// }

package file;

import data.Patient;
import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "patients.txt";

    public static void savePatients(ArrayList<Patient> patients) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        for (Patient p : patients) {
            writer.write(p.getName() + "," + p.getAge() + "," + p.getDisease());
            writer.newLine();
        }
        writer.close();
    }

    public static ArrayList<Patient> loadPatients() throws IOException {
        ArrayList<Patient> patients = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 3) {
                patients.add(new Patient(parts[0], Integer.parseInt(parts[1]), parts[2]));
            }
        }
        reader.close();
        return patients;
    }
}
