package hospital;

public class User {
    private String userId;
    private String username;
    private String password;
    private String role;
    private String name;
    private String contactNumber;
    
    public User(String userId, String username, String password, String role, 
                String name, String contactNumber) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
        this.name = name;
        this.contactNumber = contactNumber;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public String getRole() {
        return role;
    }
    
    public String getName() {
        return name;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public boolean authenticate(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }
    
    @Override
    public String toString() {
        return String.format("User ID: %s | Username: %s | Role: %s | Name: %s",
                           userId, username, role, name);
    }
}
