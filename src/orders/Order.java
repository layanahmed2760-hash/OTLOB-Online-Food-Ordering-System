package orders;

import java.util.ArrayList;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import storage.DataValidator;
import users.Address;
import storage.ErrorHandler;

public class Order implements Serializable {

    private static final long serialVersionUID = 3185324219818280461L;

    private Address deliveryAddress;
    private int orderId;
    private String orderDate;
    private String orderStatus;
    private double totalAmount;

    private ArrayList<OrderItem> orderItems;
    private ArrayList<Integer> foodItemIds;

    private String FilePath = "src/TextFiles/orders.dat";

    public Order() {
        orderItems = new ArrayList<OrderItem>();
        foodItemIds = new ArrayList<Integer>();
        totalAmount = 0;
        orderStatus = "Pending";
    }

    public Order(int orderId, String orderDate, String orderStatus) {

        this.orderId = orderId;
        this.orderDate = orderDate;
        this.orderStatus = orderStatus;

        orderItems = new ArrayList<OrderItem>();
        foodItemIds = new ArrayList<Integer>();
        totalAmount = 0;
    }

    public Address getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(Address deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public ArrayList<OrderItem> getOrderItems() {
        return orderItems;
    }

    public ArrayList<Integer> getFoodItemIds() {
        return foodItemIds;
    }

    public int getItemCount() {
        return orderItems.size();
    }

    public boolean addOrderItem(OrderItem item, int foodItemId) {

        if (item == null || item.getQuantity() <= 0
                || item.getUnitPrice() <= 0) {

            ErrorHandler.inputError();
            return false;
        }

        orderItems.add(item);
        foodItemIds.add(foodItemId);

        calculateTotal();

        return true;
    }

    public double calculateTotal() {

        totalAmount = 0;

        for (int i = 0; i < orderItems.size(); i++) {

            totalAmount += orderItems.get(i).calculateLineTotal();
        }

        return totalAmount;
    }

    public boolean confirmOrder() {

        if (!DataValidator.isValidID(orderId)
                || !DataValidator.isNotEmpty(orderDate)
                || orderItems.size() == 0) {

            ErrorHandler.inputError();
            return false;
        }

        orderStatus = "Confirmed";
        calculateTotal();

        return true;
    }

    public boolean cancelOrder() {

        if (orderStatus.equals("Cancelled")) {

            ErrorHandler.operationError();
            return false;
        }

        orderStatus = "Cancelled";

        return true;
    }

    public static ArrayList<Order> readAllOrders() {

        ArrayList<Order> orders = new ArrayList<Order>();

        try {

            File binaryFile = new File("src/TextFiles/orders.dat");

            if (binaryFile.exists()) {

                ObjectInputStream input = new ObjectInputStream(
                        new FileInputStream(binaryFile));

                orders = (ArrayList<Order>) input.readObject();

                input.close();
            }

        } catch (Exception e) {

            ErrorHandler.fileError();
        }

        return orders;
    }

    private boolean saveAllOrders(ArrayList<Order> orders) {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(FilePath));

            output.writeObject(orders);

            output.close();

            return true;

        } catch (Exception e) {

            ErrorHandler.fileError();

            return false;
        }
    }

    public boolean saveOrder() {

        if (!DataValidator.isValidID(orderId)) {

            ErrorHandler.inputError();
            return false;
        }

        calculateTotal();

        ArrayList<Order> orders = readAllOrders();

        boolean found = false;

        for (int i = 0; i < orders.size(); i++) {

            if (orders.get(i).getOrderId() == orderId) {

                orders.set(i, this);
                found = true;
                break;
            }
        }

        if (!found) {

            orders.add(this);
        }

        return saveAllOrders(orders);
    }
}