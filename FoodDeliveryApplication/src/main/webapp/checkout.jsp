<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
 <link rel="stylesheet" href="checkout.css" />
</head>
<body>
   <div class="checkout-container">
      <h2>Checkout</h2>

      <!-- You can change the action to your servlet: checkout -->
      <form action = "checkout" method="post">

        <label>Full Name</label>
        <input type="text" name="fullName" placeholder="Enter your name" required />

        <label>Phone Number</label>
        <input type="tel" name="phone" placeholder="Enter phone number" required />

        <label>Address</label>
        <textarea name="address" placeholder="Enter delivery address" required></textarea>

        <label>Payment Method</label>
        <select name="paymentMethod" required>
          <option value="" disabled selected>Select Payment Method</option>
          <option value="upi">UPI</option>
          <option value="card">Card</option>
          <option value="cod">Cash on Delivery</option>
        </select>

        
        <button type="submit" class="place-order-btn">Place Order</button>
        
      </form>
    </div>
   
</body>
</html>