import javax.swing.JMenuItem;

public class AddJMenuItem {
	
	public static JMenuItem addJMenuItem (String jMenuItemName, CreateMainWindow window) {
		JMenuItem jMenuItem = new JMenuItem(jMenuItemName);
		
		Actions action = new Actions(window);
		jMenuItem.addActionListener(action);		
		
		return jMenuItem;
		
	}
}
