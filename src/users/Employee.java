
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package users;

import java.util.ArrayList;
import storage.BinaryFileManager;

/**
 *
 * @author judy
 */
public abstract class Employee extends User {

    private int employeeId;

    private static BinaryFileManager MyFileManager =
            new BinaryFileManager();

    public Employee(int userId, String fullName, String email,
            String phoneNumber, String password,
            int employeeId) {

        super(userId, fullName, email, phoneNumber, password);
        this.employeeId = employeeId;
    }

    @Override
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    // ADD EMPLOYEE
    public boolean addEmployee(Employee employee) {

        if (employee == null) {
            return false;
        }

        if (employee.getUserId() <= 0
                || employee.getEmployeeId() <= 0
                || employee.getFullName() == null
                || employee.getFullName().trim().isEmpty()
                || employee.getEmail() == null
                || employee.getEmail().trim().isEmpty()
                || employee.getPhoneNumber() == null
                || employee.getPassword() == null) {

            return false;
        }

        ArrayList<User> Users = ReadAllUsers();

        if (Users == null) {
            Users = new ArrayList<>();
        }

        // Check for duplicate user ID, email, or employee ID
        for (int i = 0; i < Users.size(); i++) {

            User U = Users.get(i);

            if (U.getUserId() == employee.getUserId()
                    || U.getEmail().equalsIgnoreCase(employee.getEmail())
                    || U.getEmployeeId() == employee.getEmployeeId()) {

                return false;
            }
        }

        Users.add(employee);

        return MyFileManager.saveListToBinaryFile(FilePath, Users);
    }

    // READ ALL EMPLOYEES
    public Object[] ReadEmployees() {

        ArrayList<User> AllUsers = ReadAllUsers();
        ArrayList<Employee> Employees = new ArrayList<>();

        if (AllUsers == null) {
            return new Object[0];
        }

        for (int i = 0; i < AllUsers.size(); i++) {

            User MyUser = AllUsers.get(i);

            if (MyUser.getEmployeeId() > 0) {
                Employees.add((Employee) MyUser);
            }
        }

        return Employees.toArray();
    }

    // DELETE EMPLOYEE
    public boolean removeEmployee(int employeeId) {

        if (employeeId <= 0) {
            return false;
        }

        ArrayList<User> Users = ReadAllUsers();

        if (Users == null) {
            return false;
        }

        for (int i = 0; i < Users.size(); i++) {

            User U = Users.get(i);

            if (U.getEmployeeId() == employeeId) {

                Users.remove(i);

                return MyFileManager.saveListToBinaryFile(
                        FilePath, Users);
            }
        }

        return false;
    }

    // UPDATE EMPLOYEE ID
    public boolean updateEmployeeId(int employeeId) {

        if (employeeId <= 0) {
            return false;
        }

        ArrayList<User> Users = ReadAllUsers();

        if (Users == null) {
            return false;
        }

        // Check if the new employee ID already exists
        for (int i = 0; i < Users.size(); i++) {

            User U = Users.get(i);

            if (U.getEmployeeId() == employeeId
                    && U.getUserId() != getUserId()) {

                return false;
            }
        }

        // Find the employee and update the ID
        for (int i = 0; i < Users.size(); i++) {

            User U = Users.get(i);

            if (U.getUserId() == getUserId()
                    && U.getEmployeeId() > 0) {

                Employee MyEmployee = (Employee) U;

                int OldId = this.employeeId;

                MyEmployee.setEmployeeId(employeeId);

                if (MyFileManager.saveListToBinaryFile(
                        FilePath, Users)) {

                    this.employeeId = employeeId;
                    return true;
                }

                this.employeeId = OldId;
                return false;
            }
        }

        return false;
    }
}
