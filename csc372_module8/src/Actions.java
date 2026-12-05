

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class Actions implements ActionListener{
	
	private CreateMainWindow mainWindow;
	private AddBookWindow addBookWindow;
	
	public Actions(CreateMainWindow mainWindow, AddBookWindow addBookWindow) {
		this.mainWindow = mainWindow;
		this.addBookWindow = addBookWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		//Menu buttons
		if (e.getSource() == mainWindow.addBookMenuItem) {
			new AddBookWindow(mainWindow);
		} else if (e.getSource() == mainWindow.borrowBookMenuItem) {
			
		} else if (e.getSource() == mainWindow.returnBookMenuItem) {
			
		} else if (e.getSource() == mainWindow.searchTitleMenuItem) {
			
		} else if (e.getSource() == mainWindow.printAllBooksMenuItem) {
			Inventory.printAll(Library.LibraryInventory);		
		} else if (e.getSource() == mainWindow.exitMenuItem) {
			System.exit(0);
		}
		
		//Pop-up window buttons
		else if (e.getSource() == addBookWindow.addBookButton) {
		}
		
	}
}