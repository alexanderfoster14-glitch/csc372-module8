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
				
				for (Book book : Library.LibraryInventory) {
				    if (book.getId() == bookID) {
				        throw new IllegalArgumentException("Book ID already exists.");
				    }
				}
				
				//BorrowedBook borrowedBook = new BorrowedBook(bookID, title, author, isbn, bookPageCount);
				
				//Library.LibraryInventory.add(newBook);
				
				//Testing
				System.out.println("Book borrowed");
				//borrowedBook.printBookInfo();
			    
			} catch (NumberFormatException error) {
				System.out.println("ID must contain valid integers.");
			} catch (IllegalArgumentException error) {
			    System.out.println(error.getMessage());
			}
			
		}
	}
	
}
