

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class Actions implements ActionListener{
	
	private CreateMainWindow window;
	
	public Actions(CreateMainWindow window) {
		this.window = window;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == window.addBookMenuItem) {
			new AddBookWindow();
		} else if (e.getSource() == window.borrowBookMenuItem) {
			
		} else if (e.getSource() == window.returnBookMenuItem) {
			
		} else if (e.getSource() == window.searchTitleMenuItem) {
			
		} else if (e.getSource() == window.printAllBooksMenuItem) {
			Inventory.printAll(Library.LibraryInventory);		
		}
		else if (e.getSource() == window.exitMenuItem) {
			System.exit(0);
		}
	}
}