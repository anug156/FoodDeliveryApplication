package com.anu.Servlet;

import java.io.IOException;

import com.anu.DAO.Impl.UserDAOImpl;
import com.anu.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/calling RegisterServlet")
public class RegisterServlet extends HttpServlet{

	@Override
	  protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  	   
	  	  
	  	     String userName = request.getParameter("user_name");
	         String email = request.getParameter("email");
	         String phoneNo = request.getParameter("phone_number");
	         String password = request.getParameter("password");
	         String role = request.getParameter("role");
	         String address = request.getParameter("address");

	         User user = new User(userName, email, phoneNo, password, role, address);

	         UserDAOImpl userDAOImpl = new UserDAOImpl();
	         userDAOImpl.addUser(user);
	          
	         

	         response.sendRedirect("login.html");
	  }
}
