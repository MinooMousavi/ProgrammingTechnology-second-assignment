# Rubik's Clock Game

## Overview
This project is a Java implementation of the **Rubik's Clock** puzzle, developed as part of the Programming Technology course.  
The game is built in **Java** using **NetBeans IDE**.

## Game Description
- The game board consists of a **3x3 grid of clocks** (9 clocks in total).  
- Each clock displays an hour value between **1 and 12**.  
- The initial state of the clocks is **randomized**.  
- There are **4 buttons** on the board, each placed between four adjacent clocks.  
- Pressing a button increases the hour value of the four adjacent clocks by **+1**.  

### Winning Condition
The player wins if **all clocks show 12**.  

When the game is solved:
- A **message box** displays how many steps the player took.  
- A **new game** is started automatically.  

### Features
- Randomized initial clock setup.  
- Step counter to track moves.  
- Automatic new game after completion.  
- Option to **restart** the game at any time.  

## How to Run
1. Open the project in **NetBeans IDE**.  
2. Build and run the project.  
3. Play the game by clicking the buttons to adjust the clocks.  

## Technologies Used
- **Java** (core implementation)  
- **NetBeans IDE** (development environment)  
- **Swing** (for GUI components)  

---
