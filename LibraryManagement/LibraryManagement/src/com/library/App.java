package com.library;

import java.util.Scanner;

public class App {
		
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		
		LibraryManager lm=new LibraryManager();
		lm.addBook(new Book(1,"Core Java","james thomas",true));
		lm.addBook(new Book(2,"Python","thomas wells",true));
		lm.addBook(new Book(3,"English","james Marshell",true));
		lm.addBook(new Book(4,"Dot Net","Mark jaminson",true));
		lm.addBook(new Book(5,"Javascript","Mitchell Johnson",true));
		
		System.out.println("\nEnter Member Details");
		System.out.print("Enter member Name:");
		String name=sc.nextLine();
		System.out.print("Enter member age:");
		int age=sc.nextInt();
		System.out.print("Member Id:");
		String memberId=sc.next();
		
		Member m1=new Member(name,age,memberId);
		
		m1.showUserInfo();
		System.out.println("Membership Type:"+m1.membershipType());
		
		while(true) {
		    System.out.println("Library Menu");
		    System.out.println("1.Add Book");
		    System.out.println("2.Search Book");
		    System.out.println("3.Borrow Book");
		    System.out.println("4.Show all Books");
		    System.out.println("5.Exit ");
		    
		    System.out.println("Enter your choice");
		    int choice=sc.nextInt();
		    
		    if(choice==1) {
		        System.out.println("Enter Book Id");
		        int id=sc.nextInt();
		        sc.nextLine();
		        System.out.println("Enter Book Title");
		        String title=sc.nextLine();
		        System.out.println("Enter Book Author");
		        String author=sc.nextLine();
		        
		        lm.addBook(new Book(id,title,author,true));
		    }
		    else if(choice==2) {
		        System.out.println("\nSearch By:");
		        System.out.println("1.ID");
		        System.out.println("2.Title");
		        int ch = sc.nextInt();

		        if(ch==1) {
		            System.out.print("Enter Id: ");
		            int id1=sc.nextInt();
		            m1.searchBook(id1);
		            Book b=lm.findBook(id1);
		            if(b!=null) {
		                System.out.println("Book Found");
		                b.showBook();
		            } else {
		                System.out.println("Book not found");
		            }
		        }
		        else {
		            sc.nextLine();
		            System.out.print("Enter Title: ");
		            String title=sc.nextLine();
		            m1.searchBook(title);
		            Book b=lm.findBook(title);
		            if(b!=null) {
		                System.out.println("Book Found");
		                b.showBook();
		            } else {
		                System.out.println("Book not found");
		            }
		        }
		    }
		    else if(choice==3) {
		        System.out.println("Enter Book Id to borrow");
		        int id=sc.nextInt();
		        Book b=lm.findBook(id);
		        
		        if(b!=null) {
		            m1.borrowBook(b);
		        }
		        else {
		            System.out.println("Book not found");
		        }
		    }
		    else if(choice==4) {
		        lm.displayAllBooks();   
		    }
		    else if(choice==5) {
		        System.out.println("Exit");
		        break;
		    }
		    else {
		        System.out.println("Invalid Choice!");
		    }
		}

		sc.close();
	}

}
