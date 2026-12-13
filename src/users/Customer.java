/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package users;

import java.util.ArrayList;
import orders.ShoppingCart;
import orders.Order;
import orders.OrderItem;
import Restaurant.FoodItem;

/**
 *
 * @author judy
 */

public class Customer extends User {

    public Customer() {
        super();
    }

    public Customer(int userId, String fullName, String email,
            String phoneNumber, String password) {

        super(userId, fullName, email, phoneNumber, password);
    }

    @Override
    public String getRole() {
        return "CUSTOMER";
    }

    // Read all customers
    public Object[] ReadCustomers() {

        ArrayList<User> AllUsers = ReadAllUsers();
        ArrayList<Customer> Customers = new ArrayList<>();

        if (AllUsers == null) {
            return new Object[0];
        }

        for (int i = 0; i < AllUsers.size(); i++) {

            User MyUser = AllUsers.get(i);

            if (MyUser.getRole().equalsIgnoreCase("CUSTOMER")) {
                Customers.add((Customer) MyUser);
            }
        }

        return Customers.toArray();
    }

    // Save the customer's cart
    public boolean saveCart(ShoppingCart cart) {

        if (cart == null) {
            return false;
        }

        return cart.saveCart();
    }

    // Restore the customer's cart
    public boolean restoreCart(ShoppingCart cart) {

        if (cart == null) {
            return false;
        }

        return cart.restoreCart();
    }

    // Cancel an order using its ID
    public boolean cancelOrder(int orderId, ArrayList<Order> orders) {

        if (orders == null || orderId <= 0) {
            return false;
        }

        for (int i = 0; i < orders.size(); i++) {

            Order MyOrder = orders.get(i);

            if (MyOrder != null &&
                    MyOrder.getOrderId() == orderId) {

                if (MyOrder.cancelOrder()) {
                    return MyOrder.saveOrder();
                }

                return false;
            }
        }

        return false;
    }

    // Create an order using the customer's cart
    public Order placeOrder(ShoppingCart cart, int orderId,
            String orderDate, Address address) {

        if (cart == null || address == null
                || !address.validateAddress()
                || orderId <= 0 || orderDate == null
                || orderDate.isEmpty() || cart.getItemCount() == 0) {

            return null;
        }

        Order MyOrder = new Order(orderId, orderDate, "Pending");

        for (int i = 0; i < cart.getItemCount(); i++) {

            FoodItem MyItem = cart.getItem(i);

            if (MyItem == null || !MyItem.isAvailable()) {
                return null;
            }

            int Quantity = cart.getQuantity(i);

            if (Quantity <= 0 || MyItem.getPrice() <= 0) {
                return null;
            }

            OrderItem MyOrderItem = new OrderItem(
                    Quantity, MyItem.getPrice());

            if (!MyOrder.addOrderItem(
                    MyOrderItem, MyItem.getItemId())) {

                return null;
            }
        }

        if (MyOrder.confirmOrder() && MyOrder.saveOrder()) {

            cart.clearCart();
            cart.saveCart();

            return MyOrder;
        }

        return null;
    }
}
