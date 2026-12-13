/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Payments;

import java.io.Serializable;
import java.util.ArrayList;
import storage.BinaryFileManager;

public class Payment implements Serializable {

    private int paymentId;
    private double amount;
    private String paymentStatus;
    private int orderId;

    public Payment() {
    }

    public Payment(int paymentId, double amount,
                   String paymentStatus, int orderId) {

        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        this.orderId = orderId;
    }

    public boolean processPayment() {
        paymentStatus = "Paid";
        return true;
    }

    public void assignToOrder(int orderId) {
        this.orderId = orderId;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

  public boolean CreatePayment(int PaymentID, int OrderID,
                             String PaymentStatus, double Amount) {

    BinaryFileManager MyFileManager = new BinaryFileManager();

    ArrayList<Payment> MyPayments = ReadPayments();

    this.paymentId = PaymentID;
    this.orderId = OrderID;
    this.paymentStatus = PaymentStatus;
    this.amount = Amount;

    MyPayments.add(this);

    return MyFileManager.saveListToBinaryFile(
        "src/TextFiles/payments.dat",
        MyPayments
    );
}

    public ArrayList<Payment> ReadPayments() {

        BinaryFileManager MyFileManager = new BinaryFileManager();

        ArrayList<Payment> MyPayments =
            (ArrayList<Payment>) MyFileManager.readListFromBinaryFile(
                "src/TextFiles/payments.dat"
            );

        return MyPayments;
    }
}