import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class HelpWindow extends JFrame {
	JButton exitButton;
	JTextArea instructionsTextArea;
	
	public HelpWindow(CreateMainWindow mainWindow) {
		setTitle("Search for a book within the library's inventory");		//Set the frame's title
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);	//Set program to exit when the frame is closed
		
		setLayout(new GridBagLayout());
		
		//jPanel ---------------------------------------------
		JPanel jPanel = new JPanel(new GridBagLayout());
		
		//jPanel layout --------------------------------------
		GridBagConstraints panelConst = new GridBagConstraints();
		panelConst.gridx = 0;
		panelConst.gridy = 0;
		add(jPanel, panelConst);
		
		//Instructions ---------------------------------------------------
		instructionsTextArea = AddJTextArea.jTextArea(instructionsTextArea, jPanel, panelConst,
				"Select from the menu \"Options\".", false,
				0, 0, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		instructionsTextArea = AddJTextArea.jTextArea(instructionsTextArea, jPanel, panelConst,
				"Add Book: Select this option to add a new book to the library inventory.\n"
				+ "Every book must have a unique ID.", false,
				0, 1, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		instructionsTextArea = AddJTextArea.jTextArea(instructionsTextArea, jPanel, panelConst,
				"Borrow Book: Select this option to borrow an existing book from the library inventory.\n"
				+ "Inventory of borrowed books will be kept in a separate location.", false,
				0, 2, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		instructionsTextArea = AddJTextArea.jTextArea(instructionsTextArea, jPanel, panelConst,
				"Return Book: Select this option to return a borrowed book to the library.", false,
				0, 3, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		instructionsTextArea = AddJTextArea.jTextArea(instructionsTextArea, jPanel, panelConst,
				"Search by Title: Select this option to search for an existing library book.\n"
				+ "Search is not case sensitive."
				+ "Search results show borrowed books as a separate list.", false,
				0, 4, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		instructionsTextArea = AddJTextArea.jTextArea(instructionsTextArea, jPanel, panelConst,
				"Print all Books: Select this option to print the inventory of all books from the library.\n"
				+ "Search is not case sensitive.\n"
				+ "Search results show borrowed books as a separate list.", false,
				0, 5, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
				
		//Button to exit help window ------------------------------------
		exitButton = AddJButton.jButton(exitButton, new HelpActions(this), jPanel, panelConst,
				"Exit Help",
				0, 6, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//pack();				//Auto size the program to fit everything
		setSize(600, 400);
		setVisible(true);
	}
}
