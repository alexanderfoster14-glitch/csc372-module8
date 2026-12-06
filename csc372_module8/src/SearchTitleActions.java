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
			    StringBuilder resultsText = new StringBuilder();
			    
			    if (searchResults.isEmpty()) {
			    	resultsText.append("No matching book found.");
			    } else {
			    	resultsText.append("Search results for: \"" + searchTitle + "\"\n\n");
			        for (Book book : searchResults) {
			        	resultsText.append("Book ID: " + book.getId() + "\n");
			        	resultsText.append("Title: " + book.getTitle() + "\n");
			        	resultsText.append("Author: " + book.getAuthor() + "\n");
			        	resultsText.append("ISBN: " + book.getIsbn() + "\n");
			        	resultsText.append("Page Count: " + book.getPageCount() + "\n");
			        	resultsText.append("-----------------------------\n");
			        }
			    }
			    
			    searchTitleWindow.searchResultsTextArea.setText(resultsText.toString());
			    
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
