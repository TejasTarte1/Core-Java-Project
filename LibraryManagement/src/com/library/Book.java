package com.library;

public class Book {
	int id;
	String title;
	String author;
	boolean isAvailable;
	
	Book(int id,String title,String author,boolean isAvailable){
		this.id=id;
		this.title=title;
		this.author=author;
		this.isAvailable=isAvailable;
		
	}
	
	public void showBook(){
		System.out.println(id+" | "+title+ "| "+author+ " | "+(isAvailable ? "Available":"Not Available"));
		
	}
	
	public static void main(String args[]) {
		
		
		
		
		
		
	}
}
