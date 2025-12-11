package com.anu.Servlet;

import java.io.IOException;
import java.util.List;

import com.anu.DAO.Impl.RestaurantDAOImpl;
import com.anu.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurant")
public class RestaurantServlet extends HttpServlet{

	
	  @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		  RestaurantDAOImpl restaurantImpl = new RestaurantDAOImpl();
		  List<Restaurant> allRestaurants = restaurantImpl.getAllRestaurants();
		  
//		  for (Restaurant restaurant : allRestaurants) {
//			System.out.println(restaurant);   
//		}
		  
		  request.setAttribute("allRestaurants", allRestaurants);
		  
		  RequestDispatcher rd = request.getRequestDispatcher("restaurant.jsp");
		  rd.forward(request, response);
		  
		  
	}
}
