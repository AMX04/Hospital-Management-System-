package data;

import java.util.HashMap;

public class Login {
    private HashMap<String, String> users = new HashMap<>();
    private HashMap<String, String> roles = new HashMap<>();

    public Login() {
        // username → password
        users.put("superadmin", "admin123");
        users.put("doctor1", "doc123");
        users.put("reception", "rec123");
        users.put("patient1", "pat123");

        // username → role
        roles.put("superadmin", "SuperAdmin");
        roles.put("doctor1", "Doctor");
        roles.put("reception", "Receptionist");
        roles.put("patient1", "Patient");
    }

    public boolean authenticate(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    public String getRole(String username) {
        return roles.getOrDefault(username, "Unknown");
    }
}
