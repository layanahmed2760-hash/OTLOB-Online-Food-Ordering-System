/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Payments;

/**
 *
 * @author judy
 */
public class VisaPayment extends Payment implements Payable {

    private String maskedCardNumber;

    public VisaPayment(String maskedCardNumber) {
        super();
        this.maskedCardNumber = maskedCardNumber;
    }

    public boolean validateCardDetails() {

        return maskedCardNumber != null
                && !maskedCardNumber.isEmpty();
    }

    @Override
    public boolean processPayment() {

        if (validateCardDetails()) {
            return super.processPayment();
        }

        return false;
    }

    @Override
    public boolean processPayment(double amount) {

        setAmount(amount);
        return processPayment();
    }
}