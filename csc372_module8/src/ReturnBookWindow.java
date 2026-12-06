import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class ReturnBookWindow extends JFrame {
	JLabel idLabel;
	JTextArea idTextArea;
	JButton returnBookButton;
	JTextArea instructionsTextArea;
	JButton exitButton;
	
	public ReturnBookWindow(CreateMainWindow mainWindow) {
		setTitle("Return a Book to the Library");		//Set the frame's title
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
				"Enter book ID number in field below", false,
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
				
		//Button to add book to inventory ------------------------------------
		returnBookButton = AddJButton.jButton(returnBookButton, new ReturnBookActions(this), jPanel, panelConst,
				"Return book",
				0, 2, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Button to exit Add Book window ------------------------------------
		exitButton = AddJButton.jButton(exitButton, new ReturnBookActions(this), jPanel, panelConst,
				"Exit Return Book Window",
				0, 3, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		
		//pack();				//Auto size the program to fit everything
		setSize(600, 400);
		setVisible(true);
	}
}
