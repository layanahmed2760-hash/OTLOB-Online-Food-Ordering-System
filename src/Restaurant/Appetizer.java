/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Restaurant;

/**
 *
 * @author laila
 */

public class Appetizer extends FoodItem {

    // Attributes
    private String appetizerType;
    private String servingStyle;

    // Default Constructor
    public Appetizer() {
        super();
        appetizerType = "";
        servingStyle = "";
    }

    // Parameterized Constructor
    public Appetizer(int itemId, String itemName,
                     String description, double price,
                     boolean available, String appetizerType,
                     String servingStyle) {

        super(itemId, itemName, description, price, available);

        this.appetizerType = appetizerType;
        this.servingStyle = servingStyle;
    }

    // Getters and Setters
    public String getAppetizerType() {
        return appetizerType;
    }

    public void setAppetizerType(String appetizerType) {
        this.appetizerType = appetizerType;
    }

    public String getServingStyle() {
        return servingStyle;
    }

    public void setServingStyle(String servingStyle) {
        this.servingStyle = servingStyle;
    }

    // Get Item Type
    @Override
    public String getItemType() {
        return "Appetizer";
    }
}

