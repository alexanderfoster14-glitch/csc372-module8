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

		        Inventory inventory = new Inventory();

		        Book newBook = inventory.addBook(id, title, author, isbn, pageCount);

		        JOptionPane.showMessageDialog(addBookWindow,
		                "Book has been successfully added to inventory:\n"
		                + "Book ID: " + newBook.getId() + "\n"
		                + "Book Title: " + newBook.getTitle(),
		                "Book Added",
		                JOptionPane.INFORMATION_MESSAGE);

		    } catch (NumberFormatException error) {

		        JOptionPane.showMessageDialog(addBookWindow,
		                "Book ID and Page Count must contain valid integers.",
		                "Input Error",
		                JOptionPane.ERROR_MESSAGE);

		    } catch (IllegalArgumentException error) {

		        JOptionPane.showMessageDialog(addBookWindow,
		                error.getMessage(),
		                "Input Error",
		                JOptionPane.ERROR_MESSAGE);
		    }
		} else if (e.getSource() == addBookWindow.exitButton) {
			addBookWindow.dispose();		
		}
	}
	
}
