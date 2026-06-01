package org.example.service;

import org.example.model.User;

import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private final Map<String, User> users = new HashMap<>();
    private User loggedInUser = null;

    // Simple hash simulation (NOT for production)
    private String hash(String password) {
        return "hashed_" + password;
    }

    public boolean register(String email, String password,
                            String firstName, String lastName) {
        if (email == null || email.isBlank())          return false;
        if (password == null || password.length() < 6) return false;
        if (users.containsKey(email))                  return false;

        users.put(email, new User(email, hash(password), firstName, lastName, "customer"));
        return true;
    }

    /**
     * Test-only helper: registers a user directly with a given role,
     * bypassing the public register() validations for role assignment.
     * Use only in step definitions – never in production code.
     */
    public void registerAdmin(String email, String password,
                              String firstName, String lastName) {
        users.put(email, new User(email, hash(password), firstName, lastName, "admin"));
    }

    public boolean login(String email, String password) {
        User user = users.get(email);
        if (user == null)                                    return false;
        if (!user.getPasswordHash().equals(hash(password))) return false;
        loggedInUser = user;
        return true;
    }

    public void logout() {
        loggedInUser = null;
    }

    public User    getLoggedInUser()           { return loggedInUser; }
    public boolean isLoggedIn()                { return loggedInUser != null; }
    public boolean userExists(String email)    { return users.containsKey(email); }

    public void reset() {
        users.clear();
        loggedInUser = null;
    }
}
