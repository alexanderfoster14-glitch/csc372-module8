

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class CreateWindow extends JFrame {
	JButton exitButton;
	JButton addBookButton;
	JButton borrowBookButton;
	JButton returnBookButton;
	JButton searchBookTitleButton;
	JButton printBooksButton;
	JTextArea programMessageField;
	JLabel addBookLabel;
	JLabel borrowBookLabel;
	JLabel returnBookLabel;
	JLabel searchByTitleLabel;
	JLabel printAllBooksLabel;
	JLabel programMessageLabel;
	
	private JLabel productSumTotalLabel;
	
	public CreateWindow() {
		setTitle("Library");							//Set the frame's title
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);	//Set program to exit when the frame is closed
		
		setLayout(new GridBagLayout());
		
		//jPanel ---------------------------------------------
		JPanel jPanel = new JPanel(new GridBagLayout());
		
		//jPanel layout --------------------------------------
		GridBagConstraints panelConst = new GridBagConstraints();
		panelConst.gridx = 0;
		panelConst.gridy = 0;
		add(jPanel, panelConst);
		
		//Instructions -----------------------------------------
		AddJTextArea.jTextArea(jPanel, panelConst,
				"Instructions: Select from options below.",
				0, 0, 2, GridBagConstraints.HORIZONTAL,
				10, 10, 10, 10);
		
		//Add Book -----------------------------------------------------------
		addBookLabel = AddJLabel.jLabel(addBookLabel, jPanel, panelConst,
				"Add book:",
				0, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Add Book Button ----------------------------------------------------------
		addBookButton = AddJButton.jButton(addBookButton, this, jPanel, panelConst,
				"Add books",
				1, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Borrow Book -----------------------------------------------------------
		borrowBookLabel = AddJLabel.jLabel(borrowBookLabel, jPanel, panelConst,
				"Borrow book:",
				0, 2, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Borrow Book Button ----------------------------------------------------------
		borrowBookButton = AddJButton.jButton(borrowBookButton, this, jPanel, panelConst,
				"Borrow book",
				1, 2, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Return Book -----------------------------------------------------------
		returnBookLabel = AddJLabel.jLabel(returnBookLabel, jPanel, panelConst,
				"Return book:",
				0, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Return Book Button ----------------------------------------------------------
		returnBookButton = AddJButton.jButton(returnBookButton, this, jPanel, panelConst,
				"Return book",
				1, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Search by Title -----------------------------------------------------------
		searchByTitleLabel = AddJLabel.jLabel(searchByTitleLabel, jPanel, panelConst,
				"Search by title:",
				0, 4, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Search Book Title Button ----------------------------------------------------------
		searchBookTitleButton = AddJButton.jButton(searchBookTitleButton, this, jPanel, panelConst,
				"Search Title",
				1, 4, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Print all Books -----------------------------------------------------------
		printAllBooksLabel = AddJLabel.jLabel(printAllBooksLabel, jPanel, panelConst,
				"Print all books:",
				0, 5, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Print Books Button ----------------------------------------------------------
		printBooksButton = AddJButton.jButton(printBooksButton, this, jPanel, panelConst,
				"Print books",
				1, 5, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Program Message ---------------------------------------------------
		programMessageLabel = AddJLabel.jLabel(programMessageLabel, jPanel, panelConst,
				"Program message:",
				0, 7, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		programMessageField = AddJTextArea.jTextArea(programMessageField, jPanel, panelConst,
				"Program message",
				1, 7, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Exit Button ---------------------------------------------------------
		exitButton = AddJButton.jButton(exitButton, this, jPanel, panelConst,
				"Exit program",
				0, 8, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		pack();				//Auto size the program to fit everything
		setVisible(true);
	}
}