package com.library;

public class LibraryManager {
	
	
	Book books[]=new Book[50];
	int bookCount=0;
	
	
	void addBook(Book b) {
		books[bookCount]=b;
		bookCount++;
		System.out.println("books Added successfully");
		
	}
	
	public void displayAllBooks() {
		System.out.println("Available Books In Library");
		for(int i=0;i<bookCount;i++) {
			books[i].showBook();
		}
		
	}
	public Book findBook(int id) {
       for(int i=0;i<bookCount;i++) {
    	   if(books[i].id==id) {
    		   return books[i];
    	   }
       }
       return null;
	}
	public Book findBook(String title) {
		for(int i=0;i<bookCount;i++) {
			if(books[i].title.equalsIgnoreCase(title)) {
				return books[i];
			}
		}
      return null;
	}
	
	
	
	
	
	public static void main(String args[]) {
		
	}

}
