# Tic-Tac-Toe (Java Console Game)

## Overview

This project is a simple console-based Tic-Tac-Toe game developed in Java. It is built using object-oriented programming principles and focuses entirely on the game logic without any graphical user interface (GUI).

Players take turns entering the row and column where they want to place their mark. The game automatically checks for a winner or a draw after each move.

## Features

* Console-based gameplay
* Two-player mode (Player X and Player O)
* Object-oriented design
* Input validation for invalid or occupied positions
* Automatic turn switching
* Win detection for:

  * Rows
  * Columns
  * Primary diagonal
  * Secondary diagonal
* Draw detection when the board is full
* Simple and easy-to-understand Java implementation

## Project Structure

```text
src/
└── tictactoe/
    └── mainmethod.java
```

### Classes

#### `Player`

An enum representing the two players:

* `X`
* `O`

#### `Board`

Handles all board-related operations, including:

* Initializing the board
* Displaying the board
* Placing moves
* Checking for a winner
* Detecting a draw

#### `Game`

Controls the game loop by:

* Managing player turns
* Accepting user input
* Validating moves
* Checking for wins or draws
* Switching players

#### `mainmethod`

The entry point of the application that starts the game.

## How to Play

1. Run the program.
2. Player **X** starts first.
3. Enter the row and column numbers (0–2) separated by a space.

Example:

```text
Player X Enter row and column:
1 2
```

Board Example:

```text
X|O|-
-|-|X
O|X|-
```

The game ends when:

* A player gets three marks in a row, column, or diagonal.
* All cells are filled, resulting in a draw.

## Technologies Used

* Java
* Eclipse IDE
* Object-Oriented Programming (OOP)

## Concepts Demonstrated

* Classes and Objects
* Enums
* Encapsulation
* Arrays (2D Array)
* Loops
* Conditional Statements
* User Input using `Scanner`
* Method Design
* Game Logic Implementation

## Future Improvements

* Graphical User Interface (Swing or JavaFX)
* Single-player mode against the computer
* Minimax AI implementation
* Input exception handling
* Restart game option
* Scoreboard
* Better board formatting

## Author

**Rehan Arshad**

GitHub: https://github.com/rehanarshad962

## License

This project is created for learning and educational purposes.
