
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package users;

import Restaurant.FoodItem;
import Restaurant.Menu;
import java.util.ArrayList;

public class RestaurantManager extends Employee {

    public RestaurantManager() {
        super(0, "", "", "", "", 0);
    }

    public RestaurantManager(int userId, String fullName,
            String email, String phoneNumber, String password,
            int employeeId) {

        super(userId, fullName, email, phoneNumber,
                password, employeeId);
    }

    @Override
    public String getRole() {
        return "RESTAURANT_MANAGER";
    }

    // Add a Food Item to a Specific Menu
    public boolean addFoodItem(FoodItem item, int menuId) {

        if (item == null || item.getItemId() <= 0
                || item.getItemName() == null
                || item.getItemName().isEmpty()
                || item.getDescription() == null
                || item.getPrice() <= 0) {

            return false;
        }

        ArrayList<Object> Menus = new Menu().Read();

        // Check if the item ID already exists
        for (int i = 0; i < Menus.size(); i++) {

            Menu CurrentMenu = (Menu) Menus.get(i);

            if (CurrentMenu.findItem(item.getItemId()) != null) {
                return false;
            }
        }

        // Find the menu where the item should be added
        for (int i = 0; i < Menus.size(); i++) {

            Menu CurrentMenu = (Menu) Menus.get(i);

            if (CurrentMenu.getMenuId() == menuId) {

                if (CurrentMenu.addItem(item)) {
                    return CurrentMenu.Update();
                }

                return false;
            }
        }

        return false;
    }

    // Update an Existing Food Item
    public boolean updateFoodItem(FoodItem item) {

        if (item == null || item.getItemId() <= 0
                || item.getItemName() == null
                || item.getItemName().trim().isEmpty()
                || item.getDescription() == null
                || item.getPrice() <= 0) {

            return false;
        }

        ArrayList<Object> Menus = new Menu().Read();

        for (int i = 0; i < Menus.size(); i++) {

            Menu CurrentMenu = (Menu) Menus.get(i);

            FoodItem MyItem = CurrentMenu.findItem(item.getItemId());

            if (MyItem != null) {

                // Keep the original values in case saving fails
                String OldName = MyItem.getItemName();
                String OldDescription = MyItem.getDescription();
                double OldPrice = MyItem.getPrice();
                boolean OldAvailability = MyItem.isAvailable();

                // Update the item information
                MyItem.setItemName(item.getItemName());
                MyItem.setDescription(item.getDescription());
                MyItem.setPrice(item.getPrice());
                MyItem.setAvailable(item.isAvailable());

                if (CurrentMenu.Update()) {
                    return true;
                }

                // Restore the original information
                MyItem.setItemName(OldName);
                MyItem.setDescription(OldDescription);
                MyItem.setPrice(OldPrice);
                MyItem.setAvailable(OldAvailability);

                return false;
            }
        }

        return false;
    }

    // Remove a Food Item
    public boolean removeFoodItem(int itemId) {

        if (itemId <= 0) {
            return false;
        }

        ArrayList<Object> Menus = new Menu().Read();

        for (int i = 0; i < Menus.size(); i++) {

            Menu CurrentMenu = (Menu) Menus.get(i);

            FoodItem MyItem = CurrentMenu.findItem(itemId);

            if (MyItem != null) {

                if (CurrentMenu.removeItem(itemId)) {
                    return CurrentMenu.Update();
                }

                return false;
            }
        }

        return false;
    }

    // Update Food Item Availability
    public boolean updateAvailability(int itemId, boolean available) {

        if (itemId <= 0) {
            return false;
        }

        ArrayList<Object> Menus = new Menu().Read();

        for (int i = 0; i < Menus.size(); i++) {

            Menu CurrentMenu = (Menu) Menus.get(i);

            FoodItem MyItem = CurrentMenu.findItem(itemId);

            if (MyItem != null) {

                boolean OldAvailability = MyItem.isAvailable();

                MyItem.setAvailable(available);

                if (CurrentMenu.Update()) {
                    return true;
                }

                MyItem.setAvailable(OldAvailability);

                return false;
            }
        }

        return false;
    }
}
