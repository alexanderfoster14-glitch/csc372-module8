import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddBookActions implements ActionListener {
	
	private AddBookWindow addBookWindow;
	
	public AddBookActions(AddBookWindow addBookWindow) {
		this.addBookWindow = addBookWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == addBookWindow.addBookButton) {
			//Check if book ID is duplicate
			
			String id = addBookWindow.idTextArea.getText();
			String title = addBookWindow.titleTextArea.getText();
			String author = addBookWindow.authorTextArea.getText();
			String isbn = addBookWindow.isbnTextArea.getText();
			String pageCount = addBookWindow.pageCountTextArea.getText();
		
			int bookID = Integer.parseInt(id);
			int bookPageCount = Integer.parseInt(pageCount);
			
			Book newBook = new Book(bookID, title, author, isbn, bookPageCount);
		
			Library.LibraryInventory.add(newBook);
			
			//Testing
			System.out.println("New book added");
			newBook.printBookInfo();
		}
	}
	
}
