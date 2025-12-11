package com.anu.DAO;


import java.util.List;

import com.anu.model.Order;

public interface OrdersDAO {
	Order getOrder(int orderId);
	int addOrder(Order order);
	void updateOrder(Order order);
	void deleteOrder(int orderId);
    List<Order> getAllOrders();
}
