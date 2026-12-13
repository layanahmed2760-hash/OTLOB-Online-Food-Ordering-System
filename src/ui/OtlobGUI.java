package ui;

import Restaurant.Restaurant;
import Restaurant.RestaurantSearch;
import Restaurant.Menu;
import Restaurant.FoodItem;
import orders.ShoppingCart;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class OtlobGUI extends JFrame {

    private JComboBox<String> searchType;
    private JTextField searchField;
    private JButton searchButton;

    private RestaurantSearch restaurantSearch;
    private ShoppingCart CurrentCart;
    private JFrame Dashboard;
    private JButton Back;

    public OtlobGUI() {

        restaurantSearch = new RestaurantSearch();

        setTitle("Otlob - Online Food Ordering");
        setSize(500, 250);
        setLayout(new BorderLayout());

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(3, 1, 10, 10));

        JLabel title = new JLabel(
                "Welcome to Otlob",
                JLabel.CENTER
        );

        // Search criteria
        JLabel searchLabel = new JLabel("Search By:");

        String[] options = {
            "Name",
            "Location",
            "Rating",
            "Availability"
        };

        searchType = new JComboBox<>(options);

        JPanel typePanel = new JPanel();
        typePanel.add(searchLabel);
        typePanel.add(searchType);

        // Search input
        searchField = new JTextField(20);

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter Value:"));
        inputPanel.add(searchField);

        // Search button
        searchButton = new JButton("Search Restaurant");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(searchButton);

        Back = new JButton("Back to Dashboard");
        Back.setEnabled(false);
        buttonPanel.add(Back);
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (Dashboard != null) {
                    Dashboard.setVisible(true);
                    setVisible(false);
                }
            }
        });

        mainPanel.add(title);
        mainPanel.add(typePanel);
        mainPanel.add(inputPanel);

        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button action
        searchButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                searchRestaurant();
            }
        });
    }

    public OtlobGUI(JFrame Dashboard) {
        this();
        this.Dashboard = Dashboard;
        Back.setEnabled(true);
    }

    public OtlobGUI(ShoppingCart CurrentCart, JFrame Dashboard) {
        this(Dashboard);
        this.CurrentCart = CurrentCart;
    }

    // Search for restaurants
    private void searchRestaurant() {

        String value = searchField.getText().trim();

        if (value.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a search value."
            );

            return;
        }

        ArrayList<Restaurant> restaurants = new ArrayList<Restaurant>();

        String selectedType =
                (String) searchType.getSelectedItem();

        // Search by name
        if (selectedType.equals("Name")) {

            restaurants = restaurantSearch.SearchByName(value);
        }

        // Search by location
        else if (selectedType.equals("Location")) {

            restaurants = restaurantSearch.SearchByLocation(value);
        }

        // Search by rating
        else if (selectedType.equals("Rating")) {

            try {

                double rating = Double.parseDouble(value);

                if (rating < 0 || rating > 5) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Rating must be between 0 and 5."
                    );

                    return;
                }

                restaurants =
                        restaurantSearch.SearchByRating(rating);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid number for rating."
                );

                return;
            }
        }

        // Search by availability
        else if (selectedType.equals("Availability")) {

            if (value.equalsIgnoreCase("Available")) {

                restaurants =
                        restaurantSearch.SearchByAvailability(true);

            } else if (value.equalsIgnoreCase("Unavailable")) {

                restaurants =
                        restaurantSearch.SearchByAvailability(false);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter Available or Unavailable."
                );

                return;
            }
        }

        // Check search results
        if (restaurants == null || restaurants.size() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "No restaurants found."
            );

            return;
        }

        showSearchResults(restaurants);
    }

    // Display all matching restaurants
    private void showSearchResults(ArrayList<Restaurant> restaurants) {

        JFrame resultsFrame = new JFrame("Search Results");

        resultsFrame.setSize(400, 350);
        resultsFrame.setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "Matching Restaurants - Select One",
                JLabel.CENTER
        );

        resultsFrame.add(title, BorderLayout.NORTH);

        JPanel resultsPanel = new JPanel();

        resultsPanel.setLayout(
                new GridLayout(0, 1, 5, 5)
        );

        for (int i = 0; i < restaurants.size(); i++) {

            Restaurant r = restaurants.get(i);

            JButton restaurantButton = new JButton(
                    r.getRestaurantName()
                    + " - "
                    + r.getLocation()
            );

            restaurantButton.addActionListener(
                    new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {

                    showRestaurant(r);
                }
            });

            resultsPanel.add(restaurantButton);
        }

        JScrollPane scrollPane = new JScrollPane(resultsPanel);

        resultsFrame.add(scrollPane, BorderLayout.CENTER);

        resultsFrame.setLocationRelativeTo(this);//relative to the GUI window
        resultsFrame.setVisible(true);
    }

    // Display restaurant information and menus
    private void showRestaurant(Restaurant r) {

        JFrame restaurantFrame = new JFrame(
                r.getRestaurantName()
        );

        restaurantFrame.setSize(500, 450);
        restaurantFrame.setLayout(new BorderLayout());

        JPanel infoPanel = new JPanel();

        infoPanel.setLayout(new GridLayout(4, 1));

        JLabel nameLabel = new JLabel(
                "Restaurant: " + r.getRestaurantName()
        );

        JLabel locationLabel = new JLabel(
                "Location: " + r.getLocation()
        );

        JLabel ratingLabel = new JLabel(
                "Rating: " + r.getRating()
        );

        JLabel availabilityLabel = new JLabel(
                "Available: " + r.isAvailable()
        );

        infoPanel.add(nameLabel);
        infoPanel.add(locationLabel);
        infoPanel.add(ratingLabel);
        infoPanel.add(availabilityLabel);

        restaurantFrame.add(infoPanel, BorderLayout.NORTH);

        JLabel menuTitle = new JLabel(
                "Choose a Menu:",
                JLabel.CENTER
        );

        restaurantFrame.add(menuTitle, BorderLayout.CENTER);

        JPanel menuPanel = new JPanel();

        menuPanel.setLayout(
                new GridLayout(0, 1, 5, 5)
        );

        ArrayList<Menu> menus = r.getMenus();

        if (menus == null || menus.size() == 0) {

            menuPanel.add(
                    new JLabel("No menus available.")
            );

        } else {

            for (int i = 0; i < menus.size(); i++) {

                Menu m = menus.get(i);

                JButton menuButton = new JButton(
                        m.getMenuName()
                        + " ("
                        + m.getStartTime()
                        + " - "
                        + m.getEndTime()
                        + ")"
                );

                menuButton.addActionListener(
                        new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        showFoodItems(m, r.isAvailable());
                    }
                });

                menuPanel.add(menuButton);
            }
        }

        JScrollPane scrollPane = new JScrollPane(menuPanel);

        restaurantFrame.add(
                scrollPane,
                BorderLayout.SOUTH
        );

        restaurantFrame.setLocationRelativeTo(null);
        restaurantFrame.setVisible(true);
    }

    // Display food items inside selected menu
    private void showFoodItems(Menu selectedMenu, boolean RestaurantAvailable) {

        JFrame foodFrame = new JFrame(
                selectedMenu.getMenuName()
        );

        foodFrame.setSize(500, 400);
        foodFrame.setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "Food Items - " + selectedMenu.getMenuName(),
                JLabel.CENTER
        );

        foodFrame.add(title, BorderLayout.NORTH);

        JPanel foodPanel = new JPanel();

        foodPanel.setLayout(
                new GridLayout(0, 1, 5, 5)
        );

        ArrayList<FoodItem> items =
                selectedMenu.displayMenu();

        if (items == null || items.size() == 0) {

            foodPanel.add(
                    new JLabel("No food items available.")
            );

        } else {

            for (int i = 0; i < items.size(); i++) {

                FoodItem item = items.get(i);

                JPanel itemPanel = new JPanel();

                itemPanel.setLayout(
                        new GridLayout(0, 1)
                );

                itemPanel.add(new JLabel(
                        "Name: " + item.getItemName()
                ));

                itemPanel.add(new JLabel(
                        "Type: " + item.getItemType()
                ));

                itemPanel.add(new JLabel(
                        "Description: " + item.getDescription()
                ));

                itemPanel.add(new JLabel(
                        "Price: " + item.getPrice() + " EGP"
                ));

                itemPanel.add(new JLabel(
                        "Available: " + item.isAvailable()
                ));

                if (CurrentCart != null) {
                    JButton Add = new JButton("Add to Cart");
                    Add.setEnabled(item.isAvailable() && RestaurantAvailable);
                    Add.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (!isVisible()) {
                                JOptionPane.showMessageDialog(foodFrame,
                                        "Return to restaurant browsing first.");
                            } else if (CurrentCart.addItem(item)) {
                                if (CurrentCart.saveCart()) {
                                    JOptionPane.showMessageDialog(foodFrame,
                                            "Item added to cart.");
                                } else {
                                    JOptionPane.showMessageDialog(foodFrame,
                                            "Item added, but cart could not be saved.");
                                }
                            } else {
                                JOptionPane.showMessageDialog(foodFrame,
                                        "Item could not be added.");
                            }
                        }
                    });
                    itemPanel.add(Add);
                }

                foodPanel.add(itemPanel);
            }
        }

        JScrollPane scrollPane = new JScrollPane(foodPanel);

        foodFrame.add(scrollPane, BorderLayout.CENTER);

        foodFrame.setLocationRelativeTo(null);
        foodFrame.setVisible(true);
    }
}