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
				"Enter book title in field below", false,
				0, 0, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//ID Information ---------------------------------------------------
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
				0, 6, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		
		//pack();				//Auto size the program to fit everything
		setSize(600, 400);
		setVisible(true);
	}
}
