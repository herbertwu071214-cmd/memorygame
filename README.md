# Memory Game

This is a small memory card game inspired by childhood flip-card matching games. I wanted to make a game where the player flips over cards, sees the symbol or pattern, remembers where it is, and then tries to find the matching card. If the two cards do not match, they flip back over, so the player has to use memory to improve each turn.

The goal of the game is to match every pair using as few moves and as little time as possible.

## Why I Made This Game

I made this game because I wanted to recreate the feeling of classic memory games in a simple digital version. The idea is easy to understand, but still fun because it challenges the player to pay attention and remember the location of each card.

This project also helped me practice building a complete game with:

- A game board
- Clickable cards
- Matching logic
- A move counter
- A timer
- Different difficulty levels
- A restart button

## Language and Tools Used

The main version of this project is written in Java using JavaFX.

The project uses:

- Java 21
- JavaFX for the game window, canvas, buttons, and drawing
- Maven to manage the project and run the game

There is also a browser version in `index.html` that uses:

- HTML
- CSS
- JavaScript

## How to Run the Java Version

Make sure Java 21 is installed. Then, from the project folder, run:

```bash
./mvnw javafx:run
```

On Windows, run:

```bash
mvnw.cmd javafx:run
```

## How to Run the HTML Version

Open `index.html` in a web browser.

The HTML version does not need Maven, JavaFX, or any extra installation.

## How Others Can Re-create It

To re-create this game, start with the basic rules:

1. Create a list of card symbols.
2. Add two copies of each symbol so every card has a match.
3. Shuffle the cards.
4. Display the cards face down.
5. Let the player flip two cards at a time.
6. If the cards match, keep them face up.
7. If they do not match, flip them back over after a short delay.
8. Count each pair attempt as a move.
9. Track the time until all cards are matched.
10. Add a restart button so the player can play again.

For the Java version, the project is split into model, view, controller, and input classes. The model stores the game state, the view draws the game, the controller handles the game loop, and the input handler tracks mouse clicks.

For the HTML version, the same idea is built with buttons, CSS styling, and JavaScript click logic.
