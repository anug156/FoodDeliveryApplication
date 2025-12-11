package com.anu.model;

public class OrderItem {

	private int order_item_id;
    private int order_id;
    private int menu_id;
    private int quantity;
    private float total_amount;

    public OrderItem() {}

    public OrderItem(int order_item_id, int order_id, int menu_id, int quantity, float total_amount) {
        this.order_item_id = order_item_id;
        this.order_id = order_id;
        this.menu_id = menu_id;
        this.quantity = quantity;
        this.total_amount = total_amount;
    }

    public int getOrderItemId() {
        return order_item_id;
    }

    public void setOrderItemId(int order_item_id) {
        this.order_item_id = order_item_id;
    }

    public int getOrderId() {
        return order_id;
    }

    public void setOrderId(int order_id) {
        this.order_id = order_id;
    }

    public int getMenuId() {
        return menu_id;
    }

    public void setMenuId(int menu_id) {
        this.menu_id = menu_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

 
    public float getTotalAmount() {
        return total_amount;
    }

    public void setTotalAmount(float total_amount) {
        this.total_amount = total_amount;
    }

	@Override
	public String toString() {
		return "OrderItem [order_item_id=" + order_item_id + ", order_id=" + order_id + ", menu_id=" + menu_id
				+ ", quantity=" + quantity + ", total_amount=" + total_amount + "]";
	}
    
    
}
