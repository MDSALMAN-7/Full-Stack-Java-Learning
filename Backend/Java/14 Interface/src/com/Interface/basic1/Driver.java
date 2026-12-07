package com.Interface.basic1;

public class Driver {
	public static void main(String[] args) {
		// we are not be able to create object of interface
		// but interface can rrefer of object child class
		
		IDiscount discount = new FlightBooking();
		System.out.println(discount.calculateDiscount(1234,10));
		
	}
}
