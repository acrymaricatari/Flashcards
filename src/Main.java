package src;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Flashcards!");

        Database data = new Database();

        //Tests
        data.flashcards.add(new Flashcard("Hello!", "World!"));
        data.flashcards.add(new Flashcard("Goodbye!", "Sayonara!"));
        data.flashcards.add(new Flashcard("What was it?", "Your wish!"));

        boolean inProgram = true;

        boolean inMenu = true;
        int menuOption = 0;

        int editFlashcardOption = 0;
        boolean changed = false;

        int gameOption = 0;

        Scanner scan = new Scanner(System.in);
        while (inProgram) {
            if (inMenu) {
                System.out.println("[-----------------------------]");
                System.out.println("[----------MAIN MENU----------]");
                System.out.println("[-----------------------------]");
                System.out.print("[1] - Game\n[2] - Edit Flashcards\n[0] - Exit\nEnter Option: ");
                while (true) {
                    try {
                        menuOption = Integer.parseInt(scan.nextLine());
                        if (menuOption < 0 || menuOption > 2) {
                            System.out.println("Please type an integer between 0-2.");
                            System.out.print("Enter Option: ");
                        } else {
                            inMenu = false;
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please type an integer between 0-2.");
                        System.out.print("Enter Option: ");
                    }
                }
            }

            switch (menuOption) {
                case 0:
                    System.out.println("Thanks for using Flashcards!");
                    inProgram = false;
                    break;
                case 1: //GAME
                    inMenu = false;
                    System.out.println("[-----------------------------]");
                    System.out.println("[---------GAME MODES----------]");
                    System.out.println("[-----------------------------]");
                    System.out.print("[1] - Flashcard Mode\n[2] - Write Mode\n[3] - Chain Mode\n[0] - Exit\nEnter Option: ");
                    while (true) {
                        try {
                            gameOption = Integer.parseInt(scan.nextLine());
                            if (gameOption < 0 || gameOption > 3) {
                                System.out.println("Please type an integer between 0-3.");
                                System.out.print("Enter Option: ");
                            } else {
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Please type an integer between 0-3.");
                            System.out.print("Enter Option: ");
                        }
                    }
                    switch (gameOption) {
                        case 0: //EXIT TO MENU
                            inMenu = true;
                            break;
                        case 1: //FLASHCARD MODE
                            flashcardMode(data);
                            break;
                        case 2: //WRITE MODE
                            writeMode(data);
                            break;
                        case 3: //CHAIN MODE
                            chainMode(data);
                            break;
                    }
                    break;
                case 2: //EDIT FLASHCARDS
                    inMenu = false;
                    while (true) {
                        if (inMenu) {
                            break;
                        }
                        System.out.println("[-----------------------------]");
                        System.out.println("[-------EDIT FLASHCARDS-------]");
                        System.out.println("[-----------------------------]");
                        System.out.print("[1] - View Flashcards\n[2] - Add Flashcard\n[3] - Remove Flashcard(s)\n[4] - Change Flashcards\n[0] - Exit\nEnter Option: ");
                        while (true) {
                            try {
                                editFlashcardOption = Integer.parseInt(scan.nextLine());
                                if (editFlashcardOption < 0 || editFlashcardOption > 4) {
                                    System.out.println("Please type an integer between 0-4.");
                                    System.out.print("Enter Option: ");
                                } else {
                                    break;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Please type an integer between 0-4.");
                                System.out.print("Enter Option: ");
                            }
                        }
                        switch (editFlashcardOption) {
                            case 0: //EXIT TO MENU
                                inMenu = true;
                                break;
                            case 1:
                                System.out.println(data.displayFlashcards());
                                System.out.println("Type anything to exit.");
                                scan.nextLine();
                                break;
                            case 2: //MAKE FLASHCARD
                                while (true) {
                                    data.makeFlashcard();
                                    System.out.println("Added new flashcard. There are now " + data.getFlashcards().length + " flashcards.");
                                    if (finishedMessage()) {
                                        inMenu = true;
                                        break;
                                    }
                                }
                                break;

                            case 3: //REMOVE FLASHCARD
                                changed = false;
                                System.out.println("[-----------------------------]");
                                System.out.println("[-------SELECT FLASHCARD------]");
                                System.out.println("[-----------------------------]");
                                System.out.println(data.displayFlashcards());
                                while (true) {
                                    if (changed) {
                                        System.out.println(data.displayFlashcards());
                                    }
                                    try {
                                        System.out.print("[0] - Exit\nEnter Option: ");
                                        int option = Integer.parseInt(scan.nextLine());
                                        if (option < 0 || option > data.getFlashcards().length) {
                                            System.out.println("Please type an integer between 0-" + data.getFlashcards().length + ".");
                                            System.out.print("Enter Option: ");
                                        } else {
                                            if (option != 0) {
                                                changed = true;
                                                data.removeFlashcard(data.getFlashcards()[option - 1]);
                                                System.out.println("Removed flashcard " + option + ". There are now " + data.getFlashcards().length + " flashcards.");
                                                if (finishedMessage()) {
                                                    inMenu = true;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    } catch (NumberFormatException e) {
                                        System.out.println("Please type an integer between 0-" + data.getFlashcards().length + ".");
                                        System.out.print("Enter Option: ");
                                    }
                                }
                                break;
                            case 4: //CHANGE FLASHCARD
                                changed = false;
                                System.out.println("[-----------------------------]");
                                System.out.println("[-------SELECT FLASHCARD------]");
                                System.out.println("[-----------------------------]");
                                System.out.println(data.displayFlashcards());
                                while (true) {
                                    if (changed) {
                                        System.out.println(data.displayFlashcards());
                                    }
                                    try {
                                        System.out.print("[0] - Exit\nEnter Option: ");
                                        int option = Integer.parseInt(scan.nextLine());
                                        if (option < 0 || option > data.getFlashcards().length) {
                                            System.out.println("Please type an integer between 0-" + data.getFlashcards().length + ".");
                                            System.out.print("Enter Option: ");
                                        } else {
                                            if (option != 0) {
                                                while (true) {
                                                    System.out.print("[1] - Change Term\n[2] - Change Answer\n[3] - Starred On/Off\n[0] - Exit\nEnter Option: ");
                                                    try {
                                                        int option2 = Integer.parseInt(scan.nextLine());
                                                        if (option2 < 0 || option2 > 3) {
                                                            System.out.println("Please type an integer between 0-3.");
                                                            System.out.print("Enter Option: ");
                                                        } else {
                                                            switch (option2) {
                                                                case 0: //EXIT TO FINISHED
                                                                    break;
                                                                case 1: //CHANGE TERM
                                                                    changed = true;
                                                                    String newTerm = "";
                                                                    while (true) {
                                                                        System.out.print("Enter new term: ");
                                                                        newTerm = scan.nextLine();
                                                                        if (!newTerm.isEmpty()) {
                                                                            break;
                                                                        } else {
                                                                            System.out.println("Please type an valid string.");
                                                                            System.out.print("Enter Option: ");
                                                                        }
                                                                    }
                                                                    String oldTerm = data.getFlashcards()[option - 1].getTerm();
                                                                    data.changeTerm(data.getFlashcards()[option - 1], newTerm);
                                                                    System.out.println("Changed flashcard " + option + "'s term from \"" + oldTerm + "\" to "
                                                                            + "\"" + newTerm + "\".");
                                                                    break;
                                                                case 2: //CHANGE ANSWER
                                                                    changed = true;
                                                                    String newAnswer = "";
                                                                    while (true) {
                                                                        System.out.print("Enter new answer: ");
                                                                        newAnswer = scan.nextLine();
                                                                        if (!newAnswer.isEmpty()) {
                                                                            break;
                                                                        } else {
                                                                            System.out.println("Please type an valid string.");
                                                                            System.out.print("Enter Option: ");
                                                                        }
                                                                    }
                                                                    String oldAnswer = data.getFlashcards()[option - 1].getAnswer();
                                                                    data.changeAnswer(data.getFlashcards()[option - 1], newAnswer);
                                                                    System.out.println("Changed flashcard " + option + "'s answer from \"" + oldAnswer + "\" to "
                                                                            + "\"" + newAnswer + "\".");
                                                                    break;
                                                                case 3: //CHANGE STARRED
                                                                    changed = true;
                                                                    boolean oldStarred = data.getFlashcards()[option - 1].getStarred();
                                                                    data.changeStarred(data.getFlashcards()[option - 1]);
                                                                    System.out.println("Changed flashcard " + option + "'s starred status from \"" + oldStarred + "\" to "
                                                                            + "\"" + data.getFlashcards()[option - 1].getStarred() + "\".");
                                                                    break;
                                                                default:
                                                                    throw new IllegalStateException("Unexpected value: " + option2);
                                                            }
                                                            break;
                                                        }
                                                    } catch (NumberFormatException e) {
                                                        System.out.println("Please type an integer between 0-3.");
                                                        System.out.print("Enter Option: ");
                                                    }
                                                }
                                                if (finishedMessage()) {
                                                    inMenu = true;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    } catch (NumberFormatException e) {
                                        System.out.println("Please type an integer between 0-" + data.getFlashcards().length + ".");
                                        System.out.print("Enter Option: ");
                                    }
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unexpected value: " + editFlashcardOption);
                        }
                    }
            }
        }


    }
    public static boolean finishedMessage() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Finished?");
        System.out.print("[0] - Yes\n[1] - No\nEnter Option: ");
        while (true) {
            try {
                int option2 = Integer.parseInt(scan.nextLine());
                if (option2 < 0 || option2 > 1) {
                    System.out.println("Please type an integer between 0-1.");
                    System.out.print("Enter Option: ");
                } else {
                    switch (option2) {
                        case 0:
                            return true;
                        case 1:
                            return false;
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type an integer between 0-1.");
                System.out.print("Enter Option: ");
            }
        }
    }

    public static void flashcardMode(Database usableData) {
        System.out.println("[--------FLASHCARD MODE-------]");
        Scanner scan = new Scanner(System.in);
        ArrayList<Flashcard> gameFlashcards = new ArrayList<>();

        boolean lookingAtFlashcard = false;
        boolean inMode = true;
        while (inMode) {
            gameFlashcards.clear();
            boolean starred = askStarred(usableData);
            boolean termOrAnswer = askDisplayingTermOrAnswerFirst(usableData); //false is term, true is answer
            boolean random = askRandom(usableData);

            int index = 0;
            if (starred) {
                for (Flashcard f : usableData.getFlashcards()) {
                    if (usableData.getFlashcards()[index].getStarred()) {
                        gameFlashcards.add(f);
                    }
                    index++;
                }
            } else {
                for (Flashcard f : usableData.getFlashcards()) {
                    gameFlashcards.add(f);
                }
            }

            if (random) {
                Collections.shuffle(gameFlashcards);
            }

            int count = 0;
            for (Flashcard f : gameFlashcards) {
                count++;
                lookingAtFlashcard = true;
                while (lookingAtFlashcard) {
                    if (!termOrAnswer) { //TERM
                        if (f.getStarred()) {
                            System.out.println("{" + count + "} [STARRED] [TERM]: " + f.getTerm());
                            System.out.print("[0] - See answer\n[1] - Next flashcard\n[2] - Unstar this flashcard\nEnter option: ");
                        } else {
                            System.out.println("{" + count + "} [TERM]: " + f.getTerm());
                            System.out.print("[0] - See answer\n[1] - Next flashcard\n[2] - Star this flashcard\nEnter option: ");
                        }
                    } else { //ANSWER
                        if (f.getStarred()) {
                            System.out.println("{" + count + "} [STARRED] [ANSWER]: " + f.getAnswer());
                            System.out.print("[0] - See term\n[1] - Next flashcard\n[2] - Unstar this flashcard\nEnter option: ");
                        } else {
                            System.out.println("{" + count + "} [ANSWER]: " + f.getAnswer());
                            System.out.print("[0] - See term\n[1] - Next flashcard\n[2] - Star this flashcard\nEnter option: ");
                        }
                    }

                    while (true) {
                        try {
                            int option2 = Integer.parseInt(scan.nextLine());
                            if (option2 < 0 || option2 > 2) {
                                System.out.println("Please type an integer between 0-2.");
                                System.out.print("Enter Option: ");
                            } else {
                                switch (option2) {
                                    case 0: //SEE TERM/ANSWER
                                        if (termOrAnswer) {
                                            termOrAnswer = false;
                                        } else {
                                            termOrAnswer = true;
                                        }
                                        break;
                                    case 1: //NEXT FLASHCARD
                                        lookingAtFlashcard = false;
                                        break;
                                    case 2: //STAR/UNSTAR
                                        if (f.getStarred()) {
                                            f.setStarred(false);
                                            System.out.println("Unstarred flashcard.");
                                        } else {
                                            f.setStarred(true);
                                            System.out.println("Starred flashcard.");
                                        }
                                        break;
                                    default:
                                        throw new IllegalStateException("Unexpected value: " + option2);
                                }
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Please type an integer between 0-1.");
                            System.out.print("Enter Option: ");
                        }
                    }
                }
            }
            System.out.println("Flashcard mode finished! Would you like to restart?");
            System.out.println("[0] - Yes\n[1] - No");
            while (true) {
                try {
                    int option2 = Integer.parseInt(scan.nextLine());
                    if (option2 < 0 || option2 > 1) {
                        System.out.println("Please type an integer between 0-2.");
                        System.out.print("Enter Option: ");
                    } else {
                        switch (option2) {
                            case 0: //RESTART
                                break;
                            case 1: //EXIT TO GAME MENU
                                inMode = false;
                                break;
                            default:
                                throw new IllegalStateException("Unexpected value: " + option2);
                        }
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please type an integer between 0-1.");
                    System.out.print("Enter Option: ");
                }
            }
        }
    }

    public static void writeMode(Database usableData) {
        System.out.println("[---------WRITE MODE----------]");
        Scanner scan = new Scanner(System.in);
        ArrayList<Flashcard> gameFlashcards = new ArrayList<>();
        boolean inMode = false;
        while (inMode) {
            gameFlashcards.clear();
            boolean starred = askStarred(usableData);
            boolean termOrAnswer = askDisplayingTermOrAnswerFirst(usableData); //false is term, true is answer
            boolean random = askRandom(usableData);
            int index = 0;
            if (starred) {
                for (Flashcard f : usableData.getFlashcards()) {
                    if (usableData.getFlashcards()[index].getStarred()) {
                        gameFlashcards.add(f);
                    }
                    index++;
                }
            } else {
                for (Flashcard f : usableData.getFlashcards()) {
                    gameFlashcards.add(f);
                }
            }

            if (random) {
                Collections.shuffle(gameFlashcards);
            }
        }
    }

    public static void chainMode(Database usableData) {
        System.out.println("[----------CHAIN MODE---------]");
        Scanner scan = new Scanner(System.in);
        ArrayList<Flashcard> gameFlashcards = new ArrayList<>();
        /*
        can have starred only
        randomized on default
        term or answer or both, so it's an integer 0-2
        multiple choice (4 choices), true or false, or written
        written can be set to be case-sensitive or not
         */
        boolean starred = false;
        boolean random = false;
        boolean termOrAnswer = false; //false is term, true is answer
        boolean lookingAtQuestion = false;
        boolean doingTest = true;
        while (true) {
            gameFlashcards.clear();
            System.out.println("Starred flashcards only?");
            System.out.print("[0] - Yes\n[1] - No\nEnter option: ");
            while (true) {
                try {
                    int option2 = Integer.parseInt(scan.nextLine());
                    if (option2 < 0 || option2 > 1) {
                        System.out.println("Please type an integer between 0-1.");
                        System.out.print("Enter Option: ");
                    } else {
                        switch (option2) {
                            case 0:
                                boolean hasStarred = false;
                                for (Flashcard f : usableData.getFlashcards()) {
                                    if (f.getStarred()) {
                                        hasStarred = true;
                                    }
                                }
                                if (hasStarred) {
                                    starred = true;
                                } else {
                                    System.out.println("No starred flashcards found. Defaulting to flashcard mode without starred flashcards.");
                                }
                                break;
                            case 1:
                                break;
                            default:
                                throw new IllegalStateException("Unexpected value: " + option2);
                        }
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please type an integer between 0-1.");
                    System.out.print("Enter Option: ");
                }
            }
        }
    }

    public static boolean askStarred(Database usableData) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Starred flashcards only?");
        System.out.print("[0] - Yes\n[1] - No\nEnter option: ");
        while (true) {
            try {
                int option2 = Integer.parseInt(scan.nextLine());
                if (option2 < 0 || option2 > 1) {
                    System.out.println("Please type an integer between 0-1.");
                    System.out.print("Enter Option: ");
                } else {
                    switch (option2) {
                        case 0:
                            boolean hasStarred = false;
                            for (Flashcard f : usableData.getFlashcards()) {
                                if (f.getStarred()) {
                                    hasStarred = true;
                                }
                            }
                            if (hasStarred) {
                                return true;
                            } else {
                                System.out.println("No starred flashcards found. Defaulting to flashcard mode without starred flashcards.");
                                return false;
                            }
                        case 1:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected value: " + option2);
                    }
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type an integer between 0-1.");
                System.out.print("Enter Option: ");
            }
        }
        return false;
    }

    public static boolean askDisplayingTermOrAnswerFirst(Database usableData) {
        //false = term
        //true = answer
        Scanner scan = new Scanner(System.in);
        System.out.println("Show term or answer first?");
        System.out.print("[0] - Term\n[1] - Answer\nEnter option: ");
        while (true) {
            try {
                int option2 = Integer.parseInt(scan.nextLine());
                if (option2 < 0 || option2 > 1) {
                    System.out.println("Please type an integer between 0-1.");
                    System.out.print("Enter Option: ");
                } else {
                    switch (option2) {
                        case 0:
                            return false;
                        case 1:
                            return true;
                        default:
                            throw new IllegalStateException("Unexpected value: " + option2);
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type an integer between 0-1.");
                System.out.print("Enter Option: ");
            }
        }
    }

    public static boolean askRandom(Database usableData) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Random order?");
        System.out.print("[0] - Yes\n[1] - No\nEnter option: ");
        while (true) {
            try {
                int option2 = Integer.parseInt(scan.nextLine());
                if (option2 < 0 || option2 > 1) {
                    System.out.println("Please type an integer between 0-1.");
                    System.out.print("Enter Option: ");
                } else {
                    switch (option2) {
                        case 0:
                            return true;
                        case 1:
                            return false;
                        default:
                            throw new IllegalStateException("Unexpected value: " + option2);
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type an integer between 0-1.");
                System.out.print("Enter Option: ");
            }
        }
    }

    public static Question[] generateQuestions(ArrayList<Flashcard> flashcards, int questionCount,
                                          int termOrAnswerOrBoth, boolean QmultiChoice,
                                          boolean QtrueFalse, boolean Qwritten,
                                          boolean caseSensitive) {
        Question[] newQuestions = new Question[questionCount];

        HashSet<Flashcard> usedFlashcards = new HashSet<>();
        ArrayList<Integer> questionTypes = new ArrayList<>();

        if (QmultiChoice) questionTypes.add(0);
        if (QtrueFalse) questionTypes.add(1);
        if (Qwritten) questionTypes.add(2);

        if (questionCount > flashcards.size()) {
            questionCount = flashcards.size();
        }

        for (int i = 0; i < questionCount; i++) {
            Flashcard selectedFlashcard;

            do {
                int randomizedIndex = (int) (Math.random() * flashcards.size());
                selectedFlashcard = flashcards.get(randomizedIndex);
            } while (usedFlashcards.contains(selectedFlashcard));

            usedFlashcards.add(selectedFlashcard);
            int randomizedResponse = termOrAnswerOrBoth;
            if (termOrAnswerOrBoth == 2) {
                randomizedResponse = (int) (Math.random() * 2);
            }
            int randomizedQuestionType = questionTypes.get((int) (Math.random() * questionTypes.size()));

            if (randomizedQuestionType == 2) {
                newQuestions[i] = new Question(selectedFlashcard, randomizedResponse, randomizedQuestionType, caseSensitive);
            } else {
                newQuestions[i] = new Question(selectedFlashcard, randomizedResponse, randomizedQuestionType);
            }
        }
        return newQuestions;

    }
}

