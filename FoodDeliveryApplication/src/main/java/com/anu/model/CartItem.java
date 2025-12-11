package com.anu.model;

public class CartItem {

	private int id;
    private String name;
    private float price;
    private int quantity;
    private int restaurantId;
    
    public CartItem() {}

    public CartItem(int id, String name, float price, int quantity,int restaurantId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.restaurantId = restaurantId;
    }
    public CartItem(int id, String name, float price, int quantity) {
    	this.id = id;
    	this.name = name;
    	this.price = price;
    	this.quantity = quantity;
    }
    public CartItem(String name, float price, int quantity) {
    	
    	this.name = name;
    	this.price = price;
    	this.quantity = quantity;
    }

    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }
    public void setPrice(float price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

   
    public float getTotal() {
        return price * quantity;
    }

	@Override
	public String toString() {
		return "CartItem [id=" + id + ", name=" + name + ", price=" + price + ", quantity=" + quantity
				+ ", restaurantId=" + restaurantId + "]";
	}

	
    
    
}
