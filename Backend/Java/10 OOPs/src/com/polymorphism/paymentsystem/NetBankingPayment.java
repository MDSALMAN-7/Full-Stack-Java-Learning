package com.polymorphism.paymentsystem;

public class NetBankingPayment extends Payment{
	@Override
	public void doPayment() {
		System.out.println("NetBankingPayment.doPayment()... NetBankingPayment");
	}
}
