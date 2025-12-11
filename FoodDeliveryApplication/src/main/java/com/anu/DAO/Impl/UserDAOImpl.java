package com.anu.DAO.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.anu.DAO.UserDAO;
import com.anu.model.User;
import com.anu.util.DBConnection;

public class UserDAOImpl implements UserDAO{
     
	private static final String GET_USER = "SELECT * from users where user_id = ?";
	
	private static final String INSERT_USER = "INSERT into users (user_id,user_name,email,phone_number,password,role,address,created_date,last_login_date) values (?,?,?,?,?,?,?,?,?)";
	
	private static final String UPDATE_USER = "UPDATE users SET user_name = ?, email = ?, phone_number = ?, password = ?, role = ?, address = ? " + "WHERE user_id = ?";

	private static final String DELETE_USER = "DELETE FROM users WHERE user_id = ?";
	
	private static final String GET_ALL_USERS = "SELECT user_id, user_name, email, phone_number, password, role, address, created_date, last_login_date FROM users";
	
	private static final String VALIDATE_USER = "SELECT * FROM users WHERE email=? AND password=?";




	@Override
	public User getUser(int userId) {
		User user = null;
		try (Connection connection = DBConnection.getConnection();PreparedStatement statement = connection.prepareStatement(GET_USER)) {
			
			statement.setInt(1, userId);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return printUser(rs);
                } else {
                    return null;
                }
            }
			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return user;
	}

	@Override
	public void addUser(User user) {
		try (Connection connection = DBConnection.getConnection();PreparedStatement statement = connection.prepareStatement(INSERT_USER)) {


			statement.setInt(1, user.getUserId());
			statement.setString(2,user.getUserName());
			statement.setString(3, user.getEmail());
			statement.setString(4, user.getPhoneNumber());
			statement.setString(5, user.getPassword());
			statement.setString(6, user.getRole());
			statement.setString(7, user.getAddress());
			statement.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			statement.setTimestamp(9, new Timestamp(System.currentTimeMillis()));

			int res = statement.executeUpdate();
			System.out.println(res);

		} 
		catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void updateUser(User user) {
		try (Connection connection = DBConnection.getConnection();
	             PreparedStatement ps = connection.prepareStatement(UPDATE_USER)) {

	            ps.setString(1, user.getUserName());
	            ps.setString(2, user.getEmail());
	            ps.setString(3, user.getPhoneNumber());
	            ps.setString(4, user.getPassword());
	            ps.setString(5, user.getRole());
	            ps.setString(6, user.getAddress());
	            ps.setInt(7, user.getUserId());
	            
	            int res = ps.executeUpdate();
	            System.out.println(res);
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteUser(int userId) {
		
		try (Connection connection = DBConnection.getConnection();
	             PreparedStatement ps = connection.prepareStatement(DELETE_USER)) {

	            ps.setInt(1, userId);
	            int res = ps.executeUpdate();
	            System.out.println(res);
	        }
		    catch (SQLException e) {
				e.printStackTrace();
			}
		
	}

	@Override
	public List<User> getAllUsers() {
		 List<User> list = new ArrayList<>();
	        try (Connection connection = DBConnection.getConnection();
	             PreparedStatement ps = connection.prepareStatement(GET_ALL_USERS);
	             ResultSet rs = ps.executeQuery()) 
	        {
	        	 
	            while (rs.next()) {
	                list.add(printUser(rs));
	            }
	        } 
	        
	        catch (SQLException e) {
				e.printStackTrace();
			}
	        return list;
	}

	@Override
	public User validateUser(String email, String password) {
		User user = null;
	    try(Connection connection = DBConnection.getConnection();
	        PreparedStatement statement = connection.prepareStatement(VALIDATE_USER);) {
	       
	    	statement.setString(1, email);
	    	statement.setString(2, password);

	        ResultSet res = statement.executeQuery();
	        if (res.next()) {
	        	
	        	int user_id = res.getInt("user_id");
	        	
	            user = new User(
	            	user_id,
	                res.getString("user_name"),
	                res.getString("email"),
	                res.getString("phone_number"),
	                res.getString("password"),
	                res.getString("role"),
	                res.getString("address")
	            );
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return user;
	}
	
	private User printUser(ResultSet rs) throws SQLException {
        int  user_id = rs.getInt("user_id");
        String user_name = rs.getString("user_name");
        String email = rs.getString("email");
        String phone_number = rs.getString("phone_number");
        String password = rs.getString("password");
        String role = rs.getString("role");
        String address = rs.getString("address");
        Timestamp created_date = rs.getTimestamp("created_date");
        Timestamp last_login_date = rs.getTimestamp("last_login_date");

        return new User( user_id, user_name,  email, phone_number,password,role, address,created_date, last_login_date);
    }

}
