<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="java.util.List,com.anu.model.Menu"%> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu</title>
<link rel="stylesheet" href="menu.css">
</head>
<body>
   <h1 class="title">Our Menu</h1>
     
    <div class="menu-container">
    <% List<Menu> menuList = (List<Menu>) request.getAttribute("menuList"); 
    
    		for(Menu menu : menuList){
    %>
		<div class="menu-card">
			<img src="<%=menu.getImage()%>" alt="Food Image" />
			<h2><%=menu.getMenuName()%></h2>
			<p class="desc"><%=menu.getDescription()%></p>
			<p class="price">₹<%=menu.getPrice()%></p>

			<form action="cart" method="post">
			    <input type="hidden" name="action" value="add">
			    
				<input type="hidden" name="id" value="<%=menu.getMenuId()%>">
				<input type="hidden" name="name" value="<%=menu.getMenuName()%>">
                <input type="hidden" name="price" value="<%=menu.getPrice()%>">
				<input type="hidden" name="qty" value="1">
				<input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId()%>"><br> 
			
				<input type="submit" class="add-btn" value="Add To Cart">
			</form>
			
		</div>

		<%
		}
		%>  
   </div> 
   
  
</body>
</html>