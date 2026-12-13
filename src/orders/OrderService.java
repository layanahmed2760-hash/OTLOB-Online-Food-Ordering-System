
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package orders;

import java.util.ArrayList;
import storage.ErrorHandler;

public class OrderService {

    private Order order;
    private ArrayList<Order> orders;

    // Default Constructor
    public OrderService() {
        order = null;
        orders = Order.readAllOrders();
    }

    // Parameterized Constructor
    public OrderService(Order order) {

        orders = Order.readAllOrders();
        this.order = order;

        if (order != null) {
            orders.add(order);
        }
    }

    // Set Current Order
    public void setOrder(Order order) {

        this.order = order;

        if (order != null) {

            boolean found = false;

            for (int i = 0; i < orders.size(); i++) {

                if (orders.get(i).getOrderId() == order.getOrderId()) {
                    orders.set(i, order);
                    found = true;
                    break;
                }
            }

            if (!found) {
                orders.add(order);
            }
        }
    }

    // Get All Orders
    public ArrayList<Order> getOrders() {
        return orders;
    }

    // Find Order By ID
    public Order findOrder(int orderId) {

        for (int i = 0; i < orders.size(); i++) {

            if (orders.get(i).getOrderId() == orderId) {
                return orders.get(i);
            }
        }

        return null;
    }

    // Place Order
    public boolean placeOrder() {

        if (order == null) {
            ErrorHandler.operationError();
            return false;
        }

        if (!order.confirmOrder()) {
            return false;
        }

        return order.saveOrder();
    }

    // Track Current Order
    public String trackOrder() {

        if (order == null) {
            return "No order found.";
        }

        return order.getOrderStatus();
    }

    // Track Order By ID
    public String trackOrder(int orderId) {

        Order foundOrder = findOrder(orderId);

        if (foundOrder == null) {
            return "No order found.";
        }

        return foundOrder.getOrderStatus();
    }

    // Cancel Current Order
    public boolean cancelOrder() {

        if (order == null) {
            ErrorHandler.operationError();
            return false;
        }

        if (!order.cancelOrder()) {
            return false;
        }

        return order.saveOrder();
    }

    // Cancel Order By ID
    public boolean cancelOrder(int orderId) {

        Order foundOrder = findOrder(orderId);

        if (foundOrder == null) {
            ErrorHandler.operationError();
            return false;
        }

        if (!foundOrder.cancelOrder()) {
            return false;
        }

        return foundOrder.saveOrder();
    }
}
