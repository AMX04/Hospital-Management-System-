package hospital;

import java.util.HashMap;

public class UserManagement {
    private HashMap<String, User> users;
    private int userCounter;
    
    public UserManagement() {
        users = new HashMap<>();
        userCounter = 1;
        initializeDefaultUsers();
    }
    
    private void initializeDefaultUsers() {
        addUser("admin", "admin123", "ADMIN", "System Administrator", "555-0001");
        addUser("receptionist", "recep123", "RECEPTIONIST", "Reception Desk", "555-0002");
        addUser("doctor1", "doc123", "DOCTOR", "Dr. Sarah Johnson", "555-0101");
        addUser("doctor2", "doc123", "DOCTOR", "Dr. Michael Chen", "555-0102");
        addUser("doctor3", "doc123", "DOCTOR", "Dr. Emily Davis", "555-0103");
        addUser("patient1", "pat123", "PATIENT", "John Doe", "555-1001");
    }
    
    public String addUser(String username, String password, String role, 
                         String name, String contactNumber) {
        String userId = role.substring(0, 1) + "U" + userCounter++;
        User user = new User(userId, username, password, role, name, contactNumber);
        users.put(username, user);
        return userId;
    }
    
    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.authenticate(username, password)) {
            return user;
        }
        return null;
    }
    
    public User getUserByUsername(String username) {
        return users.get(username);
    }
    
    public String createPatientUser(String username, String password, String patientId, String name) {
        String userId = "PU" + userCounter++;
        User user = new User(userId, username, password, "PATIENT", name, "");
        users.put(username, user);
        return userId;
    }
    // Return internal map for persistence
    public HashMap<String, User> getAllUsers() {
        return users;
    }

    // Replace current users with loaded users (used when loading from disk)
    public void setUsers(HashMap<String, User> loadedUsers) {
        if (loadedUsers == null || loadedUsers.isEmpty()) return;
        this.users = loadedUsers;

        // Recompute userCounter to avoid ID collisions: find max numeric suffix
        int max = 0;
        for (User u : users.values()) {
            String id = u.getUserId();
            if (id != null) {
                String digits = id.replaceAll("\\D+", "");
                if (!digits.isEmpty()) {
                    try {
                        int n = Integer.parseInt(digits);
                        if (n > max) max = n;
                    } catch (NumberFormatException ex) {
                        // ignore
                    }
                }
            }
        }
        this.userCounter = max + 1;
    }

    public String createDoctorUser(String username, String password, String doctorId, String name) {
        String userId = "DU" + userCounter++;
        User user = new User(userId, username, password, "DOCTOR", name, "");
        users.put(username, user);
        return userId;
    }
    
    public void displayAllUsers() {
        if (users.isEmpty()) {
            System.out.println("\nNo users in the system.");
            return;
        }
        
        System.out.println("\n========== All System Users ==========");
        for (User user : users.values()) {
            System.out.println(user.toString());
        }
        System.out.println("=====================================\n");
    }
}
