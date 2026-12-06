import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class PrintAllBooksWindow extends JFrame {
	JLabel titleLabel;
	JTextArea titleTextArea;
	JButton searchTitleButton;
	JTextArea instructionsTextArea;
	JLabel searchResultsLabel;
	JTextArea searchResultsTextArea;
	JButton exitButton;
	
	public PrintAllBooksWindow(CreateMainWindow mainWindow) {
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
				"Full library inventory listed below", false,
				0, 0, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Library Inventory ---------------------------------------------------
		titleLabel = AddJLabel.jLabel(titleLabel, jPanel, panelConst,
				"Library Inventory: ",
				0, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		titleTextArea = AddJTextArea.jTextArea(titleTextArea, jPanel, panelConst,
				"Enter book title here", true,
				0, 2, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Library Borrowed Inventory ---------------------------------------------------
		titleLabel = AddJLabel.jLabel(titleLabel, jPanel, panelConst,
				"Library Borrowed Inventory: ",
				0, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		titleTextArea = AddJTextArea.jTextArea(titleTextArea, jPanel, panelConst,
				"Enter book title here", true,
				0, 4, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Button to exit print all books window ------------------------------------
		exitButton = AddJButton.jButton(exitButton, new PrintAllBooksActions(this), jPanel, panelConst,
				"Exit Inventory Window",
				0, 5, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//pack();				//Auto size the program to fit everything
		setSize(600, 400);
		setVisible(true);
	}
}
