/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hP
 */
package food;

public class Beverage extends FoodItem {

    private String beverageType;
    private boolean cold;

    public Beverage() {
        super();
        beverageType = "";
        cold = true;
    }

    public Beverage(int itemId, String itemName, String description,
            double price, boolean available,
            String beverageType, boolean cold) {

        super(itemId, itemName, description, price, available);

        this.beverageType = beverageType;
        this.cold = cold;
    }

    public String getBeverageType() {
        return beverageType;
    }

    public void setBeverageType(String beverageType) {
        this.beverageType = beverageType;
    }

    public boolean isCold() {
        return cold;
    }

    public void setCold(boolean cold) {
        this.cold = cold;
    }

    @Override
    public String getItemType() {
        return "Beverage";
    }
}