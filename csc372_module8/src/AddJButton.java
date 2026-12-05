

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

public class AddJButton {

	/* Create and add a JFormattedTextField when you know the:
	 * 	Object the new JFormattedTextField is being assigned to
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area
	 *	GridX and GridY constraints
	 *	GridWidth constraint
	 *	Fill constraint
	 *	Insets
	 */
	public static JButton jButton (
			JButton jButton,
			ActionListener actionListener,
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String buttonString,
			int gridx,
			int gridy,
			int gridwidth,
			int fill,
			int insetTop,
			int insetLeft,
			int insetBottom,
			int insetRight) {
		jButton = new JButton(buttonString);
		jButton.addActionListener(actionListener);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		gridBagConstraints.gridwidth = gridwidth;
		gridBagConstraints.fill = fill;
		gridBagConstraints.insets = new Insets(insetTop, insetLeft, insetBottom, insetRight);
		jPanel.add(jButton, gridBagConstraints);
		
		return jButton;
	}
}
