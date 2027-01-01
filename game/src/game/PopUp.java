package game;

import java.awt.Color;
import java.awt.Graphics2D;

import main.Panel;

// A class about the pop-ups (YOU LOSE and YOU WIN):
public class PopUp {
	
	public Panel panel;
	public int x, y;
	public boolean visible;
	
	public PopUp(Panel panel, int x, int y) {
		this.panel = panel;
		this.x = x;
		this.y = y;
		this.visible = false;
	}
	
	// Paints it:
	public void paint(Graphics2D g2d) {
		if (visible) {
			g2d.setColor(Color.BLACK);
			g2d.fillRoundRect(x - 5, y - 5, 410, 110, 40, 40);
			
			g2d.setColor(new Color(0, 204, 153));
			g2d.fillRoundRect(x, y, 400, 100, 30, 30);
			
			String title;
			String text;
			if (this == panel.youLose) {
				title = "You lose!";
				text = "The word was " + panel.wordTable.word.str.trim();
			}
			else if (panel.nrLevels < 5) {
				title = "Solved!";
				text = "Puzzle " + panel.nrLevels + " of 5";
			}
			else {
				title = "You win!";
				text = "You solved all 5 puzzles!";
			}
			
			g2d.setColor(Color.BLACK);
			g2d.setFont(panel.font.deriveFont(35f));
			g2d.drawString(title, x + (400 - g2d.getFontMetrics().stringWidth(title)) / 2, y + 48);
			g2d.setFont(panel.font.deriveFont(20f));
			g2d.drawString(text, x + (400 - g2d.getFontMetrics().stringWidth(text)) / 2, y + 78);
		}
	}
	
	// This starts the pop-up to go down:
	public void goDown() {
		(new Thread(new GoDownThread(this))).start();
	}
}
