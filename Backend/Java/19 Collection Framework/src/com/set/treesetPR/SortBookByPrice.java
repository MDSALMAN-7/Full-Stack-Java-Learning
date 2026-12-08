package com.set.treesetPR;

import java.util.TreeSet;

class Book implements Comparable<Book>{
	int id;
	String title;
	double price;
	public Book(int id, String title, double price) {
		super();
		this.id = id;
		this.title = title;
		this.price = price;
	}
	
	@Override
	public int compareTo(Book o) {
		// TODO Auto-generated method stub
		return Double.compare(this.price, o.price) + Integer.compare(this.id, o.id) + this.title.compareTo(o.title);
	}
	

}

public class SortBookByPrice {
	public static void main(String[] args) {
		Book book1 = new Book(111, "Games Of the Thrones", 5499.00);
		Book book2 = new Book(113, "Rich Dad", 1299.00);
		Book book3 = new Book(113, "Poor Dad", 499.00);
		
		TreeSet<Book> books = new TreeSet<Book>();
		books.add(book1);
		books.add(book2);
		books.add(book3);
		
		for (Book book : books) {
			System.out.println(book.price);
		}
		
		System.out.println(books.size());
	}
}
