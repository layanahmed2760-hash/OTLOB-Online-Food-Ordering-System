/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Restaurant;

/**
 *
 * @author laila
 */

public class MainCourse extends FoodItem {

    // Attributes
    private String cuisineType;
    private boolean isVegetarian;

    // Default Constructor
    public MainCourse() {
        super();
        cuisineType = "";
        isVegetarian = false;
    }

    // Parameterized Constructor
    public MainCourse(int itemId, String itemName,
                      String description, double price,
                      boolean available, String cuisineType,
                      boolean isVegetarian) {

        super(itemId, itemName, description, price, available);

        this.cuisineType = cuisineType;
        this.isVegetarian = isVegetarian;
    }

    // Getters and Setters
    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    public void setVegetarian(boolean vegetarian) {
        isVegetarian = vegetarian;
    }

    // Get Item Type
    @Override
    public String getItemType() {
        return "MainCourse";
    }
}



