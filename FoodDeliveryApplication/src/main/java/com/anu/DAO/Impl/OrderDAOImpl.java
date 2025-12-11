package com.anu.DAO.Impl;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.anu.model.Order;
import com.anu.model.Order;
import com.anu.util.DBConnection;




public class OrderDAOImpl implements com.anu.DAO.OrdersDAO {

	private static final String DELETE_USER = "DELETE from orders where order_id = ?";
	
	private static final String ADD_ORDERS ="INSERT into orders (order_date,restaurant_id,user_id,total_amount,payment_method,order_status,address) VALUES (?,?,?,?,?,?,?)";
	
    private static final String GET_ORDER = "SELECT * FROM orders where order_id = ?";
    
	private static final String UPDATE_USER = "UPDATE orders SET total_amount = ?,payment_method = ?,order_status = ?,address = ? where order_id = ?";
	
	private static final String GET_ALL_ORDERS = "SELECT * FROM orders";
    
    
	public Order getOrder(int orderId) {
		Order order = null;
        try(Connection connection = DBConnection.getConnection();PreparedStatement statement = connection.prepareStatement(GET_ORDER,Statement.RETURN_GENERATED_KEYS)){
                
        	    statement.setInt(1,orderId);
                try (ResultSet res = statement.executeQuery()) 
                {
                    if (res.next()) {
                        return printOrder(res);
                    } 
                    else {
                        return null;
                    }
                }
        }		
    		  
        catch (SQLException e) {
			e.printStackTrace();
		}
       return order;
	}

	public int addOrder(Order order) {
		int orderId = 0;
		try (Connection connection = DBConnection.getConnection();PreparedStatement statement = connection.prepareStatement(ADD_ORDERS, Statement.RETURN_GENERATED_KEYS))
		{	
			
			statement.setTimestamp(1, order.getOrderDate());
			statement.setInt(2, order.getRestaurantId());
			statement.setInt(3, order.getUserId());
			statement.setFloat(4, order.getTotalAmount());
			statement.setString(5, order.getPaymentMethod());
			statement.setString(6, order.getOrderStatus());
			statement.setString(7, order.getAddress());
			
			int affectedRows = statement.executeUpdate();
	        if (affectedRows == 0) {
	            throw new SQLException("Creating order failed, no rows affected.");
	        }

	        try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
	            if (generatedKeys.next()) {
	                orderId = generatedKeys.getInt(1);
	            }
	            else {
	            	throw new SQLException("Creating order failed, no ID obtained.");
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return orderId;
	}

	
	public void updateOrder(Order order) {
		
		try (Connection connection = DBConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(UPDATE_USER)) {

			statement.setFloat(1, order.getTotalAmount());
	            statement.setString(2, order.getPaymentMethod());
	            statement.setString(3, order.getOrderStatus());
	            statement.setString(4, order.getAddress());
	            statement.setInt(5, order.getOrderId());
	            
	            int res = statement.executeUpdate();
	            System.out.println(res);
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	public void deleteOrder(int orderId) {
		
		try (Connection connection = DBConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(DELETE_USER)) {

	            statement.setInt(1, orderId);
	            int res = statement.executeUpdate();
	            System.out.println(res);
	        }
		    catch (SQLException e) {
				e.printStackTrace();
			}
	}

	public List<Order> getAllOrders() {
		List<Order> list = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(GET_ALL_ORDERS);
             ResultSet res = statement.executeQuery()) 
        {
        	 
            while (res.next()) {
                list.add(printOrder(res));
            }
        } 
        
        catch (SQLException e) {
			e.printStackTrace();
		}
        return list;
	}

	private Order printOrder(ResultSet res) throws SQLException {
	
        int order_id = res.getInt("order_id");
        Timestamp order_date = res.getTimestamp("order_date");
        int restaurant_id = res.getInt("restaurant_id");
        int user_id = res.getInt("user_id");
        float total_amount = res.getFloat("total_amount");     
        String payment_method = res.getString("payment_method");
        String order_status = res.getString("order_status");
        String address = res.getString("address");

        return new Order(order_id, order_date, restaurant_id, user_id, total_amount, payment_method, order_status, address);
    }
}

