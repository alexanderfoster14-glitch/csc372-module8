import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class SearchTitleWindow extends JFrame {
	JLabel titleLabel;
	JTextArea titleTextArea;
	JButton searchTitleButton;
	JTextArea instructionsTextArea;
	JLabel searchResultsLabel;
	JTextArea searchResultsTextArea;
	JButton exitButton;
	
	public SearchTitleWindow(CreateMainWindow mainWindow) {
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
				"Enter book title to search for in field below", false,
				0, 0, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Title search Information ---------------------------------------------------
		titleLabel = AddJLabel.jLabel(titleLabel, jPanel, panelConst,
				"Title: ",
				0, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		titleTextArea = AddJTextArea.jTextArea(titleTextArea, jPanel, panelConst,
				"Enter book title here", true,
				1, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
				
		//Button to add book to inventory ------------------------------------
		searchTitleButton = AddJButton.jButton(searchTitleButton, new SearchTitleActions(this), jPanel, panelConst,
				"Search",
				0, 2, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Title search results information ---------------------------------------------------
		searchResultsLabel = AddJLabel.jLabel(searchResultsLabel, jPanel, panelConst,
				"Results: ",
				0, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		searchResultsTextArea = AddJTextArea.jTextArea(searchResultsTextArea, jPanel, panelConst,
				"Search results will populate here", false,
				1, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Button to exit Add Book window ------------------------------------
		exitButton = AddJButton.jButton(exitButton, new SearchTitleActions(this), jPanel, panelConst,
				"Exit Add Book Window",
				0, 7, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//pack();				//Auto size the program to fit everything
		setSize(600, 400);
		setVisible(true);
	}
}
