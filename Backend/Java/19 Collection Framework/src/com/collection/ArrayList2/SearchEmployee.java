package com.collection.ArrayList2;

import java.util.ArrayList;
import java.util.Scanner;

public class SearchEmployee {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ArrayList<String> employee = new ArrayList<String>();
		
		employee.add("Kamdev");
		employee.add("Abhisek");
		employee.add("Vivek");
		employee.add("Kamran");
		employee.add("Shamsuddin");
		
		System.out.println("Enter name : ");
		String name = sc.nextLine();
		
		boolean found = false;
		
		for(int i=0; i<employee.size(); i++) {
			if(employee.get(i).equals(name)) {
				System.out.println("Employee found : ");
				found = true;
				break;
			}
			
		}
		if(found == false) {
			System.out.println("Employee not found");
		}
		
		sc.close();
		
	}
}
