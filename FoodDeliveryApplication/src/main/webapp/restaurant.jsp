<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.util.List,com.anu.model.Restaurant"%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurant</title>
<link rel="stylesheet" href="restaurant.css" />
</head>
<body>
   
   
  <div class="page-header">
      <h1 class="title">Restaurants in Banglore</h1>
      <div class="auth-links">
        <a href="login.html" class="auth-link">Login</a>
        <a href="Register.html" class="auth-link">Register</a>
      </div>
    </div>
   
   <div class="container">
   <%
   List<Restaurant> allRestaurants = (List<Restaurant>)request.getAttribute("allRestaurants");
   for(Restaurant restaurant : allRestaurants){
   %>
		<a href="menu?restaurant_id=<%= restaurant.getRestaurantId() %>">
		 <div class="card">
			 <img src="<%=restaurant.getImage() %>" alt="RestaurantImg" />
			 <h2><%=restaurant.getRestaurantName() %></h2>
			 <p><%=restaurant.getDescription() %></p>
			 <div class="details">
				<span><%=restaurant.getDeliveryTime() %>mins</span> 
				<span class="rating">⭐ <%=restaurant.getRating() %></span>
			 </div>
			 <p class="address"><%=restaurant.getAddress() %></p>
		</div> 
		</a>  
		<%}%>
		</div> 
</body>
</html>