/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hP
 */
package food;

public class MainCourse extends FoodItem {

    private String cuisineType;
    private boolean vegetarian;

    public MainCourse() {
        super();
        cuisineType = "";
        vegetarian = false;
    }

    public MainCourse(int itemId, String itemName, String description,
            double price, boolean available,
            String cuisineType, boolean vegetarian) {

        super(itemId, itemName, description, price, available);

        this.cuisineType = cuisineType;
        this.vegetarian = vegetarian;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public void setVegetarian(boolean vegetarian) {
        this.vegetarian = vegetarian;
    }

    @Override
    public String getItemType() {
        return "MainCourse";
    }
}
