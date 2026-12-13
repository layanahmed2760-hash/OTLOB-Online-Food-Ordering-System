/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Restaurant;



import Interfaces.CRUDoperations;
import Interfaces.MenuOperations;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu implements CRUDoperations, MenuOperations, Serializable {

    private int menuId;
    private int restaurantId;
    private String menuName;
    private String menuType;
    private String startTime;
    private String endTime;
    private boolean active;

    private ArrayList<FoodItem> foodItems;

    private String ErrorMessage = "";

    private String FilePath = "src/TextFiles/menus.dat";
    private String OldFilePath = "src/TextFiles/menus.txt";

    // Default Constructor

    public Menu() {

        menuId = 0;
        restaurantId = 0;
        menuName = "";
        menuType = "Menu";
        startTime = "00:00";
        endTime = "23:59";
        active = true;

        foodItems = new ArrayList<FoodItem>();
    }

    // Constructor Without Restaurant ID

    public Menu(int menuId, String menuName,
            String startTime, String endTime, boolean active) {

        setMenuId(menuId);
        setRestaurantId(0);
        setMenuName(menuName);
        setMenuType("Menu");
        setStartTime(startTime);
        setEndTime(endTime);
        setActive(active);

        foodItems = new ArrayList<FoodItem>();
    }

    // Constructor With Restaurant ID

    public Menu(int menuId, int restaurantId, String menuName,
            String startTime, String endTime, boolean active) {

        setMenuId(menuId);
        setRestaurantId(restaurantId);
        setMenuName(menuName);
        setMenuType("Menu");
        setStartTime(startTime);
        setEndTime(endTime);
        setActive(active);

        foodItems = new ArrayList<FoodItem>();
    }

    // Getters and Setters

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        if (menuId > 0) {
            this.menuId = menuId;
        }
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        if (restaurantId >= 0) {
            this.restaurantId = restaurantId;
        }
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        if (menuName != null && menuName.trim().length() > 0) {
            this.menuName = menuName;
        }
    }

    public String getMenuType() {
        return menuType;
    }

    public void setMenuType(String menuType) {
        if (menuType != null && menuType.trim().length() > 0) {
            this.menuType = menuType;
        }
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        if (startTime != null && startTime.trim().length() > 0) {
            this.startTime = startTime;
        }
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        if (endTime != null && endTime.trim().length() > 0) {
            this.endTime = endTime;
        }
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getErrorMessage() {
        return ErrorMessage;
    }

    // Display Food Items Inside This Menu

    @Override
    public ArrayList<FoodItem> displayMenu() {
        return foodItems;
    }

    // Add Food Item

    @Override
    public boolean addItem(FoodItem item) {

        if (item == null) {
            return false;
        }

        foodItems.add(item);

        return true;
    }

    // Remove Food Item

    @Override
    public boolean removeItem(int itemId) {

        for (int i = 0; i < foodItems.size(); i++) {

            if (foodItems.get(i).getItemId() == itemId) {

                foodItems.remove(i);

                return true;
            }
        }

        return false;
    }

    // Find Food Item

    public FoodItem findItem(int itemId) {

        for (int i = 0; i < foodItems.size(); i++) {

            if (foodItems.get(i).getItemId() == itemId) {
                return foodItems.get(i);
            }
        }

        return null;
    }

    // Check If Restaurant Exists

    private boolean restaurantExists(int id) {

        Restaurant restaurantReader = new Restaurant();

        ArrayList<Object> restaurants = restaurantReader.Read();

        for (int i = 0; i < restaurants.size(); i++) {

            Restaurant oneRestaurant = (Restaurant) restaurants.get(i);

            if (oneRestaurant.getRestaurantId() == id) {
                return true;
            }
        }

        return false;
    }

    // CREATE

    @Override
    public boolean Create() {

        if (menuId <= 0 || restaurantId <= 0
                || menuName == null || menuName.trim().length() == 0) {

            ErrorMessage = "Invalid menu information.";
            return false;
        }

        // Check if the restaurant exists

        if (!restaurantExists(restaurantId)) {

            ErrorMessage = "Restaurant does not exist.";
            return false;
        }

        ArrayList<Menu> menus = readMenus();

        // Check if Menu ID already exists

        for (int i = 0; i < menus.size(); i++) {

            if (menus.get(i).getMenuId() == menuId) {

                ErrorMessage = "Menu ID already exists.";
                return false;
            }
        }

        menus.add(this);

        return saveAllMenus(menus);
    }

    // READ

    @Override
    public ArrayList<Object> Read() {

        ArrayList<Menu> menus = readMenus();

        ArrayList<Object> result = new ArrayList<Object>();

        for (int i = 0; i < menus.size(); i++) {
            result.add(menus.get(i));
        }

        return result;
    }

    // Read Binary File

    private ArrayList<Menu> readMenus() {

        ArrayList<Menu> menus = new ArrayList<Menu>();

        try {

            File binaryFile = new File(FilePath);

            if (binaryFile.exists()) {

                ObjectInputStream input = new ObjectInputStream(
                        new FileInputStream(binaryFile));

                menus = (ArrayList<Menu>) input.readObject();

                input.close();

            } else {

                menus = readOldTextMenus();

                if (menus.size() > 0) {
                    saveAllMenus(menus);
                }
            }

        } catch (Exception e) {

            ErrorMessage = "Error reading menus: " + e.getMessage();
        }

        return menus;
    }

    // Read Old Text File

    private ArrayList<Menu> readOldTextMenus() {

        ArrayList<Menu> menus = new ArrayList<Menu>();

        Menu currentMenu = null;

        try {

            File oldFile = new File(OldFilePath);

            if (!oldFile.exists()) {
                return menus;
            }

            Scanner input = new Scanner(oldFile);

            while (input.hasNextLine()) {

                String line = input.nextLine();

                if (line.trim().length() == 0) {
                    continue;
                }

                ArrayList<String> data = Tokenizer(line, '~');

                // Read Menu Information

                if (data.get(0) != null && data.get(0).equals("MENU")) {

                    if (data.get(1).equals("BreakfastMenu")) {

                        currentMenu = new BreakfastMenu();

                    } else if (data.get(1).equals("LunchMenu")) {

                        currentMenu = new LunchMenu();

                    } else if (data.get(1).equals("DinnerMenu")) {

                        currentMenu = new DinnerMenu();

                    } else {

                        currentMenu = new Menu();
                    }

                    currentMenu.setMenuType(data.get(1));

                    currentMenu.setMenuId(Integer.parseInt(data.get(2)));

                    if (data.get(7) != null) {

                        currentMenu.setRestaurantId(
                                Integer.parseInt(data.get(3)));

                        currentMenu.setMenuName(data.get(4));
                        currentMenu.setStartTime(data.get(5));
                        currentMenu.setEndTime(data.get(6));

                        currentMenu.setActive(
                                Boolean.parseBoolean(data.get(7)));

                    } else {

                        currentMenu.setRestaurantId(0);

                        currentMenu.setMenuName(data.get(3));
                        currentMenu.setStartTime(data.get(4));
                        currentMenu.setEndTime(data.get(5));

                        currentMenu.setActive(
                                Boolean.parseBoolean(data.get(6)));
                    }

                    menus.add(currentMenu);
                }

                // Read Food Item Information

                else if (data.get(0) != null
                        && data.get(0).equals("ITEM")
                        && currentMenu != null) {

                    FoodItem item;

                    if (data.get(1).equals("Appetizer")) {

                        item = new Appetizer(
                                Integer.parseInt(data.get(2)),
                                data.get(3),
                                data.get(4),
                                Double.parseDouble(data.get(5)),
                                Boolean.parseBoolean(data.get(6)),
                                data.get(7),
                                data.get(8)
                        );

                    } else if (data.get(1).equals("MainCourse")) {

                        item = new MainCourse(
                                Integer.parseInt(data.get(2)),
                                data.get(3),
                                data.get(4),
                                Double.parseDouble(data.get(5)),
                                Boolean.parseBoolean(data.get(6)),
                                data.get(7),
                                Boolean.parseBoolean(data.get(8))
                        );

                    } else if (data.get(1).equals("Dessert")) {

                        item = new Dessert(
                                Integer.parseInt(data.get(2)),
                                data.get(3),
                                data.get(4),
                                Double.parseDouble(data.get(5)),
                                Boolean.parseBoolean(data.get(6)),
                                data.get(7),
                                Boolean.parseBoolean(data.get(8)),
                                Boolean.parseBoolean(data.get(9))
                        );

                    } else if (data.get(1).equals("Beverage")) {

                        item = new Beverage(
                                Integer.parseInt(data.get(2)),
                                data.get(3),
                                data.get(4),
                                Double.parseDouble(data.get(5)),
                                Boolean.parseBoolean(data.get(6)),
                                data.get(7),
                                Boolean.parseBoolean(data.get(8))
                        );

                    } else {

                        item = new FoodItem(
                                Integer.parseInt(data.get(2)),
                                data.get(3),
                                data.get(4),
                                Double.parseDouble(data.get(5)),
                                Boolean.parseBoolean(data.get(6))
                        );
                    }

                    currentMenu.addItem(item);
                }

                // End of Current Menu

                else if (data.get(0) != null
                        && data.get(0).equals("ENDMENU")) {

                    currentMenu = null;
                }
            }

            input.close();

        } catch (Exception e) {

            ErrorMessage = "Error converting old menu file: "
                    + e.getMessage();
        }

        return menus;
    }

    // UPDATE

    @Override
    public boolean Update() {

        if (menuId <= 0 || restaurantId <= 0
                || menuName == null || menuName.trim().length() == 0) {

            ErrorMessage = "Invalid menu information.";
            return false;
        }

        // Check if the restaurant exists

        if (!restaurantExists(restaurantId)) {

            ErrorMessage = "Restaurant does not exist.";
            return false;
        }

        ArrayList<Menu> menus = readMenus();

        boolean found = false;

        for (int i = 0; i < menus.size(); i++) {

            if (menus.get(i).getMenuId() == menuId) {

                menus.set(i, this);

                found = true;

                break;
            }
        }

        if (!found) {

            ErrorMessage = "Menu not found.";
            return false;
        }

        return saveAllMenus(menus);
    }

    // DELETE

    @Override
    public boolean Delete(int id) {

        ArrayList<Menu> menus = readMenus();

        boolean found = false;

        for (int i = 0; i < menus.size(); i++) {

            if (menus.get(i).getMenuId() == id) {

                menus.remove(i);

                found = true;

                break;
            }
        }

        if (!found) {

            ErrorMessage = "Menu not found.";
            return false;
        }

        return saveAllMenus(menus);
    }

    // TOKENIZER

    private ArrayList<String> Tokenizer(String line, char separator) {

        ArrayList<String> result = new ArrayList<String>();

        String word = "";

        for (int i = 0; i < line.length(); i++) {

            if (line.charAt(i) != separator) {

                word = word + line.charAt(i);

            } else {

                result.add(word);

                word = "";
            }
        }

        result.add(word);

        while (result.size() < 20) {
            result.add(null);
        }

        return result;
    }

    // SAVE MENUS

    private boolean saveAllMenus(ArrayList<Menu> menus) {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(FilePath));

            output.writeObject(menus);

            output.close();

            return true;

        } catch (Exception e) {

            ErrorMessage = "Error saving menus: " + e.getMessage();

            return false;
        }
    }
}

