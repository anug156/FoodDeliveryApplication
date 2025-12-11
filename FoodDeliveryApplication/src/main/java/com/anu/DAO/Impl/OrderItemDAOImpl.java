package com.anu.DAO.Impl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.anu.model.OrderItem;
import com.anu.util.DBConnection;

public class OrderItemDAOImpl implements com.anu.DAO.OrderItemDAO {

    private static final String ADD_ORDER_ITEM =
        "INSERT INTO order_items (order_id, menu_id, quantity, total_amount) VALUES (?,?,?,?)";

    private static final String GET_ORDER_ITEM =
        "SELECT * FROM order_items WHERE order_item_id = ?";

    private static final String UPDATE_ORDER_ITEM =
        "UPDATE order_items SET quantity = ?, total_amount = ? WHERE order_item_id = ?";

    private static final String DELETE_ORDER_ITEM =
        "DELETE FROM order_items WHERE order_item_id = ?";

    private static final String GET_ALL_ORDER_ITEMS =
        "SELECT * FROM order_items";

    @Override
    public void addOrderItem(OrderItem orderItem) {
		 try (Connection connection = DBConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(ADD_ORDER_ITEM)) {

	            statement.setInt(1, orderItem.getOrderId());
	            statement.setInt(2, orderItem.getMenuId());
	            statement.setInt(3, orderItem.getQuantity());
	            statement.setFloat(4, orderItem.getTotalAmount());

	            statement.executeUpdate();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
		
	}

    @Override
    public OrderItem getOrderItem(int order_item_id) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(GET_ORDER_ITEM)) {

            statement.setInt(1, order_item_id);

            try (ResultSet res = statement.executeQuery()) {
                if (res.next()) {
                    return printOrderItem(res);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void updateOrderItem(int order_item_id) {
        // you CANNOT update without quantity + total, so you must fetch existing first
        OrderItem existing = getOrderItem(order_item_id);
        if (existing == null) return;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_ORDER_ITEM)) {

            statement.setInt(1, existing.getQuantity());
            statement.setFloat(2, existing.getTotalAmount());
            statement.setInt(3, order_item_id);

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int order_item_id) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_ORDER_ITEM)) {

            statement.setInt(1, order_item_id);
            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<OrderItem> getAllOrderItems() {
        List<OrderItem> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(GET_ALL_ORDER_ITEMS);
             ResultSet res = statement.executeQuery()) {

            while (res.next()) {
                list.add(printOrderItem(res));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    private OrderItem printOrderItem(ResultSet res) throws SQLException {
        return new OrderItem(
            res.getInt("order_item_id"),
            res.getInt("order_id"),
            res.getInt("menu_id"),
            res.getInt("quantity"),
            res.getFloat("total_amount")
        );
    }

	
}

