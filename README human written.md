# Memory Game

A simple flip‑card matching game. Click cards, remember where symbols are, find the pair. If they don't match, they flip back. Goal: match all pairs with few moves and fast time.

## Why I made it

I liked those old memory games as a kid, so I built a digital one. It's easy but still makes you think. Also wanted practice with a full game: board, clicks, matching logic, move counter, timer, difficulty levels, restart button. Good learning.

## Tools

Main version: Java 21 + JavaFX. Uses Maven.  
There's also an HTML version (just one file) with plain HTML/CSS/JS – no install needed.

## Run the demo

Open `https://memorygame-lyart-seven.vercel.app` in any browser.

## Run the Java version

Make sure Java 21 is installed. Then in the project folder:

- Mac/Linux: `./mvnw javafx:run`
- Windows: `mvnw.cmd javafx:run`

## Run the HTML version

Just open `index.html` in any browser.

## How to rebuild it yourself

1. Make a list of symbols.
2. Put two copies of each in a list (so every card has a match).
3. Shuffle them.
4. Show all face down.
5. Let player flip two at a time.
6. If they match, leave them up; if not, flip back after a short delay.
7. Count every two‑card flip as a move.
8. Track time until all are matched.
9. Add a restart button.

In the Java version I split into model, view, controller, and input handlers. The HTML version does the same with buttons and JS click events.