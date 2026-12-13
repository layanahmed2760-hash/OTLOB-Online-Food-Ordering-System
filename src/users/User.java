
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package users;

import storage.BinaryFileManager;
import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author judy
 */
public abstract class User implements Serializable {

    private int userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String password;

    private static BinaryFileManager MyFileManager =
            new BinaryFileManager();

    protected static String FilePath =
        "BinaryFiles/users.dat";
    // Default constructor
    public User() {
        userId = 0;
        fullName = "";
        email = "";
        phoneNumber = "";
        password = "";
    }

    // Parameterized constructor
    public User(int userId, String fullName, String email,
            String phoneNumber, String password) {

        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Each subclass must override this method
    public abstract String getRole();

    public int getEmployeeId() {
        return 0;
    }

    // READ: Load all users from binary file
    public static ArrayList<User> ReadAllUsers() {

        ArrayList<?> Result =
                MyFileManager.readListFromBinaryFile(FilePath);

        if (Result == null) {
            return null;
        }

        ArrayList<User> Users = new ArrayList<>();

        for (int i = 0; i < Result.size(); i++) {

            Object obj = Result.get(i);

            Users.add((User) obj);
        }

        return Users;
    }

    // CREATE
    public boolean CreateUser() {

        ArrayList<User> Users = ReadAllUsers();

        if (Users == null) {
            return false;
        }

        // Check if user ID already exists
        for (int i = 0; i < Users.size(); i++) {

            User U = Users.get(i);

            if (U.getUserId() == userId) {
                return false;
            }
        }

        Users.add(this);

        return MyFileManager.saveListToBinaryFile(
                FilePath, Users);
    }

    // READ: Read all users
    public Object[] ReadUsers() {

        ArrayList<User> Users = ReadAllUsers();

        if (Users == null) {
            return new Object[0];
        }

        return Users.toArray();
    }

    // UPDATE
    public boolean UpdateUser(String fullName, String email,
            String phoneNumber, String password) {

        if (fullName == null || fullName.trim().isEmpty()
                || email == null || !email.contains("@")
                || !email.contains(".")
                || phoneNumber == null
                || phoneNumber.trim().isEmpty()
                || password == null || password.isEmpty()) {

            return false;
        }

        ArrayList<User> Users = ReadAllUsers();

        if (Users == null) {
            return false;
        }

        for (int i = 0; i < Users.size(); i++) {

            User U = Users.get(i);

            if (U.getUserId() == userId) {

                U.setFullName(fullName);
                U.setEmail(email);
                U.setPhoneNumber(phoneNumber);
                U.setPassword(password);

                if (MyFileManager.saveListToBinaryFile(
                        FilePath, Users)) {

                    this.fullName = fullName;
                    this.email = email;
                    this.phoneNumber = phoneNumber;
                    this.password = password;

                    return true;
                }

                return false;
            }
        }

        return false;
    }

    // DELETE
    public boolean DeleteUser() {

        ArrayList<User> Users = ReadAllUsers();

        if (Users == null) {
            return false;
        }

        for (int i = 0; i < Users.size(); i++) {

            if (Users.get(i).getUserId() == userId) {

                Users.remove(i);

                return MyFileManager.saveListToBinaryFile(
                        FilePath, Users);
            }
        }

        return false;
    }
}
