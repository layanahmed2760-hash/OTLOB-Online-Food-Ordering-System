/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package users;

import java.util.ArrayList;
import java.util.HashMap;
import storage.DataValidator;

/**
 *
 * @author judy
 */

public class AuthenticationService {

    private User currentUser;

    public AuthenticationService() {
        currentUser = null;
    }

    // CREATE HASHMAP OF USERS
    public HashMap<String, User> CreateUserMap() {

        HashMap<String, User> UsersMap = new HashMap<>();

        ArrayList<User> Users = User.ReadAllUsers();

        if (Users == null) {
            return UsersMap;
        }

        for (int i = 0; i < Users.size(); i++) {

            User U = Users.get(i);

            UsersMap.put(U.getEmail().toLowerCase(), U);
        }

        return UsersMap;
    }

    // REGISTER CUSTOMER
    public Customer registerCustomer(Customer customer) {

        if (customer == null) {
            return null;
        }

        if (!DataValidator.isValidID(customer.getUserId())
                || !DataValidator.isNotEmpty(customer.getFullName())
                || !DataValidator.isValidEmail(customer.getEmail())
                || !DataValidator.isNotEmpty(customer.getPhoneNumber())
                || !DataValidator.isNotEmpty(customer.getPassword())) {

            return null;
        }

        ArrayList<User> Users = User.ReadAllUsers();

        if (Users == null) {
            return null;
        }

        // Check for duplicate user ID or email
        for (int i = 0; i < Users.size(); i++) {

            User U = Users.get(i);

            if (U.getUserId() == customer.getUserId()
                    || U.getEmail().equalsIgnoreCase(customer.getEmail())) {

                return null;
            }
        }

        if (customer.CreateUser()) {
            return customer;
        }

        return null;
    }

    // VALIDATE EMAIL AND PASSWORD USING HASHMAP
    public boolean validateCredentials(String email, String password) {

        if (!DataValidator.isNotEmpty(email)
                || !DataValidator.isNotEmpty(password)) {

            return false;
        }

        HashMap<String, User> UsersMap = CreateUserMap();

        User U = UsersMap.get(email.toLowerCase());

        if (U != null && U.getPassword().equals(password)) {
            return true;
        }

        return false;
    }

    // LOGIN USING HASHMAP
    public boolean login(String email, String password) {

        currentUser = null;

        if (email == null || password == null
                || email.trim().isEmpty() || password.isEmpty()) {

            return false;
        }

        HashMap<String, User> UsersMap = CreateUserMap();

        User U = UsersMap.get(email.toLowerCase());

        if (U != null && U.getPassword().equals(password)) {

            String Role = U.getRole();

            if (Role.equalsIgnoreCase("CUSTOMER")) {

                currentUser = new Customer(
                        U.getUserId(),
                        U.getFullName(),
                        U.getEmail(),
                        U.getPhoneNumber(),
                        U.getPassword());

            } else if (Role.equalsIgnoreCase("ADMINISTRATOR")) {

                currentUser = new Administrator(
                        U.getUserId(),
                        U.getFullName(),
                        U.getEmail(),
                        U.getPhoneNumber(),
                        U.getPassword(),
                        U.getEmployeeId());

            } else if (Role.equalsIgnoreCase("CASHIER")) {

                currentUser = new Cashier(
                        U.getUserId(),
                        U.getFullName(),
                        U.getEmail(),
                        U.getPhoneNumber(),
                        U.getPassword(),
                        U.getEmployeeId());

            } else if (Role.equalsIgnoreCase("RESTAURANT_MANAGER")) {

                currentUser = new RestaurantManager(
                        U.getUserId(),
                        U.getFullName(),
                        U.getEmail(),
                        U.getPhoneNumber(),
                        U.getPassword(),
                        U.getEmployeeId());

            } else {
                return false;
            }

            return true;
        }

        return false;
    }

    // LOGOUT
    public void logout() {
        currentUser = null;
    }

    // GET THE CURRENTLY LOGGED-IN USER
    public User getCurrentUser() {
        return currentUser;
    }
}