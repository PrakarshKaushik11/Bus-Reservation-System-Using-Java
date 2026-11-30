package com.busreservation.service;

import com.busreservation.dao.UserDAO;
import com.busreservation.enums.UserRole;
import com.busreservation.enums.UserStatus;
import com.busreservation.exception.AuthenticationException;
import com.busreservation.exception.DatabaseException;
import com.busreservation.model.User;
import com.busreservation.util.PasswordUtil;
import com.busreservation.util.SessionManager;
import com.busreservation.util.ValidationUtil;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    public User registerUser(User user) throws DatabaseException, AuthenticationException {
        if (!ValidationUtil.isValidName(user.getFullName())) {
            throw new AuthenticationException("Invalid full name");
        }
        if (!ValidationUtil.isValidEmail(user.getEmail())) {
            throw new AuthenticationException("Invalid email address");
        }
        if (!ValidationUtil.isValidPhone(user.getPhone())) {
            throw new AuthenticationException("Invalid phone number");
        }
        if (!ValidationUtil.isValidPassword(user.getPasswordHash())) {
            throw new AuthenticationException("Password must be at least 6 characters");
        }
        if (userDAO.existsByEmail(user.getEmail())) {
            throw new AuthenticationException("Email already registered");
        }

        user.setPasswordHash(PasswordUtil.hashPassword(user.getPasswordHash()));
        user.setRole(UserRole.PASSENGER);
        user.setStatus(UserStatus.ACTIVE);

        Long id = userDAO.createUser(user);
        user.setId(id);
        return user;
    }

    public User login(String email, String password) throws AuthenticationException, DatabaseException {
        if (!ValidationUtil.isValidEmail(email)) {
            throw new AuthenticationException("Invalid email address");
        }
        if (password == null || password.isEmpty()) {
            throw new AuthenticationException("Password cannot be empty");
        }

        User user = userDAO.getUserByEmail(email);
        if (user == null) {
            throw new AuthenticationException("Invalid email or password");
        }
        if (!PasswordUtil.verifyPassword(password, user.getPasswordHash())) {
            throw new AuthenticationException("Invalid email or password");
        }
        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new AuthenticationException("Account is not active");
        }

        SessionManager.getInstance().setCurrentUser(user);
        return user;
    }

    public void logout() {
        SessionManager.getInstance().clearSession();
    }
}
