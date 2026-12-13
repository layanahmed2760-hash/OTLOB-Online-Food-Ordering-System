
package Restaurant;

import java.io.Serializable;

public class FoodItem implements Serializable {

    // Attributes

    private int itemId;
    private String itemName;
    private String description;
    private double price;
    private boolean available;

    private String ErrorMessage = "";

    // Default Constructor

    public FoodItem() {
        itemId = 0;
        itemName = "";
        description = "";
        price = 0.0;
        available = true;
    }

    // Parameterized Constructor

    public FoodItem(int itemId, String itemName,
            String description, double price, boolean available) {

        setItemId(itemId);
        setItemName(itemName);
        setDescription(description);
        setPrice(price);
        setAvailable(available);
    }

    // Getters and Setters

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        if (itemId > 0) {
            this.itemId = itemId;
        }
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        if (itemName != null && itemName.trim().length() > 0) {
            this.itemName = itemName;
        }
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description != null) {
            this.description = description;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getErrorMessage() {
        return ErrorMessage;
    }

    // Calculate Price

    public double calculatePrice() {
        return price;
    }

    // Mark Available

    public void markAvailable() {
        available = true;
    }

    // Mark Unavailable

    public void markUnavailable() {
        available = false;
    }

    // Get Item Type

    public String getItemType() {
        return "FoodItem";
    }
}
