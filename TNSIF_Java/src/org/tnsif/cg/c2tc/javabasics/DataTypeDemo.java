package org.tnsif.cg.c2tc.javabasics;

public class DataTypeDemo {

	
	public static void main(String[] args) {
		
		int orderID=101;
		double price=299.99;
		boolean isDelivered=false;
		char rating='A';
		float Deliverydistance=5.3f;
		long deliveryBoyMobile=9876534545L;
		byte deliverTime=45;
		short resturantID=12;
		
		//Non-Primitive
		String CustomerName="Anjali";
		String[] foodItems= {"Burger","Fries","Biryani"};
		System.out.println("Order Summary");
		System.out.println("Customer Name:" + CustomerName);
		System.out.println("OrderId:" +orderID);
		System.out.println("RestaurantId:" + resturantID);
		System.out.println("Delivery Boy Contact:" +deliveryBoyMobile);
		System.out.println("Food items:");
		for(String item:foodItems)
		{
			System.out.println(" _"+ item);
			
		}
         System.out.println("Total price "+price);
         System.out.println("Delivery Distance"+Deliverydistance);
         System.out.println("Expected Time :"+deliverTime);
         System.out.println("Is Delivered :"+isDelivered);
         System.out.println("Rating"+rating);
         
	}

}
