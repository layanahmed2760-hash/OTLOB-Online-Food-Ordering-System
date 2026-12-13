/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Restaurant;

import java.util.ArrayList;

public class RestaurantSearch {

    private String ErrorMessage = "";

    public String getErrorMessage() {
        return ErrorMessage;
    }

    public ArrayList<Restaurant> SearchByName(String name) {
        Restaurant reader = new Restaurant();
        ArrayList<Object> allRestaurants = reader.Read();
        ArrayList<Restaurant> found = new ArrayList<Restaurant>();

        for (int i = 0; i < allRestaurants.size(); i++) {
            Restaurant oneRestaurant = (Restaurant) allRestaurants.get(i);

            if (oneRestaurant.getRestaurantName().equalsIgnoreCase(name)) {
                found.add(oneRestaurant);
            }
        }

        ErrorMessage = reader.getErrorMessage();
        return found;
    }

    public ArrayList<Restaurant> SearchByLocation(String location) {
        Restaurant reader = new Restaurant();
        ArrayList<Object> allRestaurants = reader.Read();
        ArrayList<Restaurant> found = new ArrayList<Restaurant>();

        for (int i = 0; i < allRestaurants.size(); i++) {
            Restaurant oneRestaurant = (Restaurant) allRestaurants.get(i);

            if (oneRestaurant.getLocation().equalsIgnoreCase(location)) {
                found.add(oneRestaurant);
            }
        }

        ErrorMessage = reader.getErrorMessage();
        return found;
    }

    public ArrayList<Restaurant> SearchByRating(double rating) {
        Restaurant reader = new Restaurant();
        ArrayList<Object> allRestaurants = reader.Read();
        ArrayList<Restaurant> found = new ArrayList<Restaurant>();

        for (int i = 0; i < allRestaurants.size(); i++) {
            Restaurant oneRestaurant = (Restaurant) allRestaurants.get(i);

            if (oneRestaurant.getRating() >= rating) {
                found.add(oneRestaurant);
            }
        }

        ErrorMessage = reader.getErrorMessage();
        return found;
    }

    public ArrayList<Restaurant> SearchByAvailability(boolean availability) {
        Restaurant reader = new Restaurant();
        ArrayList<Object> allRestaurants = reader.Read();
        ArrayList<Restaurant> found = new ArrayList<Restaurant>();

        for (int i = 0; i < allRestaurants.size(); i++) {
            Restaurant oneRestaurant = (Restaurant) allRestaurants.get(i);

            if (oneRestaurant.isAvailable() == availability) {
                found.add(oneRestaurant);
            }
        }

        ErrorMessage = reader.getErrorMessage();
        return found;
    }
}

