import java.util.ArrayList;

public class Library {
	
	static ArrayList<Book> LibraryInventory = new ArrayList<>();
	
	public static void main(String[] args) {
		//Create ArrayList for Inventory of type Book
		//ArrayList<Book> LibraryInventory = new ArrayList<>();
		new PopulateTestInfo(LibraryInventory);
		
		new CreateMainWindow();
	}
}