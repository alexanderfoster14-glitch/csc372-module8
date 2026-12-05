

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class CreateMainWindow extends JFrame {
	JTextArea programMessageField;
	JLabel programMessageLabel;
	JMenuBar jMenuBar;
	JMenu optionMenu;
	JMenu helpMenu;
	JMenuItem addBookMenuItem;
	JMenuItem borrowBookMenuItem;
	JMenuItem returnBookMenuItem;
	JMenuItem searchTitleMenuItem;
	JMenuItem printAllBooksMenuItem;
	JMenuItem exitMenuItem;
	JMenuItem helpMenuItem;
	
	public CreateMainWindow(ArrayList<Book> libraryInventory) {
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
		
		//Create and Add Top Menu Bar --------------------------------------
		jMenuBar = AddJMenuBar.addJMenuBar();
		
		//Create and Add "Options" Menu --------------------------------------
		optionMenu = AddJMenu.addJMenu("Options");
		
		//Add menu item to "Options" Menu and associate ActionListeners
		addBookMenuItem = AddJMenuItem.addJMenuItem("Add Book", this);
		optionMenu.add(addBookMenuItem);
		
		borrowBookMenuItem = AddJMenuItem.addJMenuItem("Borrow Book", this);
		optionMenu.add(borrowBookMenuItem);
		
		returnBookMenuItem = AddJMenuItem.addJMenuItem("Return Book", this);
		optionMenu.add(returnBookMenuItem);
		
		searchTitleMenuItem = AddJMenuItem.addJMenuItem("Search by Title", this);
		optionMenu.add(searchTitleMenuItem);
		
		printAllBooksMenuItem = AddJMenuItem.addJMenuItem("Print all Books", this);
		optionMenu.add(printAllBooksMenuItem);
		
		exitMenuItem = AddJMenuItem.addJMenuItem("Exit", this);
		optionMenu.add(exitMenuItem);
		
		//Create and Add "Help" Menu -----------------------------------------
		helpMenu = AddJMenu.addJMenu("Help");
		
		helpMenuItem = AddJMenuItem.addJMenuItem("Detailed Help", this);
		helpMenu.add(helpMenuItem);
		
		//Add Menu to window -------------------------------------------------
		jMenuBar.add(optionMenu);
		jMenuBar.add(helpMenu);
		setJMenuBar(jMenuBar);
		
		//Instructions -----------------------------------------
		AddJTextArea.jTextArea(jPanel, panelConst,
				"Instructions: Select from Options tab in Menu Bar.",
				0, 0, 2, GridBagConstraints.HORIZONTAL,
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
		
		//pack();				//Auto size the program to fit everything
		setSize(600, 400);
		setVisible(true);
	}
}