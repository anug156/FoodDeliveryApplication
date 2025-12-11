package com.anu.model;



import java.sql.Timestamp;
import java.util.List;

public class Order {

    private int order_id;
    private int restaurant_id;  
    private int user_id;         
    private Timestamp order_date;
    private float total_amount;
    private String payment_method;
    private String order_status;
    private String address;
    private List<OrderItem> orderItems;
    
    private Restaurant restaurant;   
    private User user;               

  

    public Order() {
    }

    public Order( int restaurant_id, int user_id,Timestamp order_date,
                 float total_amount, String payment_method, String order_status,
                 String address) {

    
        this.restaurant_id = restaurant_id;
        this.user_id = user_id;
        this.order_date = order_date;
        this.total_amount = total_amount;
        this.payment_method = payment_method;
        this.order_status = order_status;
        this.address = address;
        this.restaurant = restaurant;
        this.user = user;
    }
    
    public Order(int order_id,Timestamp order_date,int restaurant_id, int user_id,
    		float total_amount, String payment_method, String order_status,
    		String address) {
    	
    	this.order_id = order_id;
    	this.restaurant_id = restaurant_id;
    	this.user_id = user_id;
    	this.total_amount = total_amount;
    	this.payment_method = payment_method;
    	this.order_status = order_status;
    	this.address = address;
    	
    }

    

    public int getOrderId() {
        return order_id;
    }

    public void setOrderId(int order_id) {
        this.order_id = order_id;
    }

    public Timestamp getOrderDate() {
        return order_date;
    }

    public void setOrderDate(Timestamp order_date) {
        this.order_date = order_date;
    }

    public int getRestaurantId() {
        return restaurant_id;
    }

    public void setRestaurantId(int restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

    public int getUserId() {
        return user_id;
    }

    public void setUserId(int user_id) {
        this.user_id = user_id;
    }

    public float getTotalAmount() {
        return total_amount;
    }

    public void setTotalAmount(float total_amount) {
        this.total_amount = total_amount;
    }

    public String getPaymentMethod() {
        return payment_method;
    }

    public void setPaymentMethod(String payment_method) {
        this.payment_method = payment_method;
    }

    public String getOrderStatus() {
        return order_status;
    }

    public void setOrderStatus(String order_status) {
        this.order_status = order_status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

	@Override
	public String toString() {
		return "Order [order_id=" + order_id + ", order_date=" + order_date + ", restaurant_id=" + restaurant_id
				+ ", user_id=" + user_id + ", total_amount=" + total_amount + ", payment_method=" + payment_method
				+ ", order_status=" + order_status + ", address=" + address + ", restaurant=" + restaurant + ", user="
				+ user + "]";
	}
    
    
    
}
