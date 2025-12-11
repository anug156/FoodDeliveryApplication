package com.anu.DAO.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.anu.DAO.RestaurantDAO;
import com.anu.model.Restaurant;
import com.anu.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO{
	
	private static final String GET_RESTAURANT = "SELECT * FROM restaurant WHERE restaurant_id = ?";
	
	private static final String INSERT_RESTAURANT ="INSERT INTO restaurant (restaurant_id, restaurant_name, address, rating, cuisine, opening_time, closing_time, delivery_time, contact_number,image,desription) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
	
	private static final String UPDATE_RESTAURANT ="UPDATE restaurant SET restaurant_id = ?, restaurant_name = ?, address = ?, rating = ?, cuisine = ?, opening_time = ?, closing_time = ?, delivery_time = ?, contact_number = ?,description = ? WHERE restaurant_id = ?";
	
	private static final String DELETE_RESTAURANT = "DELETE FROM restaurant WHERE restaurant_id = ?";
	
	private static final String GET_ALL_RESTAURANT ="SELECT restaurant_id, restaurant_name, address, rating, cuisine, opening_time, closing_time, delivery_time, contact_number, image, description FROM restaurant";

	@Override
	public Restaurant getRestaurant(int restaurant_id) {
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(GET_RESTAURANT)) {

			statement.setInt(1, restaurant_id);
			try (ResultSet rs = statement.executeQuery()) {
				if (rs.next()) {
					return printRestaurant(rs);
				} else {
					return null;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public void addRestaurant(Restaurant restaurant) {
		
		try (Connection connection = DBConnection.getConnection();
		PreparedStatement statement = connection.prepareStatement(INSERT_RESTAURANT)) {

			statement.setInt(1, restaurant.getRestaurantId());
			statement.setString(2, restaurant.getRestaurantName());
			statement.setString(3, restaurant.getAddress());
			statement.setFloat(4, restaurant.getRating());
			statement.setString(5, restaurant.getCuisine());
			statement.setString(6, restaurant.getOpeningTime());
			statement.setString(7, restaurant.getClosingTime());
			statement.setInt(8, restaurant.getDeliveryTime());
			statement.setString(9, restaurant.getContactNumber());
			statement.setString(11, restaurant.getDescription());
            statement.setString(10, restaurant.getImage());  

			int res = statement.executeUpdate();
			System.out.println("Inserted rows: " + res);

			System.out.println("Restaurant Added Successfully!");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(UPDATE_RESTAURANT)) {


			statement.setInt(1, restaurant.getRestaurantId());
			statement.setString(2, restaurant.getRestaurantName());
			statement.setString(3, restaurant.getAddress());
			statement.setFloat(4, restaurant.getRating());
			statement.setString(5, restaurant.getCuisine());
			statement.setString(6, restaurant.getOpeningTime());
			statement.setString(7, restaurant.getClosingTime());
			statement.setInt(8, restaurant.getDeliveryTime());
			statement.setString(9, restaurant.getContactNumber());
			statement.setString(10, restaurant.getDescription());

			statement.setInt(11, restaurant.getRestaurantId());

			int res = statement.executeUpdate();
			System.out.println("Updated rows: " + res);
			System.out.println(res > 0 ? "Restaurant Updated Successfully!" : "No Restaurant Found to Update!");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteRestaurant(int restaurant_id) {
		
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(DELETE_RESTAURANT)) {

			ps.setInt(1, restaurant_id);
			int res = ps.executeUpdate();
			System.out.println("Deleted rows: " + res);
			System.out.println(res > 0 ? "Restaurant Deleted Successfully!" : "No Restaurant Found to Delete!");

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		List<Restaurant> list = new ArrayList<>();
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(GET_ALL_RESTAURANT);
				ResultSet res = ps.executeQuery()) {

			while (res.next()) {
				list.add(printRestaurant(res));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	

	
	private Restaurant printRestaurant(ResultSet rs) throws SQLException {
		
		int restaurant_id = rs.getInt("restaurant_id");
		String restaurant_name = rs.getString("restaurant_name");
		String address = rs.getString("address");
		float rating = rs.getFloat("rating");
		String cuisine = rs.getString("cuisine");
		String opening_time = rs.getString("opening_time");
		String closing_time = rs.getString("closing_time");
		int delivery_time = rs.getInt("delivery_time");
		String contact_number = rs.getString("contact_number");
        String image = rs.getString("image");
        String description = rs.getString("description");
		
		return new Restaurant(restaurant_id, restaurant_name, address, rating, cuisine, opening_time, closing_time, delivery_time, contact_number, image, description);
	}

	
}
