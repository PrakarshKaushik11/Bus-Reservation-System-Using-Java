package com.busreservation.service;

import com.busreservation.dao.*;
import com.busreservation.enums.BookingStatus;
import com.busreservation.exception.AuthenticationException;
import com.busreservation.exception.DatabaseException;
import com.busreservation.exception.UserNotFoundException;
import com.busreservation.model.User;
import com.busreservation.util.SessionManager;
import com.busreservation.util.ValidationUtil;

import java.util.List;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    public User getUserById(Long id) throws DatabaseException, UserNotFoundException {
        User user = userDAO.getUserById(id);
        if (user == null) {
            throw new UserNotFoundException("User not found with id: " + id);
        }
        return user;
    }

    public User getUserByEmail(String email) throws DatabaseException, UserNotFoundException, AuthenticationException {
        if (!ValidationUtil.isValidEmail(email)) {
            throw new AuthenticationException("Invalid email address");
        }
        User user = userDAO.getUserByEmail(email);
        if (user == null) {
            throw new UserNotFoundException("User not found with email: " + email);
        }
        return user;
    }

    public List<User> getAllUsers() throws DatabaseException, AuthenticationException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can view all users");
        }
        return userDAO.getAllUsers();
    }

    public void updateProfile(User user) throws DatabaseException, AuthenticationException {
        if (user.getId() == null) {
            throw new AuthenticationException("User ID is required");
        }
        if (!ValidationUtil.isValidName(user.getFullName())) {
            throw new AuthenticationException("Invalid full name");
        }
        if (!ValidationUtil.isValidPhone(user.getPhone())) {
            throw new AuthenticationException("Invalid phone number");
        }
        userDAO.updateUser(user);
    }

    public void updateUserStatus(Long id, String status) throws DatabaseException, AuthenticationException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can update user status");
        }
        userDAO.updateUserStatus(id, status);
    }

    public void deleteUser(Long id) throws DatabaseException, AuthenticationException, UserNotFoundException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can delete users");
        }
        User user = userDAO.getUserById(id);
        if (user == null) {
            throw new UserNotFoundException("User not found with id: " + id);
        }

        BookingDAO bookingDAO = new BookingDAO();
        PaymentDAO paymentDAO = new PaymentDAO();
        TicketDAO ticketDAO = new TicketDAO();

        List<Long> bookingIds = bookingDAO.getBookingIdsByUserId(id);
        for (Long bookingId : bookingIds) {
            paymentDAO.deletePaymentsByBookingId(bookingId);
            ticketDAO.deleteTicketsByBookingId(bookingId);
            bookingDAO.deleteBooking(bookingId);
        }

        userDAO.deleteUser(id);
    }
}
