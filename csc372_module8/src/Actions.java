

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class Actions implements ActionListener{
	
	private CreateWindow window;
	
	public Actions(CreateWindow window) {
		this.window = window;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == window.addBookMenuItem) {
			
		} else if (e.getSource() == window.borrowBookButton) {
			
		} else if (e.getSource() == window.returnBookButton) {
			
		} else if (e.getSource() == window.searchBookTitleButton) {
			
		} else if (e.getSource() == window.printBooksButton) {
			
		}
		else if (e.getSource() == window.exitMenuItem) {
			System.exit(0);
		}
	}
}