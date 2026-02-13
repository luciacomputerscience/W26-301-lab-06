package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "PEI");
        cityList.add(city);
        //Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
    CityList cityList = mockCityList();

    // See if it detects a hit
    assertTrue(cityList.hasCity(mockCity()));

    // See if it detects a miss
    City city =  new City("Ottawa", "Ontario");
    assertFalse(cityList.hasCity(city));

    }

    @Test
    void testDeleteCity() {
    CityList cityList = mockCityList();
    cityList.deleteCity(mockCity());
    // Check if both the city is gone and the length is 0
    assertFalse(cityList.hasCity(mockCity()));
    assertEquals(0, cityList.getCities().size());

    // Try to delete a city that does not exist in the list
    City city = new City("Banff", "Alberta");
    assertThrows(IllegalArgumentException.class, () -> {
        cityList.deleteCity(city);
    });
    }

    @Test
    void testCountCities() {
    CityList cityList = mockCityList();
    // Check if it counts the basic list
    assertEquals(1, cityList.countCities());
    // See if it can deal with one added city
    City city = new City("Whitehorse", "Yukon");
    cityList.add(city);
    assertEquals(2, cityList.countCities());
    // See if it can deal with another addition
    City city2 = new City("Abbotsford", "British Columbia");
    cityList.add(city2);
    assertEquals(3, cityList.countCities());
    // See if it can deal with a deletion
    cityList.deleteCity(city);
    assertEquals(2, cityList.countCities());
    }
}
