package main;

import java.sql.Timestamp;

import com.anu.DAO.Impl.OrderDAOImpl;
import com.anu.model.Order;

public class Launch {
   public static void main(String[] args) {
	
	   OrderDAOImpl dao = new OrderDAOImpl();
	    Order o = new Order();
	    o.setOrderDate(new Timestamp(System.currentTimeMillis()));
	    o.setRestaurantId(1);
	    o.setUserId(1);
	    o.setTotalAmount(100);
	    o.setPaymentMethod("COD");
	    o.setOrderStatus("placed");
	    o.setAddress("Test address");

	    System.out.println("Order ID = " + dao.addOrder(o));
  }
}
