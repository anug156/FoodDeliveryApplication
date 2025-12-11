package com.anu.DAO.Impl;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.anu.DAO.MenuDAO;
import com.anu.model.Menu;
import com.anu.util.DBConnection;

public class MenuDAOImpl implements MenuDAO {

	private static final String GET_MENU = "SELECT * FROM menu where menu_id = ?";
	
	private static final String ADD_MENU = "INSERT into menu (menu_id,menu_name,category,price,is_available,description,image,restaurant_id) values (?,?,?,?,?,?,?,?)";
	
	private static final String UPDATE_MENU = "UPDATE menu SET menu_name = ?, price = ? , is_available = ?,description = ? where menu_id = ?";
	
	private static final String DELETE_MENU = "DELETE menu where menu_id = ? ";
	
	private static final String GET_ALL_MENU = "SELECT * FROM menu";
	
	
	private static final String GET_ALL_MENU_BY_RESID = "SELECT * FROM menu WHERE restaurant_id=?";
	@Override
	public Menu getMenu(int menuId) {
		Menu menu = null;
		try(Connection connection = DBConnection.getConnection(); PreparedStatement statement=connection.prepareStatement(GET_MENU)) {
			statement.setInt(1,menuId);
			try(ResultSet res = statement.executeQuery()){
				if(res.next()) {
					return printMenu(res);
				}
				else {
					return null;
				}
			}
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return menu;
	}

	@Override
	public void addMenu(Menu menu) {
		try(Connection connection = DBConnection.getConnection(); PreparedStatement statement=connection.prepareStatement(ADD_MENU)) {
			
			statement.setInt(1, menu.getMenuId());
			statement.setString(2,menu.getMenuName());
			statement.setString(3,menu.getCategory());
			statement.setFloat(4, menu.getPrice());
			statement.setInt(5, menu.getIsAvailable());
			statement.setString(6,menu.getDescription());
			statement.setString(7, menu.getImage());
			statement.setInt(8, menu.getRestaurantId());
			int res = statement.executeUpdate();
			System.out.println("Inserted rows: " + res);

			System.out.println("Menu Added Successfully!");

			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateMenu(Menu menu) {
		try(Connection connection = DBConnection.getConnection(); PreparedStatement statement=connection.prepareStatement(UPDATE_MENU)) {
			
			statement.setNString(1, menu.getMenuName());
			statement.setFloat(2, menu.getPrice());
			statement.setInt(3, menu.getIsAvailable());
			statement.setString(4,menu.getDescription());
			statement.setInt(5, menu.getMenuId());
			
			int res = statement.executeUpdate();
			System.out.println(res);
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteMenu(int menuId) {
		try(Connection connection= DBConnection.getConnection();PreparedStatement statement = connection.prepareStatement(DELETE_MENU)){
			statement.setInt(1, menuId);
			int res = statement.executeUpdate();
			System.out.println(res);
			System.out.println("Deleted the menu successfully");
		} 
		catch (SQLException e) {
			e.printStackTrace();
		} 
		
	}

	@Override
	public List<Menu> getAllMenu() {
		List<Menu> list = new ArrayList<>();
		try(Connection connection= DBConnection.getConnection();PreparedStatement statement = connection.prepareStatement(GET_ALL_MENU)){
			try(ResultSet res = statement.executeQuery()){
				while(res.next()) {
					list.add(printMenu(res));
				}
			}
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		 return list;
	}
	
	
	@Override
	public List<Menu> getMenusByRestaurantId(int restaurant_id) {
		List<Menu> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();PreparedStatement ps = conn.prepareStatement(GET_ALL_MENU_BY_RESID )) {
            
             ps.setInt(1, restaurant_id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
            	list.add(printMenu(rs));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return list;
	}
	
	
	
	
	
    public Menu printMenu(ResultSet res) throws SQLException {
    	int menu_id = res.getInt("menu_id");
    	String menu_name = res.getString("menu_name");
    	String category = res.getString("category");
    	float price = res.getFloat("price");   
    	int is_available = res.getInt("is_available");
    	String description = res.getString("description");
    	String image = res.getString("image");
    	int restaurant_id = res.getInt("restaurant_id");
    	Menu menu = new Menu(menu_id, menu_name, category, price, is_available, description, image, restaurant_id);
    	
    	return menu;
    }

	

}
