package com.anu.Servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.anu.DAO.Impl.OrderDAOImpl;
import com.anu.DAO.Impl.OrderItemDAOImpl;
import com.anu.model.Cart;
import com.anu.model.CartItem;
import com.anu.model.Order;
import com.anu.model.OrderItem;
import com.anu.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class OrderServlet extends HttpServlet{
    
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		
		Cart cart = (Cart) session.getAttribute("cart");
		User user = (User)session.getAttribute("user");
		
		Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");
		
		
		
		if(user == null) {
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.forward(req,resp);
			return;
		}
		
		if(cart != null && !cart.getItems().isEmpty()) {
			
			
			String address = req.getParameter("address");
			String paymentMethod = req.getParameter("paymentMethod");
			
			Order order = new Order();
			
			
			
			order.setUserId(user.getUserId());
			order.setRestaurantId(restaurantId);
			order.setOrderDate(new Timestamp(System.currentTimeMillis()));
			order.setAddress(address);
			order.setPaymentMethod(paymentMethod);
			order.setOrderStatus("placed");
			
			float totalAmount = (float) session.getAttribute("totalPrice");
			order.setTotalAmount(totalAmount);
			
			
			OrderDAOImpl orderDAOImpl = new OrderDAOImpl();
			
			int order_id = orderDAOImpl.addOrder(order);
			
		
		
			OrderItemDAOImpl orderItemDAOImpl = new OrderItemDAOImpl();
			
		for(CartItem item : cart.getItems().values()) {
			OrderItem orderItem = new OrderItem();
			
			int itemId = item.getId();
			int quantity = item.getQuantity();
			float itemTotalAmount = item.getTotal();
			 
			
			
			orderItem.setOrderId(order_id);
			orderItem.setMenuId(itemId);
			orderItem.setQuantity(quantity);
			orderItem.setTotalAmount(itemTotalAmount);
			
			orderItemDAOImpl.addOrderItem(orderItem);
		}
		
	session.removeAttribute("cart");

           
           resp.sendRedirect("orderConfirm.html");
		}  
		
		else {
            resp.sendRedirect("cart.jsp");
            return;
        }
	}
}
