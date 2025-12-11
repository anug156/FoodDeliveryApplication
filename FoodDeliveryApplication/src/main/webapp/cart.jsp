<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>
<link rel="stylesheet" href="cart.css" />
</head>
<body>
<%@ page import="java.util.*,com.anu.model.Cart,com.anu.model.CartItem"%>

<h1 class="title">Your Cart</h1>


<%
    Cart cart = (Cart) session.getAttribute("cart");
   if (cart == null || cart.getItems().isEmpty()) {
%>

	<h3>Your cart is empty</h3>

<% 
    }
    else {
    	
      float grandTotal = 0;
      
%>
       <div class="cart-container">
 
<%
       for (CartItem item : cart.getItems().values()) {   
       grandTotal += item.getTotal();
%>

      <div class="cart-item">
      
          <div class="item-details">
			 <h3><%= item.getName() %></h3>
			 <p>₹<%= item.getPrice() %></p>
		  </div>
   

		<!-- Quantity Update -->

			<form action="cart" method="post" class="quantity-box">
			
             
				<input type="hidden" name="action" value="update"> 
				<input type="hidden" name="restaurantId"value="<%=item.getRestaurantId()%>"> 
				<input type="hidden" name="id" value="<%=item.getId()%>">

              
               
				<button type="submit" name="qty"  class="qty-btn"
					value="<%=item.getQuantity() - 1%>" 
					<%=item.getQuantity() == 1 ? "disabled" : ""%>>-</button>
                
				
				<span><%=item.getQuantity()%></span>
                  
				  
				<button type="submit" name="qty" class="qty-btn"
					value="<%=item.getQuantity() + 1%>">+</button>
					
					
			</form>




			<!-- Remove -->

			<form action="cart" method="post">
				<input type="hidden" name="action" value="remove"> 
				
				<input type="hidden" name="restaurantId" value="<%= item.getRestaurantId() %>">
				<input type="hidden" name="id" value="<%= item.getId() %>">
				<button type="submit" class="btn remove-btn">Remove</button>
			</form>

	</div>

<%
     } //end of for loop
     
       session.setAttribute("totalPrice", grandTotal);  
%>

 </div>

	<!-- Grand Total -->
	<p class="grand-total" name = "totalPrice">
		Grand Total: ₹
		<%= grandTotal %></p>
		
  <!-- add more items and  Checkout Button s) -->
	<div  class="cart-actions">
		<a href="menu?restaurant_id=<%= session.getAttribute("restaurant_id") %>" class="add-more-btn">
		 Add More Items </a> 
		<a href="checkout.jsp" class="checkout-btn"> Proceed to Checkout </a>
	</div>

	<%
	} //end of else
	%>

</body>
</html>