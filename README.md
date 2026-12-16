# Custom Snake Game - CompSci Final Project

This repository is for my final project of my introductory computer science class. For the project I have decided to make my own version of snake that contains fruits and saves scores.



![Snake Game in Action](documents/Snake Game.png "Snake Game in Action")



### Features

* Snake game with three unique fruits

  * Normal (red) fruit: Increases your length by 1 and score by 10
  * Super (cyan) fruit: Increases your length by 3 and score by 25
  * Rotten (black) fruit: Decreases score by 50
* Score saving and a leaderboard!



### Running the Game

It's easy! All you need to do is download the latest release (or source code), and run the .bat file.



### Packages and Classes

##### gui package

* SnakeGame class: Includes the main method, responsible for gui window creation
* GameWindow class: Defines game grid, keybinds, game timer, and frame drawing

##### snakeGame package

* Board class: Tracks what type of cells are stored in each coordinate
* Cell class: Defines individual cells on the board: Coordinates and cell type
* CellType enum: Defines allowed cell types and a color for them
* Direc enum: Defines allowed directions (Up, Down, Left, Right)
* Fruit interface: Implemented by each fruit class to ensure each fruit has a score and length change associated with it
* MainGame class: Responsible for all the game logic. Fruit and snake cell updates, collision detection, growing the snake, changing the score, etc.
* NormalFruit, SuperFruit, and RottenFruit classes: Subclasses of cell, defines location, fruit type, score, and length change for each
* Player class: Holds username and score information for a given player
* ScoreManager class: Handles storing/retrieving player information and scores from the score.txt file

##### tests package

* PublicTests class: Tests to troubleshoot player information and score manager primarily
* ReleaseTests class: Like public tests, but holds tests that modify the scores.txt file (so other tests don't constantly change it)



### Challenges

##### Swing

&#x09;Swing was an extremely difficult annoying library to use, I spent way too much time trying to set up graphics display and game updating. It was worth it though, I think the game looks really cool and I did get more experience with using methods/classes from other packages (that I created).

##### Bit off more than I could chew (Almost)

&#x09;This project took way more classes and way more methods than I would have expected, and it was hard. But I learned a lot and I got it done on time without sacrificing too much in finals week.

##### Various new things I learned

* What lambda statements are and how to use them
* How to use Enum files (They were very useful in this project)
* Some swing, a lot of it I will forget but I do have the basics in my head
* What a Runnable is and how to use it
* How to export a .jar file and use a .bat file to run the game without the IDE



### AI Disclosure

&#x09;There are no full methods/significant portions of code written by AI in this project. AI was primarily used to suggest/direct me methods that might be useful. Most of this usage is regarding Swing and file I/O. It would not be efficient use of my time during finals week to try and learn swing from the ground up, which is where AI was used to learn the parts and concepts of swing or file I/O that were relevant to my project (i.e. Swing inputMap vs. actionMap and how to use it). AI was also used for ideas to troubleshoot bugs when I was stuck for awhile on the same thing. AI had no creative direction over the features or functionality of this game.





