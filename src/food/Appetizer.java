/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hP
 */

package food;

public class Appetizer extends FoodItem {

    private String appetizerType;
    private String servingStyle;

    public Appetizer() {
        super();
        appetizerType = "";
        servingStyle = "";
    }

    public Appetizer(int itemId, String itemName, String description,
            double price, boolean available,
            String appetizerType, String servingStyle) {

        super(itemId, itemName, description, price, available);

        this.appetizerType = appetizerType;
        this.servingStyle = servingStyle;
    }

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

    @Override
    public String getItemType() {
        return "Appetizer";
    }
}