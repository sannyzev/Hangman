package menu;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

import main.Panel;
import main.State;

// This class retains information about the back button:
public class BackButton {

	public Panel panel;
	public State backState; // the state to go back to
	
	public int x;
	public int y;
	public int size;
	
	public BackButton(Panel panel, State backState, int x, int y, int size) {
		this.panel = panel;
		this.backState = backState;
		this.x = x;
		this.y = y;
		this.size = size;
	}
	
	public void paint(Graphics2D g2d) {
		g2d.drawImage(panel.backButton, x, y, size, size, null);
	}
	
	public void onKeyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_SPACE ||
			e.getKeyCode() == KeyEvent.VK_ENTER ||
			e.getKeyCode() == KeyEvent.VK_ESCAPE) {
				Panel.playSound();
				panel.state = backState;
		}
	}
	
	public void onClick(MouseEvent e) {
		if (x <= e.getX() && e.getX() <= x + size &&
			y <= e.getY() && e.getY() <= y + size) {
				Panel.playSound();
				panel.state = backState;
		}
	}
}
