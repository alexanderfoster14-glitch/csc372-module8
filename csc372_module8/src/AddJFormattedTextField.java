

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.text.NumberFormat;

import javax.swing.JFormattedTextField;
import javax.swing.JPanel;

/* Add a JFormattedTextField to a program window
 * Methods below allow for creating and adding a JFormattedTextField to a program
 * Method selection/call depends on the known information being passed to the method
 */

public class AddJFormattedTextField {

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
	public static JFormattedTextField jFormattedTextField (
			JFormattedTextField numberXField,
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String textString,
			int columns,
			int gridx,
			int gridy,
			int gridwidth,
			int fill,
			int insetTop,
			int insetLeft,
			int insetBottom,
			int insetRight) {
		numberXField = new JFormattedTextField(NumberFormat.getNumberInstance());
		numberXField.setColumns(columns);
		numberXField.setText(textString);
		numberXField.setEditable(false);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		gridBagConstraints.gridwidth = gridwidth;
		gridBagConstraints.fill = fill;
		gridBagConstraints.insets = new Insets(insetTop, insetLeft, insetBottom, insetRight);
		jPanel.add(numberXField, gridBagConstraints);
		
		return numberXField;
	}
}