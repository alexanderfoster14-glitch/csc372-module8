import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class HelpActions implements ActionListener {
	
	private HelpWindow helpWindow;
	
	public HelpActions(HelpWindow helpWindow) {
		this.helpWindow = helpWindow;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == helpWindow.exitButton) {
				helpWindow.dispose();		
		}
	}
	
}
