

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class Actions implements ActionListener{
	
	private CreateMainWindow mainWindow;
	
	public Actions(CreateMainWindow mainWindow) {
		this.mainWindow = mainWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		//Menu buttons
		if (e.getSource() == mainWindow.addBookMenuItem) {
			new AddBookWindow(mainWindow);
		} else if (e.getSource() == mainWindow.borrowBookMenuItem) {
			new BorrowBookWindow(mainWindow);
		} else if (e.getSource() == mainWindow.returnBookMenuItem) {
			new ReturnBookWindow(mainWindow);
		} else if (e.getSource() == mainWindow.searchTitleMenuItem) {
			new SearchTitleWindow(mainWindow);
		} else if (e.getSource() == mainWindow.printAllBooksMenuItem) {
			//Inventory.printAll(Library.LibraryInventory);
			new PrintAllBooksWindow(mainWindow);
		} else if (e.getSource() == mainWindow.exitMenuItem) {
			System.exit(0);
		} else if (e.getSource() == mainWindow.helpMenuItem) {
			new HelpWindow(mainWindow);
		}
		
	}
}