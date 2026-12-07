package com.Interface.basic1;

public class FlightBooking implements IDiscount {
	@Override
	public int calculateDiscount(int amount, int rate) {
		int finalFare = amount - (amount*rate)/100;
		return finalFare;
	}

	@Override
	public int calculateDiscountTax(int tax) {
		// TODO Auto-generated method stub
		return 0;
	}
}
