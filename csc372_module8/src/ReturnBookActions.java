import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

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
				
				Book bookToReturn = null;
				
				for (Book book : Library.LibraryLendingInventory) {
					if (book.getId() == bookID) {
						bookToReturn = book;
						break;
					}
				}
				
				if (bookToReturn == null) {
					throw new IllegalArgumentException("No borrowed book found with that ID.");
				}
				
				Library.LibraryInventory.add(bookToReturn);
				Library.LibraryLendingInventory.remove(bookToReturn);
				
				JOptionPane.showMessageDialog(null,
						"Book successfully returned:\n"
						+ "Book ID: " + bookToReturn.getId() + "\n"
						+ "Book Title: " + bookToReturn.getTitle() + "\n",
						"Book Borrowed", JOptionPane.INFORMATION_MESSAGE);
			    
			} catch (NumberFormatException error) {
				//System.out.println("ID must contain valid integers.");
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
			
		} else if (e.getSource() == returnBookWindow.exitButton) {
			returnBookWindow.dispose();		
		}
	}
	
}
