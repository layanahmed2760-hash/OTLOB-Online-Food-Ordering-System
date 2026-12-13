/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;


import java.util.ArrayList;
import Restaurant.FoodItem;

public interface MenuOperations {

    public ArrayList<FoodItem> displayMenu();

    public boolean addItem(FoodItem item);

    public boolean removeItem(int itemId);
}
