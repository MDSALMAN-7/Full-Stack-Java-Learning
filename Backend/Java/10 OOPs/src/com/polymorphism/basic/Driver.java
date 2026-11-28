package com.polymorphism.basic;

class User{
	
}

class AdminUser extends User{
	
}

class FinanceUser extends AdminUser{
	
}

public class Driver {
	User u1 = new User();
	
	AdminUser au1 = new AdminUser();
	
	User au2 = new AdminUser();
	
	Object au3 = new FinanceUser();
	
	AdminUser au = (AdminUser) new User();
}
