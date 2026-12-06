import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class PrintAllBooksWindow extends JFrame {
	JLabel titleLabel;
	JTextArea libraryInventoryTextArea;
	JButton searchTitleButton;
	JTextArea instructionsTextArea;
	JLabel searchResultsLabel;
	JTextArea borrowedInventoryTextArea;
	JButton exitButton;
	
	public PrintAllBooksWindow(CreateMainWindow mainWindow) {
		setTitle("Library Inventory");		//Set the frame's title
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
		
		libraryInventoryTextArea = AddJTextArea.jTextArea(libraryInventoryTextArea, jPanel, panelConst,
		        buildInventoryList(Library.LibraryInventory), false,
		        0, 2, 1, GridBagConstraints.NONE,
		        10, 10, 10, 10);
		
		libraryInventoryTextArea.setRows(8);
		libraryInventoryTextArea.setColumns(20);
		
		panelConst.gridx = 0;
		panelConst.gridy = 3;
		
		panelConst.gridwidth = 2;

		// Allow the scroll window to grow
		panelConst.weightx = 1.0;
		panelConst.weighty = 1.0;

		// Fill available space
		panelConst.fill = GridBagConstraints.BOTH;
		
		jPanel.add(new JScrollPane(libraryInventoryTextArea), panelConst);
		
		//Library Borrowed Inventory ---------------------------------------------------
		titleLabel = AddJLabel.jLabel(titleLabel, jPanel, panelConst,
				"Library Borrowed Inventory: ",
				0, 4, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		borrowedInventoryTextArea = AddJTextArea.jTextArea(borrowedInventoryTextArea, jPanel, panelConst,
		        buildInventoryList(Library.LibraryLendingInventory), false,
		        0, 5, 1, GridBagConstraints.NONE,
		        10, 10, 10, 10);
		
		panelConst.gridx = 0;
		panelConst.gridy = 6;
		panelConst.gridwidth = 2;
		panelConst.weightx = 1.0;
		panelConst.weighty = 1.0;
		panelConst.fill = GridBagConstraints.BOTH;
		jPanel.add(new JScrollPane(borrowedInventoryTextArea), panelConst);
		
		borrowedInventoryTextArea.setRows(8);
		borrowedInventoryTextArea.setColumns(20);
		
		//Button to exit print all books window ------------------------------------
		exitButton = AddJButton.jButton(exitButton, new PrintAllBooksActions(this), jPanel, panelConst,
				"Exit Inventory Window",
				0, 7, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//setSize(600, 600);
		pack();				//Auto size the program to fit everything
		setVisible(true);
	}
	
	private String buildInventoryList(ArrayList<Book> inventory) {

	    StringBuilder inventoryList = new StringBuilder();

	    if (inventory.isEmpty()) {
	        inventoryList.append("No books in this inventory.");
	    } else {
	        for (Book book : inventory) {

	            inventoryList.append("Book ID: " + book.getId() + "\n");
	            inventoryList.append("Title: " + book.getTitle() + "\n");
	            inventoryList.append("Author: " + book.getAuthor() + "\n");
	            inventoryList.append("ISBN: " + book.getIsbn() + "\n");
	            inventoryList.append("Page Count: " + book.getPageCount() + "\n");
	            inventoryList.append("-----------------------------\n");
	        }
	    }

	    return inventoryList.toString();
	}
}
