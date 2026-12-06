import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PrintAllBooksActions implements ActionListener {
	
	private PrintAllBooksWindow printAllBooksWindow;
	
	public PrintAllBooksActions(PrintAllBooksWindow printAllBooksWindow) {
		this.printAllBooksWindow = printAllBooksWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == printAllBooksWindow.exitButton) {
			printAllBooksWindow.dispose();		
		}
	}
	
}
