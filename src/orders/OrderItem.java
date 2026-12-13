/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package orders;
import java.io.Serializable;

/**
 *
 * @author hP
 */


public class OrderItem implements Serializable {

    private int quantity;
    private double unitPrice;

    // Default Constructor
    public OrderItem() {
        quantity = 0;
        unitPrice = 0;
    }

    // Parameterized Constructor
    public OrderItem(int quantity, double unitPrice) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    // Getters and Setters
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    // Calculate Line Total
    public double calculateLineTotal() {
        return quantity * unitPrice;
    }
}

