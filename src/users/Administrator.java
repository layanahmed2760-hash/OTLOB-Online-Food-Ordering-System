/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package users;

import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author judy
 */

public class Administrator extends Employee {

    public Administrator() {
        super(0, "", "", "", "", 0);
    }

    public Administrator(int userId, String fullName, String email,
            String phoneNumber, String password, int employeeId) {

        super(userId, fullName, email, phoneNumber, password, employeeId);
    }

    @Override
    public String getRole() {
        return "ADMINISTRATOR";
    }

    // View all users
    public Object[] viewUsers() {

        ArrayList<User> AllUsers = ReadAllUsers();

        if (AllUsers == null) {
            return new Object[0];
        }

        return AllUsers.toArray();
    }

    // CREATE HASHMAP OF EMPLOYEES
    public HashMap<Integer, Employee> CreateEmployeeMap() {

        HashMap<Integer, Employee> EmployeesMap = new HashMap<>();

        Object[] Employees = ReadEmployees();

        if (Employees == null) {
            return EmployeesMap;
        }

        for (int i = 0; i < Employees.length; i++) {

            Employee E = (Employee) Employees[i];

            EmployeesMap.put(E.getEmployeeId(), E);
        }

        return EmployeesMap;
    }
}