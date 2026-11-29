# Flashcard Guru

A Java program for flashcard-based studying, with various modes to help with studying flashcards. 

## Demo

[Watch Demo](https://youtu.be/UUihvpevLmk)

## The Problem

Popular flashcard-based study apps like Quizlet and Knowt require an internet connection to use their features, like the Learn or Test modes, or even to use the website itself. The connection on campus isn't consistently good, so students need a study tool that isn't limited by internet connection.

## How It Works

Flashcard Guru operates through the terminal, with each input being run through various try-catch blocks in order to go through different menus. These menus include features like editing flashcards, which modifies flashcards through two classes, Database and Flashcard, allowing you to view, add, remove, and change flashcards without errors. Additionally, another menu is the game menu, which allows you to go to the Flashcard, Write, or Chain mode, each having its own configuration settings to construct the games, having to use HashSet, ArrayLists, and Collections in order to make it possible for the user. Even mercy requests are implemented, where incorrect answers can be turned into correct ones, given a user error.

![System diagram](System_Diagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Scanner, ArrayList, Collections, Arrays, HashSet
- **External tools:** No external tools

## Setup

To get the program, clone the repository into your system.

```bash
git clone https://github.com/acrymaricatari/Flashcards
```

## Usage

To run the program, follow these commands:

```bash
cd Flashcards
cd src
java FlashcardGuru.java
```

## Roadmap
- [X] Construct flashcard objects with starred boolean
- [ ] Construct flashcard objects with a “confidence” level
- [X] Flashcard mode, which displays each flashcard one by one, can be flipped to look at terms/definitions.
- [X] Write mode, which goes through every flashcard and prompts the user to guess the flashcard's term/definition. Can be configured to be case-sensitive.
- [ ] Learn mode, similar to Quizlet and Knowt, changes the “confidence” level. If the user gets the question wrong, the user can correct it to say they got it right.
- [ ] Test mode, which randomizes the flashcards to make multiple choice, written, or true/false. User will choose which question to answer when the test is made, along with a “done” button to finish.
- [X] “Chain” mode, original game mode where you try to get as many questions correct as possible, sets a static high score.
- [ ] Scale up to a GUI-based app, instead of a terminal-based program.


## Author

Colin Sirait, https://github.com/acrymaricatari
