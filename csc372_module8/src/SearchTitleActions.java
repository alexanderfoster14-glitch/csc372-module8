import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
				
			    //Search functionality
				for (Book book : Library.LibraryInventory) {
					//Search method?

				}
				
				//if (bookToReturn == null) {
				//    throw new IllegalArgumentException("No borrowed book found with that ID.");
				//}
				
				//Testing
				//System.out.println("Book title found/not found");
				//bookToReturn.printBookInfo();
			    
			} catch (NumberFormatException error) {
				System.out.println("Title must contain valid characters.");
			} catch (IllegalArgumentException error) {
			    System.out.println(error.getMessage());
			}
			
		}
	}
	
}
