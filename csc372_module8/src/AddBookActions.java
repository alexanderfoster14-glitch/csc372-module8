import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddBookActions implements ActionListener {
	
	private AddBookWindow addBookWindow;
	
	public AddBookActions(AddBookWindow addBookWindow) {
		this.addBookWindow = addBookWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == addBookWindow.addBookButton) {
			//Do stuff
			//Check if book ID is duplicate
			//Add new Book to ArrayList
			Library.LibraryInventory.add(new Book());
			//Get and add ID
			//Get and add Title
			//Get and add Author
			//Get and add ISBN
			//Get and add Page Count
		}
	}
	
}
