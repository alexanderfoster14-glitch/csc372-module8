import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReturnBookActions implements ActionListener {
	
	private ReturnBookWindow returnBookWindow;
	
	public ReturnBookActions(ReturnBookWindow returnBookWindow) {
		this.returnBookWindow = returnBookWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == returnBookWindow.returnBookButton) {
			//Check if book ID is duplicate
			
			String id = returnBookWindow.idTextArea.getText();
			
			try {

			    if (id.trim().isEmpty()) {
			        throw new IllegalArgumentException("Book ID cannot be empty.");
			    }

				int bookID = Integer.parseInt(id);
				
				Book bookToBorrow = null;
				
				for (Book book : Library.LibraryInventory) {
				    if (book.getId() == bookID) {
				        bookToBorrow = book;
				        break;
				    }
				}
				
				if (bookToBorrow == null) {
				    throw new IllegalArgumentException("No book found with that ID.");
				}
				
				Library.LibraryInventory.remove(bookToBorrow);
				Library.LibraryLendingInventory.add(bookToBorrow);
				
				//Testing
				System.out.println("Book moved to Lending Inventory");
				bookToBorrow.printBookInfo();
			    
			} catch (NumberFormatException error) {
				System.out.println("ID must contain valid integers.");
			} catch (IllegalArgumentException error) {
			    System.out.println(error.getMessage());
			}
			
		}
	}
	
}
