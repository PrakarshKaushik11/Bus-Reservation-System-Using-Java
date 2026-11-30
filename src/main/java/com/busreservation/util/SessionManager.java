package com.busreservation.util;

import com.busreservation.enums.UserRole;
import com.busreservation.model.User;

public class SessionManager {

    private static SessionManager instance;
    private User currentUser;

    private SessionManager() {
    }

    public static synchronized SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public boolean isAdmin() {
        return currentUser != null && currentUser.getRole() == UserRole.ADMIN;
    }

    public boolean isPassenger() {
        return currentUser != null && currentUser.getRole() == UserRole.PASSENGER;
    }

    public void clearSession() {
        this.currentUser = null;
    }
}
