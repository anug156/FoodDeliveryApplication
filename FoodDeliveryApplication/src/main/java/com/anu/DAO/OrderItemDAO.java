package com.anu.DAO;


import java.util.List;

import com.anu.model.OrderItem;


public interface OrderItemDAO {

	void addOrderItem(OrderItem orderItem);
	OrderItem getOrderItem(int order_item_id);
	void updateOrderItem(int order_item_id);
	void deleteOrderItem(int order_item_id);
	List<OrderItem> getAllOrderItems();
}
