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
			String title = borrowBookWindow.titleTextArea.getText();
			String author = borrowBookWindow.authorTextArea.getText();
			String isbn = borrowBookWindow.isbnTextArea.getText();
			String pageCount = borrowBookWindow.pageCountTextArea.getText();
			
			try {

			    if (id.trim().isEmpty()) {
			        throw new IllegalArgumentException("Book ID cannot be empty.");
			    }

			    if (title.trim().isEmpty()) {
			        throw new IllegalArgumentException("Book title cannot be empty.");
			    }

			    if (author.trim().isEmpty()) {
			        throw new IllegalArgumentException("Book author cannot be empty.");
			    }

			    if (isbn.trim().isEmpty()) {
			        throw new IllegalArgumentException("ISBN cannot be empty.");
			    }

			    if (pageCount.trim().isEmpty()) {
			        throw new IllegalArgumentException("Page count cannot be empty.");
			    }

				int bookID = Integer.parseInt(id);
				int bookPageCount = Integer.parseInt(pageCount);
				
				for (Book book : Library.LibraryInventory) {
				    if (book.getId() == bookID) {
				        throw new IllegalArgumentException("Book ID already exists.");
				    }
				}
				
				BorrowedBook borrowedBook = new BorrowedBook(bookID, title, author, isbn, bookPageCount);
				
				//Library.LibraryInventory.add(newBook);
				
				//Testing
				System.out.println("Book borrowed");
				borrowedBook.printBookInfo();
			    
			} catch (NumberFormatException error) {
				System.out.println("ID and Page Count must contain valid integers.");
			} catch (IllegalArgumentException error) {
			    System.out.println(error.getMessage());
			}
			
		}
	}
	
}
