package com.anu.model;

import java.util.HashMap;

public class Cart {

	private HashMap<Integer, CartItem> items = new HashMap<Integer, CartItem>();
	
//	items is your cart storage.
//
//	It stores items in key–value format:
//
//	Key → the menuId of the item
//
//	Value → the CartItem object
//
//	📌 Example:
//
//	Key: 5
//	Value: CartItem(menuId=5, name="Dosa", price=60, qty=2)
	
	
    public HashMap<Integer, CartItem> getItems() {
        return items;
    }
//Allows JSP/Servlet to access cart items.
    
    
    // ADD item
    public void addItem(CartItem item) {
        if (items.containsKey(item.getId())) {
        	
     //item.getId() = menuId

//If the cart already has that menuId, quantity must be increased.
        	
            CartItem existing = items.get(item.getId());
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
            
//            existing.getQuantity() → old quantity
//
//            item.getQuantity() → new quantity coming from servlet (usually 1)
//
//            New quantity = old qty + new qty
        } 
        else {
            items.put(item.getId(), item);
            //Adds a completely new CartItem into the cart
        }
    }

    // UPDATE quantity
    public void updateItem(int id, int quantity) {
    	
//    	This method needs two things:
//
//    		id → the menuId of the food item
//
//    		quantity → new updated quantity (example: 1 → 2)
    	
    	//come from the Servlet when you click the + button on the JSP page.
    	//updateItem(5, 2)
    	
        if (items.containsKey(id)) {
        	//Yes, 5 exists in HashMap.
            CartItem item = items.get(id);
//            CartItem(id=5, name="Paneer Butter", quantity=1)
            item.setQuantity(quantity);
            
            //CartItem(id=5, name="Paneer Butter", quantity=2)
        }
    }

    // REMOVE item
    public void removeItem(int id) {
        items.remove(id);
    }

    
   
   
}
