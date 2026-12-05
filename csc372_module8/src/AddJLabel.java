

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class AddJLabel {
	
	/* Create and add a already created JLabel when you know the:
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area
	 *	GridX and GridY constraints
	 *	GridWidth constraint
	 *	Fill constraint
	 *	Insets
	 */
	public static JLabel jLabel (
			JLabel numberXLabel,
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String labelString,
			int gridx,
			int gridy,
			int gridwidth,
			int fill,
			int insetTop,
			int insetLeft,
			int insetBottom,
			int insetRight) {
		numberXLabel = new JLabel();
		numberXLabel.setText(labelString);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		gridBagConstraints.gridwidth = gridwidth;
		gridBagConstraints.fill = fill;
		gridBagConstraints.insets = new Insets(insetTop, insetLeft, insetBottom, insetRight);
		jPanel.add(numberXLabel, gridBagConstraints);
		
		return numberXLabel;
	}
}