# Hangman

I built this vocabulary game for my Computer Science Internal Assessment at school. The head of the English department wanted a more enjoyable way for students to learn new words, so I made her a Hangman game with hints and three levels of difficulty.

It's a small desktop game written in Java. It runs on your own computer, without an account or an internet connection.

![A puzzle with some letters guessed and two lives lost](docs/screenshots/game.png)

## What it does

**The game**

- **Hints**: every word comes with a short hint about its meaning.
- **Lives**: you have five. Each wrong letter costs one and adds a part to the stickman.
- **Puzzles**: solve five in a row to win. The circles at the top left show how many you've done.
- **Answers**: if you lose, the game shows you the word.

**The menus**

- **Settings**: choose Easy, Medium or Hard, and turn the sound on or off.
- **Help**: how to play.
- **About**: why the game was made.

You can play with the mouse or the keyboard.

| Main menu | Settings |
| --- | --- |
| ![Main menu with Play selected](docs/screenshots/menu.png) | ![Settings with the three levels of difficulty and the sound button](docs/screenshots/settings.png) |

| After a loss |
| --- |
| ![Message with the word the player was looking for](docs/screenshots/lost.png) |

## About the words

There are 300 words, 100 for each difficulty. Easy is for primary school, Medium for middle school and Hard for high school. English teachers at the school prepared the lists.

## Built with

- **Language**: Java, without any extra libraries
- **Graphics**: Swing and Java 2D
- **Sound**: Java Sound

## How a game works

1. The game picks a random word from the list for your difficulty. It won't use the same word twice in one game.
2. You see the hint and a blank for each letter. A correct letter appears everywhere it belongs in the word. Picking a letter again doesn't cost a life.
3. When the word is complete, the next puzzle starts with five new lives. After five solved puzzles you win. If you run out of lives, you go back to the main menu and start over.

## Run it on your computer

You need [Java](https://www.java.com/download) 8 or newer. I've only tested it on Windows 11 with Java 19.

### 1. Play

Download this project with **Code** > **Download ZIP**, unzip it and open `game/Hangman.exe`. Keep the `res` folder next to it, because the pictures, font and sound are in there.

Windows may warn you about the file because it isn't signed.

You can also start it from a terminal:

```bash
cd game
java -jar Hangman.exe
```

This should work on macOS and Linux too, but I haven't tried it.

### 2. Run it from the source code

For this you need a [JDK](https://adoptium.net), version 8 or newer:

```bash
cd game
mkdir bin
javac -encoding UTF-8 -sourcepath src -d bin src/main/Panel.java
java -cp bin main.Panel
```

## Controls

| Key | What it does |
| --- | --- |
| Up and down arrows | Move through a menu |
| Enter or Space | Choose the selected button |
| A to Z | Guess a letter |
| Esc | Go back to the main menu |

With the mouse, click a letter or a button.

## Good to know

- The game doesn't save anything. When you close it, the difficulty goes back to Easy and the sound is on again.
- Going back to the main menu ends the game you're playing.
- `Hangman.exe` has its own copy of the compiled code, so changes you make in `src` don't show up in it.
- The words and hints are in `game/src/game/Word.java`.
- The documents in `docs/report` are from my Internal Assessment. I later updated their screenshots and code to match the current version.

## Folders

```
game/
  Hangman.exe         The game, ready to play
  src/main/           Window, screens and sound
  src/menu/           Main menu, settings and back button
  src/game/           Puzzles, words, lives and pop-ups
  src/control/        Keyboard and mouse
  res/                Pictures, font and sound
docs/report/          Planning, design, development and evaluation documents
docs/screenshots/     Pictures used in this file
```
