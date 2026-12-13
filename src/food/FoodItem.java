/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package food;

/**
 *
 * @author laila
 */
public class FoodItem {
   
    // Attributes
    private int itemId;
    private String itemName;
    private String description;
    private double price;
    private boolean available;

    // Default Constructor
    public FoodItem() {
        this.itemId = 0;
        this.itemName = "";
        this.description = "";
        this.price = 0.0;
        this.available = true;
    }

    // Parameterized Constructor
    public FoodItem(int itemId, String itemName, String description, double price, boolean available) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.description = description;
        this.price = price;
        this.available = available;
    }

    // Getters and Setters
    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Calculate Price
    public double calculatePrice() {
        return price;
    }

    // Mark Item as Available
    public void markAvailable() {
        available = true;
    }

    // Mark Item as Unavailable
    public void markUnavailable() {
        available = false;
    }
    // Get Item Type
public String getItemType() {
    return "FoodItem";
}
}
