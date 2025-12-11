package com.anu.Servlet;


import java.io.IOException;
import java.util.ArrayList;

import com.anu.model.Cart;
import com.anu.model.CartItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet { 
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession();

	    Cart cart = (Cart) session.getAttribute("cart");
	    


	    Integer oldRestaurantId = (Integer) session.getAttribute("oldRestaurantId");
	    

	    
	    int newRestaurantId = Integer.parseInt(request.getParameter("restaurantId"));
       
	    if (cart == null || oldRestaurantId != newRestaurantId) {
	    	
	    	cart = new Cart();
	    	
	        session.setAttribute("cart", cart);

	        
	        session.setAttribute("oldRestaurantId", newRestaurantId);
	    }
    
	    
	    String action = request.getParameter("action");
	    
	    if ("add".equals(action)) {
	        addItemTocart(request, cart);
	    }
	    else if ("update".equals(action)) {
	        updateItemIncart(request, cart);
	    }
	    else if ("remove".equals(action)) {
	        deleteItemFromcart(request, cart);
	    }

	    response.sendRedirect("cart.jsp");
	}


     

	private void addItemTocart(HttpServletRequest request, Cart cart) {

		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		float price = Float.parseFloat(request.getParameter("price"));
		int qty = Integer.parseInt(request.getParameter("qty"));
		int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));


		CartItem newItem = new CartItem(id, name, price, qty, restaurantId);

		cart.addItem(newItem);

	}
	


	private void updateItemIncart(HttpServletRequest request, Cart cart) {

		int id = Integer.parseInt(request.getParameter("id"));
		int qty = Integer.parseInt(request.getParameter("qty"));

		cart.updateItem(id, qty);

	}

	

	private void deleteItemFromcart(HttpServletRequest request, Cart cart) {

		int id = Integer.parseInt(request.getParameter("id"));

		cart.removeItem(id);
	}
	
}	