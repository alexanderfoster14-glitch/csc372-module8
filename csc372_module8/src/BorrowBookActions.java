import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BorrowBookActions implements ActionListener {
	
	private BorrowBookWindow borrowBookWindow;
	
	public BorrowBookActions(BorrowBookWindow borrowBookWindow) {
		this.borrowBookWindow = borrowBookWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == borrowBookWindow.borrowBookButton) {
			//Check if book ID is duplicate
			
			String id = borrowBookWindow.idTextArea.getText();
			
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
				//System.out.println("Book moved to Lending Inventory");
				//bookToBorrow.printBookInfo();
			    
			} catch (NumberFormatException error) {
				System.out.println("ID must contain valid integers.");
			} catch (IllegalArgumentException error) {
			    System.out.println(error.getMessage());
			}
			
		} else if (e.getSource() == borrowBookWindow.exitButton) {
			borrowBookWindow.dispose();		
		}
	}
	
}
