import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class AddBookWindow extends JFrame {
	JLabel idLabel;
	JTextArea idTextArea;
	JButton addBookButton;
	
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
		
		//Program Message ---------------------------------------------------
		idLabel = AddJLabel.jLabel(idLabel, jPanel, panelConst,
				"Program message:",
				0, 0, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		idTextArea = AddJTextArea.jTextArea(idTextArea, jPanel, panelConst,
				"Program message", true,
				1, 0, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
				
		//Button to add book to inventory ------------------------------------
		addBookButton = AddJButton.jButton(addBookButton, addBookWindow, jPanel, panelConst,
				"Add New Book",
				0, 1, 2, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		
		//pack();				//Auto size the program to fit everything
		setSize(600, 400);
		setVisible(true);
	}
}
