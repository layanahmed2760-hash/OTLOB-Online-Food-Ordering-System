/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ui;

import Restaurant.*;
import users.AuthenticationService;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Graphics;
import java.awt.event.*;
import java.util.ArrayList;

public class ManageFoodForm extends JFrame {

    private JPanel mainPanel;
    private JPanel restaurantPanel;
    private JPanel menuPanel;

    // Restaurant fields
    private JTextField restaurantIdField;
    private JTextField restaurantNameField;
    private JTextField locationField;
    private JTextField ratingField;
    private JTextField availabilityField;
    private JTextArea restaurantOutput;

    // Menu fields
    private JTextField menuIdField;
    private JTextField menuRestaurantIdField;
    private JTextField menuTypeField;
    private JTextField startTimeField;
    private JTextField endTimeField;
    private JTextField activeField;
    private JTextArea menuOutput;

    // Food item fields
    private JTextField itemIdField;
    private JTextField itemNameField;
    private JTextField descriptionField;
    private JTextField priceField;
    private JTextField itemAvailableField;
    private JTextField itemTypeField;
    private JTextField extra1Field;
    private JTextField extra2Field;
    private JTextField extra3Field;

    public ManageFoodForm(AuthenticationService Auth) {

        this();
        JButton backButton = new JButton("Back");
        add(backButton, BorderLayout.SOUTH);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RestaurantManagerForm Form = new RestaurantManagerForm(Auth);
                Form.setVisible(true);
                setVisible(false);
            }
        });
    }

    public ManageFoodForm() {

        setTitle("Otlob - Employee Management");
        setSize(850, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new FlowLayout());

        JButton restaurantButton = new JButton("Restaurant Management");
        JButton menuButton = new JButton("Menu and Food Management");

        navigationPanel.add(restaurantButton);
        navigationPanel.add(menuButton);

        add(navigationPanel, BorderLayout.NORTH);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        restaurantPanel = createRestaurantPanel();
        menuPanel = createMenuPanel();

        mainPanel.add(restaurantPanel, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);

        restaurantButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainPanel.removeAll();
                mainPanel.add(restaurantPanel, BorderLayout.CENTER);
                mainPanel.revalidate();
                mainPanel.repaint();
            }
        });

        menuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainPanel.removeAll();
                mainPanel.add(menuPanel, BorderLayout.CENTER);
                mainPanel.revalidate();
                mainPanel.repaint();
            }
        });
    }

    // ---------------- RESTAURANT MANAGEMENT ----------------

    private JPanel createRestaurantPanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2, 5, 5));

        restaurantIdField = new JTextField();
        restaurantNameField = new JTextField();
        locationField = new JTextField();
        ratingField = new JTextField();
        availabilityField = new JTextField();

        formPanel.add(new JLabel("Restaurant ID:"));
        formPanel.add(restaurantIdField);

        formPanel.add(new JLabel("Restaurant Name:"));
        formPanel.add(restaurantNameField);

        formPanel.add(new JLabel("Location:"));
        formPanel.add(locationField);

        formPanel.add(new JLabel("Rating (0-5):"));
        formPanel.add(ratingField);

        formPanel.add(new JLabel("Available (true/false):"));
        formPanel.add(availabilityField);

        JButton createButton = new JButton("Create Restaurant");
        JButton readButton = new JButton("Read Restaurants");
        JButton updateButton = new JButton("Update Restaurant");
        JButton deleteButton = new JButton("Delete Restaurant");

        formPanel.add(createButton);
        formPanel.add(readButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);

        restaurantOutput = new JTextArea(8, 60);
        restaurantOutput.setEditable(false);

        panel.add(new JLabel("EMPLOYEE - RESTAURANT MANAGEMENT"), BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(new JScrollPane(restaurantOutput), BorderLayout.SOUTH);

        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createRestaurant();
            }
        });

        readButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                readRestaurants();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateRestaurant();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteRestaurant();
            }
        });

        return panel;
    }

    private void createRestaurant() {

        try {
            int id = Integer.parseInt(restaurantIdField.getText());
            String name = restaurantNameField.getText();
            String location = locationField.getText();
            double rating = Double.parseDouble(ratingField.getText());
            boolean available = Boolean.parseBoolean(availabilityField.getText());

            Restaurant r = new Restaurant(id, name, location, rating, available);

            if (r.Create()) {
                JOptionPane.showMessageDialog(this, "Restaurant created successfully.");
                readRestaurants();
            } else {
                JOptionPane.showMessageDialog(this, r.getErrorMessage());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid restaurant information.");
        }
    }

    private void readRestaurants() {

        Restaurant reader = new Restaurant();
        ArrayList<Object> restaurants = reader.Read();

        restaurantOutput.setText("");

        for (int i = 0; i < restaurants.size(); i++) {

            Restaurant r = (Restaurant) restaurants.get(i);

            restaurantOutput.append(
                    "ID: " + r.getRestaurantId()
                    + " | Name: " + r.getRestaurantName()
                    + " | Location: " + r.getLocation()
                    + " | Rating: " + r.getRating()
                    + " | Available: " + r.isAvailable()
                    + "\n"
            );
        }

        if (restaurants.size() == 0) {
            restaurantOutput.setText("No restaurants found.");
        }
    }

    private void updateRestaurant() {

        try {
            int id = Integer.parseInt(restaurantIdField.getText());

            Restaurant r = findRestaurant(id);

            if (r == null) {
                JOptionPane.showMessageDialog(this, "Restaurant not found.");
                return;
            }

            r.setRestaurantName(restaurantNameField.getText());
            r.setLocation(locationField.getText());
            r.setRating(Double.parseDouble(ratingField.getText()));
            r.setAvailable(Boolean.parseBoolean(availabilityField.getText()));

            if (r.Update()) {
                JOptionPane.showMessageDialog(this, "Restaurant updated successfully.");
                readRestaurants();
            } else {
                JOptionPane.showMessageDialog(this, r.getErrorMessage());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid restaurant information.");
        }
    }

    private void deleteRestaurant() {

        try {
            int id = Integer.parseInt(restaurantIdField.getText());

            Restaurant r = new Restaurant();

            if (r.Delete(id)) {
                JOptionPane.showMessageDialog(this, "Restaurant deleted successfully.");
                readRestaurants();
            } else {
                JOptionPane.showMessageDialog(this, r.getErrorMessage());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid restaurant ID.");
        }
    }

    private Restaurant findRestaurant(int id) {

        Restaurant reader = new Restaurant();
        ArrayList<Object> restaurants = reader.Read();

        for (int i = 0; i < restaurants.size(); i++) {

            Restaurant r = (Restaurant) restaurants.get(i);

            if (r.getRestaurantId() == id) {
                return r;
            }
        }

        return null;
    }

    // ---------------- MENU AND FOOD MANAGEMENT ----------------

    private JPanel createMenuPanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 2, 5, 5));

        menuIdField = new JTextField();
        menuRestaurantIdField = new JTextField();
        menuTypeField = new JTextField();
        startTimeField = new JTextField();
        endTimeField = new JTextField();
        activeField = new JTextField();

        formPanel.add(new JLabel("Menu ID:"));
        formPanel.add(menuIdField);

        formPanel.add(new JLabel("Restaurant ID:"));
        formPanel.add(menuRestaurantIdField);

        formPanel.add(new JLabel("Menu Type (Breakfast/Lunch/Dinner):"));
        formPanel.add(menuTypeField);

        formPanel.add(new JLabel("Start Time:"));
        formPanel.add(startTimeField);

        formPanel.add(new JLabel("End Time:"));
        formPanel.add(endTimeField);

        formPanel.add(new JLabel("Active (true/false):"));
        formPanel.add(activeField);

        JButton createMenuButton = new JButton("Create Menu");
        JButton readMenuButton = new JButton("Read Menus");
        JButton updateMenuButton = new JButton("Update Menu");
        JButton deleteMenuButton = new JButton("Delete Menu");

        formPanel.add(createMenuButton);
        formPanel.add(readMenuButton);
        formPanel.add(updateMenuButton);
        formPanel.add(deleteMenuButton);

        itemIdField = new JTextField();
        itemNameField = new JTextField();
        descriptionField = new JTextField();
        priceField = new JTextField();
        itemAvailableField = new JTextField();
        itemTypeField = new JTextField();
        extra1Field = new JTextField();
        extra2Field = new JTextField();
        extra3Field = new JTextField();

        formPanel.add(new JLabel("Food Item ID:"));
        formPanel.add(itemIdField);

        formPanel.add(new JLabel("Food Item Name:"));
        formPanel.add(itemNameField);

        formPanel.add(new JLabel("Description:"));
        formPanel.add(descriptionField);

        formPanel.add(new JLabel("Price:"));
        formPanel.add(priceField);

        formPanel.add(new JLabel("Available (true/false):"));
        formPanel.add(itemAvailableField);

        formPanel.add(new JLabel("Food Type (Appetizer/Beverage/MainCourse/Dessert):"));
        formPanel.add(itemTypeField);

        formPanel.add(new JLabel("Extra 1 (type/cuisine):"));
        formPanel.add(extra1Field);

        formPanel.add(new JLabel("Extra 2 (serving style/true/false):"));
        formPanel.add(extra2Field);

        formPanel.add(new JLabel("Extra 3 (Dessert nuts true/false):"));
        formPanel.add(extra3Field);

        JButton addItemButton = new JButton("Add Food Item");
        JButton readItemsButton = new JButton("Read Food Items");
        JButton updateItemButton = new JButton("Update Food Item");
        JButton deleteItemButton = new JButton("Delete Food Item");

        // NEW STATISTICS BUTTON
        JButton statisticsButton = new JButton("Show Statistics");

        formPanel.add(addItemButton);
        formPanel.add(readItemsButton);
        formPanel.add(updateItemButton);
        formPanel.add(deleteItemButton);
        formPanel.add(statisticsButton);

        menuOutput = new JTextArea(8, 60);
        menuOutput.setEditable(false);

        panel.add(new JLabel("EMPLOYEE - MENU AND FOOD MANAGEMENT"), BorderLayout.NORTH);
        panel.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        panel.add(new JScrollPane(menuOutput), BorderLayout.SOUTH);

        createMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createMenu();
            }
        });

        readMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                readMenus();
            }
        });

        updateMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateMenu();
            }
        });

        deleteMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteMenu();
            }
        });

        addItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addFoodItem();
            }
        });

        readItemsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                readFoodItems();
            }
        });

        updateItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateFoodItem();
            }
        });

        deleteItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteFoodItem();
            }
        });

        // NEW STATISTICS LISTENER
        statisticsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showStatistics();
            }
        });

        return panel;
    }

    private Menu findMenu(int id) {

        Menu reader = new Menu();
        ArrayList<Object> menus = reader.Read();

        for (int i = 0; i < menus.size(); i++) {

            Menu m = (Menu) menus.get(i);

            if (m.getMenuId() == id) {
                return m;
            }
        }

        return null;
    }

    private void createMenu() {

        try {
            int id = Integer.parseInt(menuIdField.getText());
            int restaurantId = Integer.parseInt(menuRestaurantIdField.getText());
            String type = menuTypeField.getText();

            Menu m;

            if (type.equalsIgnoreCase("Breakfast")) {
                m = new BreakfastMenu();
            } else if (type.equalsIgnoreCase("Lunch")) {
                m = new LunchMenu();
            } else if (type.equalsIgnoreCase("Dinner")) {
                m = new DinnerMenu();
            } else {
                JOptionPane.showMessageDialog(this, "Enter Breakfast, Lunch or Dinner.");
                return;
            }

            m.setMenuId(id);
            m.setRestaurantId(restaurantId);
            m.setMenuName(type);
            m.setStartTime(startTimeField.getText());
            m.setEndTime(endTimeField.getText());
            m.setActive(Boolean.parseBoolean(activeField.getText()));

            if (m.Create()) {
                JOptionPane.showMessageDialog(this, "Menu created successfully.");
                readMenus();
            } else {
                JOptionPane.showMessageDialog(this, m.getErrorMessage());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid menu information.");
        }
    }

    private void readMenus() {

        Menu reader = new Menu();
        ArrayList<Object> menus = reader.Read();

        menuOutput.setText("");

        for (int i = 0; i < menus.size(); i++) {

            Menu m = (Menu) menus.get(i);

            menuOutput.append(
                    "Menu ID: " + m.getMenuId()
                    + " | Restaurant ID: " + m.getRestaurantId()
                    + " | Type: " + m.getMenuType()
                    + " | Name: " + m.getMenuName()
                    + " | Time: " + m.getStartTime() + " - " + m.getEndTime()
                    + " | Active: " + m.isActive()
                    + "\n"
            );
        }

        if (menus.size() == 0) {
            menuOutput.setText("No menus found.");
        }
    }

    private void updateMenu() {

        try {
            int id = Integer.parseInt(menuIdField.getText());
            Menu m = findMenu(id);

            if (m == null) {
                JOptionPane.showMessageDialog(this, "Menu not found.");
                return;
            }

            int restaurantId = Integer.parseInt(menuRestaurantIdField.getText());
            String type = menuTypeField.getText();

            if (!type.equalsIgnoreCase("Breakfast")
                    && !type.equalsIgnoreCase("Lunch")
                    && !type.equalsIgnoreCase("Dinner")) {
                JOptionPane.showMessageDialog(this, "Enter Breakfast, Lunch or Dinner.");
                return;
            }

            m.setRestaurantId(restaurantId);
            m.setMenuName(type);
            m.setMenuType(type + "Menu");
            m.setStartTime(startTimeField.getText());
            m.setEndTime(endTimeField.getText());
            m.setActive(Boolean.parseBoolean(activeField.getText()));

            if (m.Update()) {
                JOptionPane.showMessageDialog(this, "Menu updated successfully.");
                readMenus();
            } else {
                JOptionPane.showMessageDialog(this, m.getErrorMessage());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid menu information.");
        }
    }

    private void deleteMenu() {

        try {
            int id = Integer.parseInt(menuIdField.getText());
            Menu m = new Menu();

            if (m.Delete(id)) {
                JOptionPane.showMessageDialog(this, "Menu deleted successfully.");
                readMenus();
            } else {
                JOptionPane.showMessageDialog(this, m.getErrorMessage());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid menu ID.");
        }
    }

    // ---------------- FOOD ITEM OPERATIONS ----------------

    private FoodItem makeFoodItem() {

        int id = Integer.parseInt(itemIdField.getText());
        String name = itemNameField.getText();
        String description = descriptionField.getText();
        double price = Double.parseDouble(priceField.getText());
        boolean available = Boolean.parseBoolean(itemAvailableField.getText());
        String type = itemTypeField.getText();

        if (type.equalsIgnoreCase("Appetizer")) {
            return new Appetizer(id, name, description, price, available,
                    extra1Field.getText(), extra2Field.getText());
        }

        if (type.equalsIgnoreCase("Beverage")) {
            return new Beverage(id, name, description, price, available,
                    extra1Field.getText(),
                    Boolean.parseBoolean(extra2Field.getText()));
        }

        if (type.equalsIgnoreCase("MainCourse")) {
            return new MainCourse(id, name, description, price, available,
                    extra1Field.getText(),
                    Boolean.parseBoolean(extra2Field.getText()));
        }

        if (type.equalsIgnoreCase("Dessert")) {
            return new Dessert(id, name, description, price, available,
                    extra1Field.getText(),
                    Boolean.parseBoolean(extra2Field.getText()),
                    Boolean.parseBoolean(extra3Field.getText()));
        }

        return null;
    }

    private void addFoodItem() {

        try {
            int menuId = Integer.parseInt(menuIdField.getText());
            Menu m = findMenu(menuId);

            if (m == null) {
                JOptionPane.showMessageDialog(this, "Create or enter an existing Menu ID first.");
                return;
            }

            FoodItem item = makeFoodItem();

            if (item == null) {
                JOptionPane.showMessageDialog(this, "Enter Appetizer, Beverage, MainCourse or Dessert.");
                return;
            }

            if (m.addItem(item) && m.Update()) {
                JOptionPane.showMessageDialog(this, "Food item added successfully.");
                readFoodItems();
            } else {
                JOptionPane.showMessageDialog(this, m.getErrorMessage());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid food item information.");
        }
    }

    private void readFoodItems() {

        try {
            int menuId = Integer.parseInt(menuIdField.getText());
            Menu m = findMenu(menuId);

            if (m == null) {
                JOptionPane.showMessageDialog(this, "Menu not found.");
                return;
            }

            ArrayList<FoodItem> items = m.displayMenu();
            menuOutput.setText("Food Items in Menu " + menuId + "\n");

            for (int i = 0; i < items.size(); i++) {

                FoodItem item = items.get(i);

                menuOutput.append(
                        "ID: " + item.getItemId()
                        + " | Name: " + item.getItemName()
                        + " | Type: " + item.getItemType()
                        + " | Description: " + item.getDescription()
                        + " | Price: " + item.getPrice()
                        + " | Available: " + item.isAvailable()
                        + "\n"
                );
            }

            if (items.size() == 0) {
                menuOutput.append("No food items in this menu.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid Menu ID.");
        }
    }

    private void updateFoodItem() {

        try {
            int menuId = Integer.parseInt(menuIdField.getText());
            int itemId = Integer.parseInt(itemIdField.getText());

            Menu m = findMenu(menuId);

            if (m == null) {
                JOptionPane.showMessageDialog(this, "Menu not found.");
                return;
            }

            FoodItem item = m.findItem(itemId);

            if (item == null) {
                JOptionPane.showMessageDialog(this, "Food item not found.");
                return;
            }

            FoodItem newItem = makeFoodItem();

            if (newItem == null) {
                JOptionPane.showMessageDialog(this, "Enter a valid food item type.");
                return;
            }

            // Update the common food item information
            item.setItemName(newItem.getItemName());
            item.setDescription(newItem.getDescription());
            item.setPrice(newItem.getPrice());
            item.setAvailable(newItem.isAvailable());

            // Update the special information for each food item type
            if (item instanceof Appetizer && newItem instanceof Appetizer) {
                Appetizer oldItem = (Appetizer) item;
                Appetizer newFood = (Appetizer) newItem;
                oldItem.setAppetizerType(newFood.getAppetizerType());
                oldItem.setServingStyle(newFood.getServingStyle());
            } else if (item instanceof Beverage && newItem instanceof Beverage) {
                Beverage oldItem = (Beverage) item;
                Beverage newFood = (Beverage) newItem;
                oldItem.setBeverageType(newFood.getBeverageType());
                oldItem.setCold(newFood.isCold());
            } else if (item instanceof MainCourse && newItem instanceof MainCourse) {
                MainCourse oldItem = (MainCourse) item;
                MainCourse newFood = (MainCourse) newItem;
                oldItem.setCuisineType(newFood.getCuisineType());
                oldItem.setVegetarian(newFood.isVegetarian());
            } else if (item instanceof Dessert && newItem instanceof Dessert) {
                Dessert oldItem = (Dessert) item;
                Dessert newFood = (Dessert) newItem;
                oldItem.setDessertType(newFood.getDessertType());
                oldItem.setContainsSugar(newFood.isContainsSugar());
                oldItem.setContainsNuts(newFood.isContainsNuts());
            } else {
                JOptionPane.showMessageDialog(this, "The food item type cannot be changed during update.");
                return;
            }

            if (m.Update()) {
                JOptionPane.showMessageDialog(this, "Food item updated successfully.");
                readFoodItems();
            } else {
                JOptionPane.showMessageDialog(this, m.getErrorMessage());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid food item information.");
        }
    }

    private void deleteFoodItem() {

        try {
            int menuId = Integer.parseInt(menuIdField.getText());
            int itemId = Integer.parseInt(itemIdField.getText());

            Menu m = findMenu(menuId);

            if (m == null) {
                JOptionPane.showMessageDialog(this, "Menu not found.");
                return;
            }

            if (m.removeItem(itemId) && m.Update()) {
                JOptionPane.showMessageDialog(this, "Food item deleted successfully.");
                readFoodItems();
            } else {
                JOptionPane.showMessageDialog(this, "Food item was not found or could not be deleted.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Menu ID and Food Item ID.");
        }
    }

    // ---------------- FOOD STATISTICS ----------------

    private void showStatistics() {

        try {
            int menuId = Integer.parseInt(menuIdField.getText());

            Menu m = findMenu(menuId);

            if (m == null) {
                JOptionPane.showMessageDialog(this, "Menu not found.");
                return;
            }

            ArrayList<FoodItem> items = m.displayMenu();

            final int[] counts = {0, 0, 0, 0};

            // Count the food items in each category
            for (int i = 0; i < items.size(); i++) {

                String type = items.get(i).getItemType();

                if (type.equalsIgnoreCase("Appetizer")) {
                    counts[0]++;
                } else if (type.equalsIgnoreCase("Beverage")) {
                    counts[1]++;
                } else if (type.equalsIgnoreCase("MainCourse")) {
                    counts[2]++;
                } else if (type.equalsIgnoreCase("Dessert")) {
                    counts[3]++;
                }
            }

            // Create the window for the chart
            JFrame frame = new JFrame("Food Statistics");

            JPanel graphPanel = new JPanel() {

                @Override
                protected void paintComponent(Graphics g) {

                    super.paintComponent(g);

                    String[] names = {
                        "Appetizers",
                        "Beverages",
                        "Main Courses",
                        "Desserts"
                    };

                    g.drawString("Food Items Statistics", 150, 30);

                    for (int i = 0; i < counts.length; i++) {

                        int x = 40 + (i * 100);
                        int height = counts[i] * 30;

                        // Draw the bar
                        g.fillRect(x, 200 - height, 50, height);

                        // Display the category and its number
                        g.drawString(names[i], x - 5, 220);
                        g.drawString("" + counts[i], x + 20, 190 - height);
                    }
                }
            };

            frame.add(graphPanel);
            frame.setSize(500, 280);
            frame.setLocationRelativeTo(this);
            frame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid Menu ID.");
        }
    }
}
