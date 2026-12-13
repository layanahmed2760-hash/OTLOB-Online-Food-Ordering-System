/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hP
 */
package food;

public class Dessert extends FoodItem {

    private String dessertType;
    private boolean containsSugar;
    private boolean containsNuts;

    public Dessert() {
        super();
        dessertType = "";
        containsSugar = true;
        containsNuts = false;
    }

    public Dessert(int itemId, String itemName, String description,
            double price, boolean available,
            String dessertType, boolean containsSugar,
            boolean containsNuts) {

        super(itemId, itemName, description, price, available);

        this.dessertType = dessertType;
        this.containsSugar = containsSugar;
        this.containsNuts = containsNuts;
    }

    public String getDessertType() {
        return dessertType;
    }

    public void setDessertType(String dessertType) {
        this.dessertType = dessertType;
    }

    public boolean isContainsSugar() {
        return containsSugar;
    }

    public void setContainsSugar(boolean containsSugar) {
        this.containsSugar = containsSugar;
    }

    public boolean isContainsNuts() {
        return containsNuts;
    }

    public void setContainsNuts(boolean containsNuts) {
        this.containsNuts = containsNuts;
    }

    @Override
    public String getItemType() {
        return "Dessert";
    }
}
