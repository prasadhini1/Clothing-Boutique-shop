package model;

// This class is just a container to hold data about the person logged in
public class User {
    private String username;
    private String role; // 'Manager' or 'Clerk'

    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    // This allows other parts of the app to ask "What represents the user's role?"
    public String getRole() {
        return role;
    }
}