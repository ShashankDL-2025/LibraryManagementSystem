package book;

import java.util.Scanner;

public class Library {

	public static void main(String[] args) {
		 BookRegistration lib=new BookRegistration();
		 Scanner sc=new Scanner(System.in);
		 while(true)
		 {
			 System.out.println("\n1.Add the Book");
			 System.out.println("\n2.Remove the Book");
			 System.out.println("\n3.Search the Book");
			 System.out.println("\n4.Display the Book");
			 System.out.println("\n5.Exit");
			System.out.println("Enter your choice");
			 int ch=sc.nextInt();
			 sc.nextLine();
			 switch(ch) 
			 {
			 case 1:{
				 lib.addBook();
				 break;
			 }
			 case 2:
			 {
				 System.out.println("Enter the Isbn");
				 String isbn=sc.nextLine();
				 lib.removeBook(isbn);
				 break;
			 }
			 case 3:
			 {
				 System.out.println("Enter the Isbn");
				 String isbn=sc.nextLine();
				 Book b=lib.search(isbn);
				 if(b!=null) {
					System.out.println(b);
					
				 }
				 else
				 {
					 System.out.println("No Book Found");
				
				 }
				 break;
			 }
			case 4:{
				lib.Display();
				break;
				 
				 }
			case 5:{
				System.exit(0);
				break;
				 }
			default:{
				System.out.println("Please Enter Correct value1");
			 }
				 
			 }
				 
		 }
		  
		  

	}

}
