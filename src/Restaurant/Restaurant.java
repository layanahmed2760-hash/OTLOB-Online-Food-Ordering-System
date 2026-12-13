
package Restaurant;

import Interfaces.CRUDoperations;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.Serializable;

public class Restaurant implements CRUDoperations, Serializable {

    private int restaurantId;
    private String restaurantName;
    private String location;
    private double rating;
    private boolean available;

    private String ErrorMessage = "";

    private String FilePath = "src/TextFiles/restaurants.dat";
    private String OldFilePath = "src/TextFiles/restaurants.txt";

    // Default Constructor

    public Restaurant() {
    }

    // Parameterized Constructor

    public Restaurant(int restaurantId, String restaurantName,
            String location, double rating, boolean available) {

        setRestaurantId(restaurantId);
        setRestaurantName(restaurantName);
        setLocation(location);
        setRating(rating);
        setAvailable(available);
    }

    // Read Website

    public static String ReadWebsite() {

        String WebsiteContent = "";

        try {
            URL MyURL = new URL("https://mcdonalds.eg/eat/menu/page/full-menu");

            Scanner MyWebSiteReader = new Scanner(MyURL.openStream());

            while (MyWebSiteReader.hasNextLine()) {
                String OneLine = MyWebSiteReader.nextLine();
                WebsiteContent += OneLine + "\n";
            }

            MyWebSiteReader.close();

        } catch (Exception e) {
            WebsiteContent = "Could not read website content.";
        }

        return WebsiteContent;
    }

    // Getters and Setters

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        if (restaurantId > 0) {
            this.restaurantId = restaurantId;
        }
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        if (restaurantName != null && restaurantName.trim().length() > 0) {
            this.restaurantName = restaurantName;
        }
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location != null && location.trim().length() > 0) {
            this.location = location;
        }
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (rating >= 0 && rating <= 5) {
            this.rating = rating;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getErrorMessage() {
        return ErrorMessage;
    }

    // Update Restaurant Availability

    public void updateAvailability(boolean available) {
        setAvailable(available);
    }

    // Calculate Average Rating

    public void calculateAverageRating(double newRating) {

        if (newRating >= 0 && newRating <= 5) {
            rating = (rating + newRating) / 2;
        }
    }

    // Get Menus Belonging to This Restaurant

    public ArrayList<Menu> getMenus() {

        Menu menuReader = new Menu();

        ArrayList<Object> allMenus = menuReader.Read();

        ArrayList<Menu> foundMenus = new ArrayList<Menu>();

        for (int i = 0; i < allMenus.size(); i++) {

            Menu oneMenu = (Menu) allMenus.get(i);

            if (oneMenu.getRestaurantId() == restaurantId
                    && oneMenu.isActive()) {

                foundMenus.add(oneMenu);
            }
        }

        return foundMenus;
    }

    // CREATE

    @Override
    public boolean Create() {

        if (restaurantId <= 0 || restaurantName == null
                || restaurantName.trim().length() == 0
                || location == null || location.trim().length() == 0
                || rating < 0 || rating > 5) {

            ErrorMessage = "Invalid restaurant information.";
            return false;
        }

        ArrayList<Restaurant> restaurants = readRestaurants();

        for (int i = 0; i < restaurants.size(); i++) {

            if (restaurants.get(i).getRestaurantId() == restaurantId) {

                ErrorMessage = "Restaurant ID already exists.";
                return false;
            }
        }

        restaurants.add(this);

        return saveRestaurants(restaurants);
    }

    // READ

    @Override
    public ArrayList<Object> Read() {

        ArrayList<Restaurant> restaurants = readRestaurants();

        ArrayList<Object> result = new ArrayList<Object>();

        for (int i = 0; i < restaurants.size(); i++) {
            result.add(restaurants.get(i));
        }

        return result;
    }

    // Read Restaurants From Binary File

    private ArrayList<Restaurant> readRestaurants() {

        ArrayList<Restaurant> restaurants = new ArrayList<Restaurant>();

        try {

            File binaryFile = new File(FilePath);

            if (binaryFile.exists()) {

                ObjectInputStream input = new ObjectInputStream(
                        new FileInputStream(binaryFile));

                restaurants = (ArrayList<Restaurant>) input.readObject();

                input.close();

            } else {

                restaurants = readOldTextRestaurants();

                if (restaurants.size() > 0) {
                    saveRestaurants(restaurants);
                }
            }

        } catch (Exception e) {

            ErrorMessage = "Error reading restaurants: " + e.getMessage();
        }

        return restaurants;
    }

    // Read Old Text File

    private ArrayList<Restaurant> readOldTextRestaurants() {

        ArrayList<Restaurant> restaurants = new ArrayList<Restaurant>();

        try {

            File oldFile = new File(OldFilePath);

            if (!oldFile.exists()) {
                return restaurants;
            }

            Scanner input = new Scanner(oldFile);

            while (input.hasNextLine()) {

                String line = input.nextLine();

                if (line.trim().length() == 0) {
                    continue;
                }

                ArrayList<String> data = Tokenizer(line, '~');

                if (data.get(0) != null && data.get(1) != null
                        && data.get(2) != null && data.get(3) != null
                        && data.get(4) != null) {

                    Restaurant oneRestaurant = new Restaurant(
                            Integer.parseInt(data.get(0)),
                            data.get(1),
                            data.get(2),
                            Double.parseDouble(data.get(3)),
                            Boolean.parseBoolean(data.get(4))
                    );

                    restaurants.add(oneRestaurant);
                }
            }

            input.close();

        } catch (Exception e) {

            ErrorMessage = "Error converting old restaurant file: "
                    + e.getMessage();
        }

        return restaurants;
    }

    // UPDATE

    @Override
    public boolean Update() {

        if (restaurantId <= 0 || restaurantName == null
                || restaurantName.trim().length() == 0
                || location == null || location.trim().length() == 0
                || rating < 0 || rating > 5) {

            ErrorMessage = "Invalid restaurant information.";
            return false;
        }

        ArrayList<Restaurant> restaurants = readRestaurants();

        boolean found = false;

        for (int i = 0; i < restaurants.size(); i++) {

            if (restaurants.get(i).getRestaurantId() == restaurantId) {

                restaurants.set(i, this);
                found = true;
                break;
            }
        }

        if (!found) {

            ErrorMessage = "Restaurant not found.";
            return false;
        }

        return saveRestaurants(restaurants);
    }

    // DELETE

    @Override
    public boolean Delete(int id) {

        ArrayList<Restaurant> restaurants = readRestaurants();

        boolean found = false;

        for (int i = 0; i < restaurants.size(); i++) {

            if (restaurants.get(i).getRestaurantId() == id) {

                restaurants.remove(i);
                found = true;
                break;
            }
        }

        if (!found) {

            ErrorMessage = "Restaurant not found.";
            return false;
        }

        return saveRestaurants(restaurants);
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

        while (result.size() < 5) {
            result.add(null);
        }

        return result;
    }

    // SAVE RESTAURANTS

    private boolean saveRestaurants(ArrayList<Restaurant> restaurants) {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(FilePath));

            output.writeObject(restaurants);

            output.close();

            return true;

        } catch (Exception e) {

            ErrorMessage = "Error saving restaurants: " + e.getMessage();
            return false;
        }
    }
}
