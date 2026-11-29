package com.polymorphism.paymentsystem;

public class PaymetProcess {  // can accept any type to payment
	public void processPayment(Payment payment) {
		payment.doPayment();  // here polymorphism happend here we getting the data from the webpage
	}
}
