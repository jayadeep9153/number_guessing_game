# Number Guessing Game

A simple **CLI-based Number Guessing Game** in Java.  
The computer randomly selects a number between 1 and 100, and the player must guess it within a limited number of attempts. Difficulty levels determine the number of chances.

---

## Features

- Select difficulty level: **Easy (10 chances)**, **Medium (5 chances)**, **Hard (3 chances)**
- Displays the number of attempts taken to guess the number
- Exit option to quit the game at any time
- CLI-based interactive game

---

## Usage

Sample gameplay:

```plaintext
Welcome to the Number Guessing Game!
I'm thinking of a number between 1 and 100.

Please select the difficulty level:
1. Easy (10 chances)
2. Medium (5 chances)
3. Hard (3 chances)
4. Exit
Enter your choice: 2

Great! You have selected the Medium difficulty level.
Let's start the game!

Enter your guess: 50
Incorrect! The number is less than 50.
Enter your guess: 25
Incorrect! The number is greater than 25.
Enter your guess: 35
Incorrect! The number is less than 35.
Enter your guess: 30
Congratulations! You guessed the correct number in 4 attempts.
```

---

## How it works

1.The game starts with a welcome message.

2.The user chooses a difficulty level.

3.The computer generates a random number between 1 and 100.

4.The user guesses the number, receiving hints after each attempt.

5.The game ends when the user guesses correctly or runs out of attempts.

---
Project URL: https://roadmap.sh/projects/number-guessing-game