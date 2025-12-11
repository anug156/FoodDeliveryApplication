package com.anu.DAO;

import java.util.List;

import com.anu.model.Restaurant;


public interface RestaurantDAO {

	Restaurant getRestaurant(int restaurant_id);
	void addRestaurant(Restaurant restaurant);
	void updateRestaurant(Restaurant restaurant);
	void deleteRestaurant(int restaurant_id);
    List<Restaurant> getAllRestaurants();
}
