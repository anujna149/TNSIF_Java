package org.tnsif.cg.c2tc.javabasics;

public class TypeCastingDemo {


	public static void main(String[] args) {
		int quantity=3;
		double pricePerItem=99.50;
		double totalPrice=quantity*pricePerItem;
		
		double discount=10.75;
		int roundedDiscount=(int)discount;
		double finalAmount=totalPrice-roundedDiscount;
		System.out.println("Online Shopping Summary");
		System.out.println("Items Bought:"+quantity);
		System.out.println("Price per item:"+pricePerItem);
		System.out.println("Total price:"+totalPrice);
		System.out.println("Discount:+discount");
		System.out.println("Rounded discount:"+roundedDiscount);
		System.out.println("Final Amount:"+finalAmount);
	}

}
