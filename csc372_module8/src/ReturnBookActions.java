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

			    Inventory inventory = new Inventory();

			    Book bookToReturn = inventory.returnBook(bookID);

			    JOptionPane.showMessageDialog(null,
			            "Book has been successfully returned:\n"
			            + "Book ID: " + bookToReturn.getId() + "\n"
			            + "Book Title: " + bookToReturn.getTitle() + "\n",
			            "Book Returned", JOptionPane.INFORMATION_MESSAGE);
			    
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
