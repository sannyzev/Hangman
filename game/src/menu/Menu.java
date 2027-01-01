package menu;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;

import main.Panel;
import main.State;

public class Menu {

	public Panel panel;
	public int x, y; // at those coordinates the menu will be drawn
	
	public Button[] buttons; // array with buttons
	public int nrButtons; // number of buttons
	public int curButton; // current button
	public Point lastMouse; // the last known position of the mouse
	
	public Menu(Panel panel, int x, int y) {
		this.panel = panel;
		this.x = x;
		this.y = y;
		
		buttons = new Button[10];
		nrButtons = 0;
		curButton = 0;
	}
	
	public void addButton(Button button) {
		buttons[nrButtons++] = button;
	}
	
	// This function paints the menu:
	public void paint(Graphics2D g2d) {
		// Preparing the font size:
		g2d.setFont(panel.font.deriveFont(45f));
		
		// Iterating through the buttons:
		for (int i = 0; i < nrButtons; i++) {
			if (i == curButton) { // the current button is painted a little bit different from the others
				g2d.setColor(new Color(110, 0, 0));
				g2d.drawImage(panel.mainButtonActive, x, y + i * 60, null);				
				g2d.drawString(
						buttons[i].str,
						(750 - g2d.getFontMetrics().stringWidth(buttons[i].str)) / 2,
						y + i * 60 + 50
				);
			}
			else {
				g2d.setColor(Color.WHITE);
				g2d.drawString(
						buttons[i].str,
						(750 - g2d.getFontMetrics().stringWidth(buttons[i].str)) / 2, // centering the text (x coordinate)
						y + i * 60 + 50 // current y
				);
			}
		}
	}
	
	// This method handles the key pressed events:
	public void onKeyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_UP && curButton > 0) // updating the current button
			curButton--;
		else if (e.getKeyCode() == KeyEvent.VK_DOWN && curButton < nrButtons - 1) // updating the current button
			curButton++;
		else if (e.getKeyCode() == KeyEvent.VK_ENTER ||
				e.getKeyCode() == KeyEvent.VK_SPACE)
			press(curButton);
	}
	
	// Exactly the same thing, but with the mouse:
	public void onClick(MouseEvent e) {
		int i = buttonAt(x, y, nrButtons, e.getPoint());
		if (i != -1)
			press(i);
	}
	
	// Does what the button says:
	public void press(int i) {
		Panel.playSound();
		if (buttons[i].state == State.GAME && this == panel.mainMenu) {
			// Creates a new game and initializes some things related to it...
			panel.playedWords.clear();
			panel.nrLevels = 0;
			panel.newPuzzle();
			panel.state = State.GAME;
		}
		else if (buttons[i].state == State.SETTINGS && this == panel.mainMenu) {
			// Creates the settings menu and changes the state:
			panel.settingsMenu = new SettingsMenu(panel, 225, 200);
			panel.state = State.SETTINGS;
		}
		else if (buttons[i].state == null) // that's the exit button - it closes the window
			panel.frame.dispatchEvent(new WindowEvent(panel.frame, WindowEvent.WINDOW_CLOSING));
		else // just changes the state
			panel.state = buttons[i].state;
	}
	
	// Updates the current button according to the mouse coordinates:
	public void onEnter() {
		// Only a mouse that moved counts, otherwise it would block the arrow keys:
		Point mouse = panel.getMousePosition();
		if (mouse == null || mouse.equals(lastMouse))
			return;
		lastMouse = mouse;

		int i = buttonAt(x, y, nrButtons, mouse);
		if (i != -1)
			curButton = i;
	}
	
	// Returns the button at a point of the screen, or -1 if there isn't any.
	// The picture of a button starts 11 pixels lower than the button itself:
	public static int buttonAt(int x, int y, int nrButtons, Point point) {
		for (int i = 0; i < nrButtons; i++)
			if (y + i * 60 + 11 <= point.y && point.y <= y + i * 60 + 70 &&
					x <= point.x && point.x <= x + 300)
				return i;
		return -1;
	}
}
