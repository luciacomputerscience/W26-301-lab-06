package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     *  This is a candidate city
     */

    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *  Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This returns whether the list contains the given city
     * @param city
     * This is a candidate city
     * @return
     *  Returns true if the city is in the list, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes the given city from the list. Throws an exception if the city is not in the list.
     * @param city
     *  The city to be deleted
     */
    public void deleteCity(City city) {
        if (!cities.contains(city)) {
            throw new NoSuchElementException("Cannot delete a city that is not in the list!");
        }
        cities.remove(city);
    }

    /**
     * Counts how many cities are in the list
     * @return
     *  How many cities are currently in the list
     */
    public int countCities() {
        return getCities().size();
    }
}
