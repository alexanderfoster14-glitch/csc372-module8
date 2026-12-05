/*
Create an “Inventory” class which keeps track of total number of books and other inventory information.
	This Inventory class should have a Java ArrayList or LinkedList as a data structure to handle the database.
	Optionally, create a second ArrayList or LinkedList to track currently borrowed books.
	This class should have the following necessary methods:

	addBook()
		This method creates a new Book object and adds it to the main inventory.
		It can be implemented using either an ArrayList or LinkedList.

	borrowBook()
		This method handles the borrowing process by removing a book from the main inventory and adding it to the lending inventory.

	returnBook()
		This method processes book returns by moving the book from the lending inventory back to the main inventory.

	printAll()
		This method iterates over the book collection (ArrayList or LinkedList) and calls the printBookInfo()
			method from the Book class to display details of each book.

	searchByTitle(String title)
		method in the Inventory class.
		It should iterate through the book list and return all books with matching or partially matching titles (case-insensitive)

You may implement additional helper methods such as getMainInventoryCount()to retrieve the number of books available.
These methods can also assist in handling edge cases, such as when a user attempts to return a book even though no books have been lent out.
 */

import java.util.ArrayList;

public class Inventory {
	
	public void addBook() {
		
	}
	
	public void borrowBook() {
		
	}
	
	public void returnBook() {
		
	}
	
	public static void printAll(ArrayList<Book>arrayList) {
		for(Book book : arrayList) {
			book.printBookInfo();
		}
	}
	
	public ArrayList<Book> searchByTitle(String title, ArrayList<Book> Inventory) {
		ArrayList<Book> searchResults = new ArrayList<Book>();
		for (Book book : Inventory) {
			if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
	            searchResults.add(book);
	        }
		}
		return searchResults;
	}
	
	//Returns the size of a the ArrayList<Book>
	public int getMainInventoryCount(ArrayList<Book>arrayList) {
		return arrayList.size();
	}
	
}
