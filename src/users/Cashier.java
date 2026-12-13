/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package users;

import Payments.Payment;
import Payments.Invoice;
import java.util.ArrayList;

/**
 *
 * @author judy
 */

public class Cashier extends Employee {

    // Default constructor
    public Cashier() {
        super(0, "", "", "", "", 0);
    }

    // Parameterized constructor
    public Cashier(int userId, String fullName, String email,
            String phoneNumber, String password, int employeeId) {

        super(userId, fullName, email, phoneNumber, password, employeeId);
    }

    @Override
    public String getRole() {
        return "CASHIER";
    }

    // READ ALL CASHIERS
    public Object[] ReadCashiers() {

        ArrayList<User> AllUsers = ReadAllUsers();
        ArrayList<Cashier> Cashiers = new ArrayList<>();

        if (AllUsers == null) {
            return new Object[0];
        }

        for (int i = 0; i < AllUsers.size(); i++) {

            User MyUser = AllUsers.get(i);

            if (MyUser.getRole().equalsIgnoreCase("CASHIER")) {
                Cashiers.add((Cashier) MyUser);
            }
        }

        return Cashiers.toArray();
    }

    // CONFIRM PAYMENT
    public boolean confirmPayment(Payment MyPayment, String paymentMethod) {

        if (MyPayment == null || paymentMethod == null) {
            return false;
        }

        if (!paymentMethod.equalsIgnoreCase("CASH")
                && !paymentMethod.equalsIgnoreCase("VISA")) {
            return false;
        }

        if (MyPayment.getPaymentId() <= 0
                || MyPayment.getOrderId() <= 0
                || MyPayment.getAmount() <= 0) {
            return false;
        }

        if (!MyPayment.processPayment()) {
            return false;
        }

        return MyPayment.CreatePayment(
                MyPayment.getPaymentId(),
                MyPayment.getOrderId(),
                MyPayment.getPaymentStatus(),
                MyPayment.getAmount()
        );
    }

    // ISSUE INVOICE
    public Invoice issueInvoice(Invoice invoice) {

        if (invoice == null) {
            return null;
        }

        invoice.generateInvoice();

        return invoice;
    }
}
