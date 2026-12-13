/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Payments;

/**
 *
 * @author judy
 */
public class OrderTracker implements Runnable{
private int orderId;
private String orderStatus;
public int getOrderId() {
    return orderId;
}

public String getOrderStatus() {
    return orderStatus;
}
    public OrderTracker(int orderId) {
    this.orderId = orderId;
    this.orderStatus = "Order confirmed";
}
 @Override
public void run() {

    String[] Statuses = {
        "Preparing order",
        "Out for delivery",
        "Delivered"
    };

    for (int i = 0; i < Statuses.length; i++) {

        orderStatus = Statuses[i];

        if (i < Statuses.length - 1) {
            try {
                Thread.sleep(60000);
            } catch (InterruptedException ex) {
                return;
            }
        }
    }
}   
}
