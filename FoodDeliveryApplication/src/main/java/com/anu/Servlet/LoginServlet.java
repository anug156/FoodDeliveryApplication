package com.anu.Servlet;

import java.io.IOException;

import com.anu.DAO.Impl.UserDAOImpl;

import com.anu.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callingLoginServlet")
public class LoginServlet extends HttpServlet{
    
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String email = request.getParameter("email");  

        String password = request.getParameter("password");

        UserDAOImpl dao = new UserDAOImpl();
        User user = dao.validateUser(email, password);

        if (user != null) {
        	HttpSession session = request.getSession();
        	session.setAttribute("user", user);
        	
        	response.sendRedirect("checkout");

        } else {
            response.sendRedirect("login-failed.html");
        }
	}
}
