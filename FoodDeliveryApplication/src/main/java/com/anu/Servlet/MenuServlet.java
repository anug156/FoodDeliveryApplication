package com.anu.Servlet;

import java.io.IOException;
import java.util.List;

import com.anu.DAO.Impl.MenuDAOImpl;
import com.anu.model.Menu;
import com.anu.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurant_id"));

		 MenuDAOImpl menuImpl = new MenuDAOImpl();
		 List<Menu> menuList = menuImpl.getMenusByRestaurantId(restaurantId);

		 req.getSession().setAttribute("restaurant_id", restaurantId); 
//		  for (Menu menu : menuList) {
//				System.out.println(menu);   
//			}
         req.setAttribute("menuList", menuList);
		  
		  RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		  rd.forward(req, resp);
	}
}
