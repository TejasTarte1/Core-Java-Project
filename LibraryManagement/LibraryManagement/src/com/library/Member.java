package com.library;

public class Member extends User {
	String memberId;
	
	Member(String name,int age,String memberId)
	{
		super(name,age);
		this.memberId=memberId;	
	}
	

	void showUserInfo() {
		System.out.println("Member Information in Library");
		System.out.println("Library Name:"+libraryName);
		System.out.println("Member Name:"+name);
		System.out.println("Member Age:"+age);
		System.out.println("MemberShipId:"+memberId);
	}
	
	String membershipType() {
		return "Regular Membership";
	}
	
	void searchBook(String title) {
		System.out.println("Search Book by its Title:"+title);
	}
	
	void searchBook(int id) {
		System.out.println("Search Book by its Id:"+id);
		
	}
	public void borrowBook(Book b) {
		
		if(b==null) {
			System.out.println("Book not found");
			return;
		}
		if(b.isAvailable) {
			b.isAvailable=false;
			System.out.println("Book Borrowed Successfully");
		}
		else {
			System.out.println("Book Not Available");
		}
		
	}
	public static void main(String args[]) {
		
		
	
	}

}
