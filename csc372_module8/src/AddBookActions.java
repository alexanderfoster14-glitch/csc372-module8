import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class AddBookActions implements ActionListener {
	
	private AddBookWindow addBookWindow;
	
	public AddBookActions(AddBookWindow addBookWindow) {
		this.addBookWindow = addBookWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == addBookWindow.addBookButton) {
			
			String id = addBookWindow.idTextArea.getText();
			String title = addBookWindow.titleTextArea.getText();
			String author = addBookWindow.authorTextArea.getText();
			String isbn = addBookWindow.isbnTextArea.getText();
			String pageCount = addBookWindow.pageCountTextArea.getText();
			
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
				        throw new IllegalArgumentException("Book ID already exists in Inventory.");
				    }
				}
				
				for (Book book : Library.LibraryLendingInventory) {
				    if (book.getId() == bookID) {
				        throw new IllegalArgumentException("Book ID already exists in Lending Inventory.");
				    }
				}
				
				Book newBook = new Book(bookID, title, author, isbn, bookPageCount);
				
				Library.LibraryInventory.add(newBook);
				
				JOptionPane.showMessageDialog(null,
						"Book has been successfully added to inventory:\n"
						+ "Book ID: " + newBook.getId() + "\n"
						+ "Book Title: " + newBook.getTitle() + "\n",
						"Book Added", JOptionPane.INFORMATION_MESSAGE);
			    
			} catch (NumberFormatException error) {
				//System.out.println("ID and Page Count must contain valid integers.");
				JOptionPane.showMessageDialog(null,
			            error.getMessage(),
			            "Input Error",
			            JOptionPane.ERROR_MESSAGE);
			} catch (IllegalArgumentException error) {
			    //System.out.println(error.getMessage());
			    JOptionPane.showMessageDialog(null,
			            error.getMessage(),
			            "Input Error",
			            JOptionPane.ERROR_MESSAGE);
			}
			
		} else if (e.getSource() == addBookWindow.exitButton) {
			addBookWindow.dispose();		
		}
	}
	
}
