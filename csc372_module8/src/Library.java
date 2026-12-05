import java.util.ArrayList;

public class Library {
	public static void main(String[] args) {
		//Create ArrayList for Inventory of type Book
		ArrayList<Book> Inventory = new ArrayList<>();
		
		new PopulateTestInfo(Inventory);
		
		new CreateWindow();
	}
}