package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import control.KeyHandler;
import control.MouseHandler;
import game.Alphabet;
import game.Levels;
import game.PopUp;
import game.Word;
import game.WordTable;
import menu.BackButton;
import menu.Button;
import menu.Menu;
import menu.SettingsMenu;

// The main class, which stores a lot of information about the game:
@SuppressWarnings("serial")
public class Panel extends JPanel {

	public JFrame frame;
	public Renderer renderer;
	
	public SettingsMenu settingsMenu;
	public Menu mainMenu;
	public State state;
	
	public WordTable wordTable;
	public Alphabet alphabet;
	public Levels levels;
	
	public BufferedImage menu;
	public BufferedImage mainBackGround;
	public BufferedImage gameBackGround;
	
	public BufferedImage mainButtonActive;
	public BufferedImage backButton;
	
	public BufferedImage cross;
	public BufferedImage crossActive;
	
	public Font font;
	public BackButton backButtonHelp;
	public BackButton backButtonGame;
	
	public PopUp youWin;
	public PopUp youLose;

	public int nrLevels; // the current number of levels passed
	public ArrayList<Word> playedWords = new ArrayList<Word>(); // the words that were already in this game
	public BufferedImage[] stickman;
	
	public static boolean mute = false;
	
	public Panel() {
		// In the constructor we load our resources (images).
		// The custom font:
		try {font = Font.createFont(Font.TRUETYPE_FONT, res("upheavtt.ttf"));} catch (Exception e) {}
		
		// Cross signs:
		try {cross            = ImageIO.read(res("cross.png"           ));} catch (Exception e) {}
		try {crossActive      = ImageIO.read(res("crossActive.png"     ));} catch (Exception e) {}
		
		// Background and menu:
		try {menu             = ImageIO.read(res("menu.png"            ));} catch (Exception e) {}
		try {mainBackGround   = ImageIO.read(res("mainBackGround.png"  ));} catch (Exception e) {}
		try {gameBackGround   = ImageIO.read(res("gameBackGround.png"  ));} catch (Exception e) {}		
		
		// Buttons:
		try {mainButtonActive = ImageIO.read(res("mainButtonActive.png"));} catch (Exception e) {}
		try {backButton       = ImageIO.read(res("backButton.png"      ));} catch (Exception e) {}
		
		// The stickman array:
		stickman = new BufferedImage[6];
		try {stickman[0] = ImageIO.read(res("stickman0.png"));} catch (Exception e) {}
		try {stickman[1] = ImageIO.read(res("stickman1.png"));} catch (Exception e) {}
		try {stickman[2] = ImageIO.read(res("stickman2.png"));} catch (Exception e) {}
		try {stickman[3] = ImageIO.read(res("stickman3.png"));} catch (Exception e) {}
		try {stickman[4] = ImageIO.read(res("stickman4.png"));} catch (Exception e) {}
		try {stickman[5] = ImageIO.read(res("stickman5.png"));} catch (Exception e) {}
		
		// Creating the back buttons:
		backButtonHelp = new BackButton(this, State.MAIN, 600, 325, 112);
		backButtonGame = new BackButton(this, State.MAIN, 655, 17, 80);
		
		// Creating the main menu and adding buttons to it:
		mainMenu = new Menu(this, 225, 120);
		mainMenu.addButton(new Button(mainMenu, State.GAME    , "PLAY"    ));
		mainMenu.addButton(new Button(mainMenu, State.SETTINGS, "SETTINGS"));
		mainMenu.addButton(new Button(mainMenu, State.ABOUT   , "ABOUT"   ));
		mainMenu.addButton(new Button(mainMenu, State.HELP    , "HELP"    ));
		mainMenu.addButton(new Button(mainMenu, null          , "EXIT"    ));

		// Adding keyboard and mouse listeners:
		addKeyListener(new KeyHandler(this));
		addMouseListener(new MouseHandler(this));
		setFocusable(true);
		
		// Initializing the dictionary and game state:
		Word.initWords();
		state = State.MAIN;
	}
	
	// Finds a file in the "res" folder, no matter which folder the game was started from:
	public static File res(String name) {
		try {
			File program = new File(Panel.class.getProtectionDomain().getCodeSource().getLocation().toURI());
			File file = new File(program.getParentFile(), "res/" + name);
			if (file.exists())
				return file;
		} catch (Exception e) {}
		return new File("res/" + name);
	}
	
	// Creates everything that a new puzzle needs:
	public void newPuzzle() {
		levels = new Levels(this, 20, 20);
		alphabet = new Alphabet(this, 200, 120);
		wordTable = new WordTable(this);
		youWin = new PopUp(this, 175, -150);
		youLose = new PopUp(this, 175, -150);
	}
	
