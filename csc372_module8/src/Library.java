import java.util.ArrayList;

public class Library {
	
	static ArrayList<Book> LibraryInventory = new ArrayList<>();
	static ArrayList<Book> LibraryLendingInventory = new ArrayList<>();
	
	public static void main(String[] args) {
		
		new PopulateTestInfo(LibraryInventory);
		
		new CreateMainWindow();
		
	}
}