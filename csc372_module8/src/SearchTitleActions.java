import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class SearchTitleActions implements ActionListener {
	
	private SearchTitleWindow searchTitleWindow;
	
	public SearchTitleActions(SearchTitleWindow searchTitleWindow) {
		this.searchTitleWindow = searchTitleWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == searchTitleWindow.searchTitleButton) {
			//Check if book ID is duplicate
			
			String searchTitle = searchTitleWindow.titleTextArea.getText();
			
			try {

			    if (searchTitle.trim().isEmpty()) {
			        throw new IllegalArgumentException("Book title search cannot be empty.");
			    }
				
			    Inventory inventory = new Inventory();
			    
			    ArrayList<Book> searchResults = inventory.searchByTitle(searchTitle.trim(), Library.LibraryInventory);
				
			    // Display the results
			    if (searchResults.isEmpty()) {
			    	System.out.println("No books found matching: \"" + searchTitle + "\"");
			    } else {
			    	System.out.println("Search results for: \"" + searchTitle + "\"");
			    	Inventory.printAll(searchResults);
			    }
			    
			} catch (IllegalArgumentException error) {
				//System.out.println(error.getMessage());
				JOptionPane.showMessageDialog(null,
						error.getMessage(),
						"Input Error",
						JOptionPane.ERROR_MESSAGE);
			}
			
		} else if (e.getSource() == searchTitleWindow.exitButton) {
			searchTitleWindow.dispose();		
		}
	}
	
}
