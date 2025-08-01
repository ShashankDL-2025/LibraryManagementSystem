package book;

import java.util.HashMap;
import java.util.Scanner;

public class BookRegistration {
	private HashMap<String,Book> hm=new HashMap<String,Book>();
	
	void addBook() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Isbn");
		String isbn=sc.nextLine();
		System.out.println("Enter the Author");
		String author=sc.nextLine();
		System.out.println("Enter the Title");
		String title=sc.nextLine();
		System.out.println("Enter the year");
		String year=sc.nextLine();
		Book b=new Book(isbn, author, title, year);
		if (!hm.containsKey(isbn)) {
			hm.put(isbn, b);
		}
		else {
			System.out.println("Book Already Exists");
		}
		
	}
void removeBook(String isbn) {
	if(hm.containsKey(isbn))
	{
			hm.remove(isbn);
			System.out.println("Book is removed");
	}
	else
	{
		System.out.println("No book Found");
	}
}
Book search(String isbn) {
	return hm.get(isbn);
	
}
void Display() {
	System.out.println(this.hm);
}
}



