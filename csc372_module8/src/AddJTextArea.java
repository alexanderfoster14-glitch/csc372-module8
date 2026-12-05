

import java.awt.GridBagConstraints;
import java.awt.Insets;

import javax.swing.JPanel;
import javax.swing.JTextArea;

/* Add a JTextArea to a program window
 * Methods below allow for creating and adding a JTextArea to a program
 * Method selection/call depends on the known information being passed to the method
 */

public class AddJTextArea {
	
	/* Create and add a JTextArea when you know the:
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area	
	*/
	public static void jTextArea (
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String textString) {
		
		JTextArea outputArea = new JTextArea();
		outputArea.setText(textString);
		outputArea.setEditable(false);
		jPanel.add(outputArea, gridBagConstraints);
	}
	
	/* Create and add a JTextArea when you know the:
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area
	 *	GridX and GridY constraints
	*/
	public static void jTextArea (
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String textString,
			int gridx,
			int gridy) {
		
		JTextArea outputArea = new JTextArea();
		outputArea.setText(textString);
		outputArea.setEditable(false);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		jPanel.add(outputArea, gridBagConstraints);
	}
	
	/* Create and add a JTextArea when you know the:
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area
	 *	GridX and GridY constraints
	 *	GridWidth constraint
	*/
	public static void jTextArea (
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String textString,
			int gridx,
			int gridy,
			int gridwidth) {
		
		JTextArea outputArea = new JTextArea();
		outputArea.setText(textString);
		outputArea.setEditable(false);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		gridBagConstraints.gridwidth = gridwidth;
		jPanel.add(outputArea, gridBagConstraints);
	}
	
	/* Create and add a JTextArea when you know the:
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area
	 *	GridX and GridY constraints
	 *	GridWidth constraint
	 *	Fill constraint using example "GridBagConstraints.HORIZONTAL" passed to method
	 */
	public static void jTextArea (
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String textString,
			int gridx,
			int gridy,
			int gridwidth,
			int fill) {
		
		JTextArea outputArea = new JTextArea();
		outputArea.setText(textString);
		outputArea.setEditable(false);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		gridBagConstraints.gridwidth = gridwidth;
		gridBagConstraints.fill = fill;
		jPanel.add(outputArea, gridBagConstraints);
	}
	
	/* Create and add a JTextArea when you know the:
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area
	 *	GridX and GridY constraints
	 *	GridWidth constraint
	 *	Fill constraint
	 *	Insets
	 */
	public static void jTextArea (
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String textString,
			int gridx,
			int gridy,
			int gridwidth,
			int fill,
			int insetTop,
			int insetLeft,
			int insetBottom,
			int insetRight) {
		
		JTextArea outputArea = new JTextArea();
		outputArea.setText(textString);
		outputArea.setEditable(false);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		gridBagConstraints.gridwidth = gridwidth;
		gridBagConstraints.fill = fill;
		gridBagConstraints.insets = new Insets(insetTop, insetLeft, insetBottom, insetRight);
		jPanel.add(outputArea, gridBagConstraints);
	}
	
	/* Create and return a JTextArea when you know the:
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area
	 *	GridX and GridY constraints
	 *	GridWidth constraint
	 *	Fill constraint
	 *	Insets
	 */	
	public static JTextArea jTextArea (
			JTextArea jTextArea,
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String textString,
			int gridx,
			int gridy,
			int gridwidth,
			int fill,
			int insetTop,
			int insetLeft,
			int insetBottom,
			int insetRight) {
		
		JTextArea outputArea = new JTextArea();
		outputArea.setText(textString);
		outputArea.setEditable(false);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		gridBagConstraints.gridwidth = gridwidth;
		gridBagConstraints.fill = fill;
		gridBagConstraints.insets = new Insets(insetTop, insetLeft, insetBottom, insetRight);
		jPanel.add(outputArea, gridBagConstraints);
		
		return jTextArea;		
	}
	
	/* Create and return a JTextArea when you know the:
	 *	JPanel it is being added to
	 *	GridBagConstraints the added area follows formatting of
	 *	String of text that is added to the text area
	 *  Set String as editable or not
	 *	GridX and GridY constraints
	 *	GridWidth constraint
	 *	Fill constraint
	 *	Insets
	 */	
	public static JTextArea jTextArea (
			JTextArea jTextArea,
			JPanel jPanel,
			GridBagConstraints gridBagConstraints,
			String textString,
			boolean setEditable,
			int gridx,
			int gridy,
			int gridwidth,
			int fill,
			int insetTop,
			int insetLeft,
			int insetBottom,
			int insetRight) {
		
		JTextArea outputArea = new JTextArea();
		outputArea.setText(textString);
		outputArea.setEditable(setEditable);
		gridBagConstraints.gridx = gridx;
		gridBagConstraints.gridy = gridy;
		gridBagConstraints.gridwidth = gridwidth;
		gridBagConstraints.fill = fill;
		gridBagConstraints.insets = new Insets(insetTop, insetLeft, insetBottom, insetRight);
		jPanel.add(outputArea, gridBagConstraints);
		
		return outputArea;		
	}
}