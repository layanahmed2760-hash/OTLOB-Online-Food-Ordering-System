/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Payments;

/**
 *
 * @author judy
 */
public class CashPayment extends Payment implements Payable {

    private double cashReceived;

    public CashPayment(double cashReceived, double amount) {
        super();
        this.cashReceived = cashReceived;
        setAmount(amount);
    }

    public double calculateChange() {
        return cashReceived - getAmount();
    }

    @Override
    public boolean processPayment() {

        if (cashReceived >= getAmount()) {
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