package menu;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

import game.WordTable;
import main.Panel;

// Almost the same thing with the Menu class:
public class SettingsMenu {

	// Those are the buttons for the settings menu:
	public SettingsButton[] buttons = {
			new SettingsButton(0, "EASY"),
			new SettingsButton(1, "MEDIUM"),
			new SettingsButton(2, "HARD"),
			new SettingsButton(-1, "SOUND ON")
	};
	
	public Panel panel;
	public int x, y;
	
	public int nrButtons;
	public int curButton;
	public Point lastMouse; // the last known position of the mouse
	
	public SettingsMenu(Panel panel, int x, int y) {
		this.panel = panel;
		this.x = x;
		this.y = y;
		
		nrButtons = 4;
		curButton = WordTable.difficulty;
		if (Panel.mute)
			buttons[3].name = "SOUND OFF";
	}
	
	public void paint(Graphics2D g2d) {
		g2d.setFont(panel.font.deriveFont(45f));
		for (int i = 0; i < nrButtons; i++) {
			if (i == curButton) {
				g2d.setColor(new Color(110, 0, 0));
				g2d.drawImage(panel.mainButtonActive, x, y + i * 60, null);				
				g2d.drawString(
						buttons[i].name,
						(750 - g2d.getFontMetrics().stringWidth(buttons[i].name)) / 2,
						y + i * 60 + 50
				);
			}
			else {
				g2d.setColor(Color.WHITE);
				g2d.drawString(
						buttons[i].name,
						(750 - g2d.getFontMetrics().stringWidth(buttons[i].name)) / 2,
						y + i * 60 + 50
				);
			}
		}
	}
	
	public void onKeyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_UP && curButton > 0)
			curButton--;
		else if (e.getKeyCode() == KeyEvent.VK_DOWN && curButton < nrButtons - 1)
			curButton++;
		else if (e.getKeyCode() == KeyEvent.VK_ENTER ||
				e.getKeyCode() == KeyEvent.VK_SPACE)
			press(curButton);
	}
	
	public void onClick(MouseEvent e) {
		int i = Menu.buttonAt(x, y, nrButtons, e.getPoint());
		if (i != -1)
			press(i);
	}
	
	public void press(int i) {
		curButton = i;
		Panel.playSound();
		if (i == 3) { // turning on/off the sound:
			Panel.mute ^= true;
			if (Panel.mute)
				buttons[3].name = "SOUND OFF";
			else
				buttons[3].name = "SOUND ON";
		}
		else
			WordTable.difficulty = i;
	}
	
	public void onEnter() {
		// Only a mouse that moved counts, otherwise it would block the arrow keys:
		Point mouse = panel.getMousePosition();
		if (mouse == null || mouse.equals(lastMouse))
			return;
		lastMouse = mouse;

		int i = Menu.buttonAt(x, y, nrButtons, mouse);
		if (i != -1)
			curButton = i;
	}
}
