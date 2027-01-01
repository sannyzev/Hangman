package game;

import main.State;

// This thread makes a pop-up to "go down":
public class GoDownThread implements Runnable {
	
	public PopUp popUp;
	
	public GoDownThread(PopUp popUp) {
		this.popUp = popUp;
	}
	
	@Override
	public void run() {
		// Every 5 milliseconds the pop-up goes down with 1 pixel:
		for (int i = 0; i < 300; i++) {
			try {Thread.sleep(5);} catch (Exception e) {}
			popUp.y++;
		}
		
		// After 3 seconds it disappears:
		try {Thread.sleep(3000);} catch (Exception e) {}
		
		// If the player already left this game, there is nothing left to do:
		if (popUp.panel.state != State.GAME ||
				popUp != popUp.panel.youWin && popUp != popUp.panel.youLose)
			return;
		
		// It decides what to do next:
		if (popUp == popUp.panel.youWin && popUp.panel.nrLevels < 5) {
			// If you win, it generates the next level:
			popUp.panel.newPuzzle();
		}
		else if (popUp == popUp.panel.youLose || popUp.panel.nrLevels >= 5) {
			// If you lose, it goes to the main menu:
			popUp.panel.state = State.MAIN;
		}
	}
}