/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Restaurant;

/**
 *
 * @author laila
 */

public class Beverage extends FoodItem {

    // Attributes
    private String beverageType;
    private boolean isCold;

    // Default Constructor
    public Beverage() {
        super();
        beverageType = "";
        isCold = true;
    }

    // Parameterized Constructor
    public Beverage(int itemId, String itemName,
                    String description, double price,
                    boolean available, String beverageType,
                    boolean isCold) {

        super(itemId, itemName, description, price, available);

        this.beverageType = beverageType;
        this.isCold = isCold;
    }

    // Getters and Setters
    public String getBeverageType() {
        return beverageType;
    }

    public void setBeverageType(String beverageType) {
        this.beverageType = beverageType;
    }

    public boolean isCold() {
        return isCold;
    }

    public void setCold(boolean cold) {
        isCold = cold;
    }

    // Get Item Type
    @Override
    public String getItemType() {
        return "Beverage";
    }
}


