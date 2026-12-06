import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class AddBookWindow extends JFrame {
	JLabel idLabel;
	JTextArea idTextArea;
	JButton addBookButton;
	JTextArea instructionsTextArea;
	JLabel titleLabel;
	JTextArea titleTextArea;
	JLabel authorLabel;
	JTextArea authorTextArea;
	JLabel isbnLabel;
	JTextArea isbnTextArea;
	JLabel pageCountLabel;
	JTextArea pageCountTextArea;
	JButton exitButton;
	
	public AddBookWindow(CreateMainWindow mainWindow) {
		setTitle("Add a New Book to the Library");		//Set the frame's title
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
		instructionsTextArea = AddJTextArea.jTextArea(idTextArea, jPanel, panelConst,
				"Enter book information in fields below", false,
				0, 0, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//ID Information ---------------------------------------------------
		idLabel = AddJLabel.jLabel(idLabel, jPanel, panelConst,
				"ID: ",
				0, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		idTextArea = AddJTextArea.jTextArea(idTextArea, jPanel, panelConst,
				"Enter book id here", true,
				1, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Title Information ---------------------------------------------------
		titleLabel = AddJLabel.jLabel(titleLabel, jPanel, panelConst,
				"Title: ",
				0, 2, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		titleTextArea = AddJTextArea.jTextArea(titleTextArea, jPanel, panelConst,
				"Enter book title here", true,
				1, 2, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Author Information ---------------------------------------------------
		authorLabel = AddJLabel.jLabel(authorLabel, jPanel, panelConst,
				"Author: ",
				0, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		authorTextArea = AddJTextArea.jTextArea(authorTextArea, jPanel, panelConst,
				"Enter book Author here", true,
				1, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//ISBN Information ---------------------------------------------------
		isbnLabel = AddJLabel.jLabel(isbnLabel, jPanel, panelConst,
				"ISBN: ",
				0, 4, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		isbnTextArea = AddJTextArea.jTextArea(isbnTextArea, jPanel, panelConst,
				"Enter book ISBN here", true,
				1, 4, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Page Count Information ---------------------------------------------------
		pageCountLabel = AddJLabel.jLabel(pageCountLabel, jPanel, panelConst,
				"Page Count: ",
				0, 5, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		pageCountTextArea = AddJTextArea.jTextArea(pageCountTextArea, jPanel, panelConst,
				"Enter book page count here", true,
				1, 5, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
				
		//Button to add book to inventory ------------------------------------
		addBookButton = AddJButton.jButton(addBookButton, new AddBookActions(this), jPanel, panelConst,
				"Add New Book",
				0, 6, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Button to exit Add Book window ------------------------------------
		exitButton = AddJButton.jButton(exitButton, new AddBookActions(this), jPanel, panelConst,
				"Exit Add Book Window",
				0, 7, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//pack();				//Auto size the program to fit everything
		setSize(600, 400);
		setVisible(true);
	}
}
