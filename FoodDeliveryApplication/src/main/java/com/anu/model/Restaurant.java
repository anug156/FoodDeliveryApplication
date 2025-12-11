package com.anu.model;

public class Restaurant {
	private int restaurant_id;
    private String restaurant_name;
    private String address;
    private float rating;
    private String cuisine;
    private String opening_time;
    private String closing_time;
    private int delivery_time;
    private String contact_number;
    private String image;
    private String description;
    
    public Restaurant() {
    }

    public Restaurant(int restaurant_id, String restaurant_name, String address, float rating, String cuisine,
                      String opening_time, String closing_time, int delivery_time, String contact_number,
                      String image, String description) {
        this.restaurant_id = restaurant_id;
        this.restaurant_name = restaurant_name;
        this.address = address;
        this.rating = rating;
        this.cuisine = cuisine;
        this.opening_time = opening_time;
        this.closing_time = closing_time;
        this.delivery_time = delivery_time;
        this.contact_number = contact_number;
        this.image = image;
        this.description = description;
    }

    

    public int getRestaurantId() {
        return restaurant_id;
    }

    public void setRestaurantId(int restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

    public String getRestaurantName() {
        return restaurant_name;
    }

    public void setRestaurantName(String restaurant_name) {
        this.restaurant_name = restaurant_name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public String getOpeningTime() {
        return opening_time;
    }

    public void setOpeningTime(String opening_time) {
        this.opening_time = opening_time;
    }

    public String getClosingTime() {
        return closing_time;
    }

    public void setClosingTime(String closing_time) {
        this.closing_time = closing_time;
    }

    public int getDeliveryTime() {
        return delivery_time;
    }

    public void setDeliveryTime(int delivery_time) {
        this.delivery_time = delivery_time;
    }

    public String getContactNumber() {
        return contact_number;
    }

    public void setContactNumber(String contact_number) {
        this.contact_number = contact_number;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

	@Override
	public String toString() {
		return "Restaurant [restaurant_id=" + restaurant_id + ", restaurant_name=" + restaurant_name + ", address="
				+ address + ", rating=" + rating + ", cuisine=" + cuisine + ", opening_time=" + opening_time
				+ ", closing_time=" + closing_time + ", delivery_time=" + delivery_time + ", contact_number="
				+ contact_number + ", image=" + image + ", description=" + description + "]";
	}
    
    
}










