import java.util.ArrayList;

public class Library {
	
	static ArrayList<Book> LibraryInventory = new ArrayList<>();
	
	public static void main(String[] args) {
		//Create ArrayList for Inventory of type Book
		
		new PopulateTestInfo(LibraryInventory);
		
		new CreateWindow();
	}
}