	// Draws a screen with a title and lines of text:
	public void paintText(Graphics2D g2d, String title, String[] lines) {
		g2d.drawImage(mainBackGround, 0, 0, null);
		g2d.setColor(Color.WHITE);
		g2d.setFont(font.deriveFont(100f));
		g2d.drawString(title, (750 - g2d.getFontMetrics().stringWidth(title)) / 2, 80);
		
		// A dark box, so that the small text is easy to read:
		g2d.setColor(new Color(0, 50, 71));
		g2d.fillRoundRect(25, 115, 700, 190, 40, 40);
		
		g2d.setColor(Color.WHITE);
		g2d.setFont(font.deriveFont(20f));
		for (int i = 0; i < lines.length; i++)
			g2d.drawString(lines[i], (750 - g2d.getFontMetrics().stringWidth(lines[i])) / 2, 150 + i * 26);
		
		backButtonHelp.paint(g2d);
	}
	
	// This method initializes the frame object:
	public void setFrame() {
		frame = new JFrame("HANGMAN");
		setPreferredSize(new Dimension(750, 500)); // the size of the backgrounds, without the window borders
		frame.add(this);
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		// Starting the rendering thread:
		renderer = new Renderer(this);
		renderer.run();
	}
	
	@Override
	public void paint(Graphics g) {
		super.paint(g);
		Graphics2D g2d = (Graphics2D) g;

		// For sharpness:
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
				RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
				RenderingHints.VALUE_INTERPOLATION_BILINEAR);
		
		// Drawing things according to the state:
		switch (state) {
		case MAIN:
			g2d.drawImage(mainBackGround, 0, 0, null);
			g2d.setColor(Color.WHITE);
			g2d.setFont(font.deriveFont(100f));
			g2d.drawString("HANGMAN", (750 - g2d.getFontMetrics().stringWidth("HANGMAN")) / 2, 80);
			
			mainMenu.paint(g2d);
			break;
			
		case HELP:
			paintText(g2d, "HOW TO PLAY", new String[] {
					"Guess the hidden word to solve a puzzle. The hint above",
					"it tells you what the word means. Pick letters by",
					"clicking on them or by using your keyboard. After 5",
					"wrong guesses you lose. The circles at the top left show",
					"how many puzzles you have solved. Solve 5 to win!",
					"Press Esc or the arrow button to go back to the menu."
			});
			break;
			
		case ABOUT:
			paintText(g2d, "ABOUT", new String[] {
					"This game was created for students to get used to",
					"their vocabulary in a more efficient and joyful way.",
					"This game is made up of Vocabulary words from the",
					"Primary, Middle and High School Levels. This game",
					"was created to make it easier for your teachers to",
					"make sure you know your vocabulary words."
			});
			break;
			
		case GAME:
			g2d.drawImage(gameBackGround, 0, 0, null);
			g2d.drawImage(stickman[5 - alphabet.lives], 0, 110, null);
			g2d.drawImage(stickman[5 - alphabet.lives], 0, 460, 200, 500, 0, 349, 200, 350, null); // the ground goes on until the bottom

			wordTable.paint(g2d);
			alphabet.paint(g2d);
			levels.paint(g2d);
			backButtonGame.paint(g2d);
			
			int x = 290;
			int y = 10;
			for (int i = 1; i <= 5; i++)
				if (alphabet.lives < 6 - i)
					g2d.drawImage(cross      , x + (i - 1) * 70, y, null);
				else
					g2d.drawImage(crossActive, x + (i - 1) * 70, y, null);
			
			youWin.paint(g2d);
			youLose.paint(g2d);
			break;
			
		case SETTINGS:
			g2d.drawImage(mainBackGround, 0, 0, null);
			g2d.setColor(Color.WHITE);
			
			g2d.setFont(font.deriveFont(100f));
			g2d.drawString("SETTINGS", (750 - g2d.getFontMetrics().stringWidth("SETTINGS")) / 2, 80);
			
			g2d.setFont(font.deriveFont(30f));
			g2d.drawString("Choose the game difficulty.", (750 - g2d.getFontMetrics().stringWidth("Choose the game difficulty.")) / 2, 150);
			
			String current = "Current: " + settingsMenu.buttons[WordTable.difficulty].name;
			g2d.setFont(font.deriveFont(24f));
			g2d.drawString(current, (750 - g2d.getFontMetrics().stringWidth(current)) / 2, 180);
			
			backButtonHelp.paint(g2d);
			settingsMenu.paint(g2d);
		}
	}
	
	public static void playSound() {
		if (!mute) {
			try (AudioInputStream audio = AudioSystem.getAudioInputStream(res("sound.wav"))) { // The audio system:
				Clip clip = AudioSystem.getClip();
				// Releasing the sound after it was played:
				clip.addLineListener(event -> {
					if (event.getType() == LineEvent.Type.STOP)
						clip.close();
				});
				clip.open(audio);
				clip.start();
			} catch (Exception e) {
			}
		}
	}
	
	// The main method:
	public static void main(String args[]) {
		if (!res("upheavtt.ttf").exists()) { // without this folder nothing can be drawn
			JOptionPane.showMessageDialog(null, "The \"res\" folder is missing. Keep it in the same folder as the game.", "HANGMAN", JOptionPane.ERROR_MESSAGE);
			return;
		}
		Panel panel = new Panel();
		panel.setFrame();
	}
}
