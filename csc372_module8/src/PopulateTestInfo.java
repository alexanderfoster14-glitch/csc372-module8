import java.util.ArrayList;

public class PopulateTestInfo {
	
	ArrayList<Book> Inventory;
	
	PopulateTestInfo(ArrayList<Book> Inventory) {
		this.Inventory = Inventory;
		
		//Book #1
		Inventory.add(new Book());
		Inventory.get(0).id = 100000001;
		Inventory.get(0).title = "Test book 1";
		Inventory.get(0).author = "Test Author 1";
		Inventory.get(0).isbn = 1234567891;
		Inventory.get(0).pageCount = 101;
		
		//Book #2
		Inventory.add(new Book());
		Inventory.get(0).id = 100000002;
		Inventory.get(0).title = "Test book 2";
		Inventory.get(0).author = "Test Author 2";
		Inventory.get(0).isbn = 1234567892;
		Inventory.get(0).pageCount = 102;
		
		//Book #3
		Inventory.add(new Book());
		Inventory.get(0).id = 100000003;
		Inventory.get(0).title = "Test book 3";
		Inventory.get(0).author = "Test Author 3";
		Inventory.get(0).isbn = 1234567893;
		Inventory.get(0).pageCount = 103;
		
		//Book #4
		Inventory.add(new Book());
		Inventory.get(0).id = 100000004;
		Inventory.get(0).title = "Test book 4";
		Inventory.get(0).author = "Test Author 4";
		Inventory.get(0).isbn = 1234567894;
		Inventory.get(0).pageCount = 104;
		
		//Book #5
		Inventory.add(new Book());
		Inventory.get(0).id = 100000005;
		Inventory.get(0).title = "Test book 5";
		Inventory.get(0).author = "Test Author 5";
		Inventory.get(0).isbn = 1234567895;
		Inventory.get(0).pageCount = 105;
		
		//Book #6
		Inventory.add(new Book());
		Inventory.get(0).id = 100000006;
		Inventory.get(0).title = "Test book 6";
		Inventory.get(0).author = "Test Author 6";
		Inventory.get(0).isbn = 1234567896;
		Inventory.get(0).pageCount = 106;
		
		//Book #7
		Inventory.add(new Book());
		Inventory.get(0).id = 100000007;
		Inventory.get(0).title = "Test book 7";
		Inventory.get(0).author = "Test Author 7";
		Inventory.get(0).isbn = 1234567897;
		Inventory.get(0).pageCount = 107;
		
		//Book #8
		Inventory.add(new Book());
		Inventory.get(0).id = 100000008;
		Inventory.get(0).title = "Test book 8";
		Inventory.get(0).author = "Test Author 8";
		Inventory.get(0).isbn = 1234567898;
		Inventory.get(0).pageCount = 108;
		
		//Book #9
		Inventory.add(new Book());
		Inventory.get(0).id = 100000009;
		Inventory.get(0).title = "Test book 9";
		Inventory.get(0).author = "Test Author 9";
		Inventory.get(0).isbn = 1234567899;
		Inventory.get(0).pageCount = 109;
		
		//Book #10
		Inventory.add(new Book());
		Inventory.get(0).id = 100000010;
		Inventory.get(0).title = "Test book 10";
		Inventory.get(0).author = "Test Author 10";
		Inventory.get(0).isbn = 1234567900;
		Inventory.get(0).pageCount = 110;
		
	}
}
