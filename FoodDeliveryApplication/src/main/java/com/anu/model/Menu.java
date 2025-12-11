package com.anu.model;

public class Menu {

	private int menu_id;
    private String menu_name;
    private String category;
    private float price;
    private int is_available;
    private String description;
    private String image;     
    private int restaurant_id;

    public Menu() {}

    public Menu(int menu_id, String menu_name, String category, float price, 
                int is_available, String description, String image, int restaurant_id) {
        this.menu_id = menu_id;
        this.menu_name = menu_name;
        this.category = category;
        this.price = price;
        this.is_available = is_available;
        this.description = description;
        this.image = image;
        this.restaurant_id = restaurant_id;
    }

    public int getMenuId() {
        return menu_id;
    }

    public void setMenuId(int menu_id) {
        this.menu_id = menu_id;
    }

    public String getMenuName() {
        return menu_name;
    }

    public void setMenuName(String menu_name) {
        this.menu_name = menu_name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getIsAvailable() {
        return is_available;
    }

    public void setIsAvailable(int is_available) {
        this.is_available = is_available;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getRestaurantId() {
        return restaurant_id;
    }

    public void setRestaurantId(int restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

	@Override
	public String toString() {
		return "Menu [menu_id=" + menu_id + ", menu_name=" + menu_name + ", category=" + category + ", price=" + price
				+ ", is_available=" + is_available + ", description=" + description + ", image=" + image
				+ ", restaurant_id=" + restaurant_id + "]";
	}
    
    
}
