package application.model;

/**
 * Model class representing a registered user of the
 * Online Course Feedback System.
 * Stores the user's display name, login username, and password.
 */
public class User {

    //  Fields 
    private String fullName; // The user's full display name
    private String username; // Unique login identifier chosen at registration
    private String password; // The user's login password (plain text)

    /**
     * Constructs a new User with the given credentials and display name.
     *
     * @param fullName the user's full display name
     * @param username the unique login username
     * @param password the user's login password
     */
    public User(String fullName, String username, String password) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
    }

    //  Getters 

    /** @return the user's full display name */
    public String getFullName() { return fullName; }

    /** @return the user's unique login username */
    public String getUsername() { return username; }

    /** @return the user's login password */
    public String getPassword() { return password; }
}