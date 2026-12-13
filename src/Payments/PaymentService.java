/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Payments;

/**
 *
 * @author judy
 */

public class PaymentService {

    private CashPayment MyCashPayment;
    private VisaPayment MyVisaPayment;

    public PaymentService(CashPayment MyCashPayment,
                          VisaPayment MyVisaPayment) {

        this.MyCashPayment = MyCashPayment;
        this.MyVisaPayment = MyVisaPayment;
    }

    public boolean processCash(double amount) {

        if (MyCashPayment != null) {
            return MyCashPayment.processPayment(amount);
        }

        return false;
    }

    public boolean processVisa(double amount) {

        if (MyVisaPayment != null) {
            return MyVisaPayment.processPayment(amount);
        }

        return false;
    }
    public OrderTracker startOrderTracking(int OrderID) {

    OrderTracker Task = new OrderTracker(OrderID);

    Thread MyThread = new Thread(Task);

    MyThread.start();

    return Task;
}
}