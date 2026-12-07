package com.Interface.basic1;

public class BusBooking implements IDiscount {
	public int calculateDiscount(int amount, int rate) {
		return amount;
	}

	@Override
	public int calculateDiscountTax(int tax) {
		// TODO Auto-generated method stub
		return 0;
	}
}
