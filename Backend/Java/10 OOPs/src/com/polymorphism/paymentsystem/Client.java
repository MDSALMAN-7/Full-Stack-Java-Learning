package com.polymorphism.paymentsystem;


public class Client {
	public static void main(String[] args) {
		PaymetProcess paymetProcess = new PaymetProcess();
		
		// for the user#1, he/she selected payment method as a credit card
		CreditCardPayment cardPayment = new CreditCardPayment();
		
		paymetProcess.processPayment(cardPayment);
		
		// for the user#2, he/she selected payment method as a Net Banking card
		NetBankingPayment netBanking = new NetBankingPayment();
		
		paymetProcess.processPayment(netBanking);
	}
}
