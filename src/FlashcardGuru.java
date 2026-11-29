package src;

import java.util.*;

public class FlashcardGuru {
    public static void main(String[] args) {
        System.out.println("Welcome to Flashcard Guru!");

        Database data = new Database();

        //Tests
        data.flashcards.add(new Flashcard("Hello!", "World!"));
        data.flashcards.add(new Flashcard("Goodbye!", "Sayonara!"));
        data.flashcards.add(new Flashcard("What was it?", "Your wish!"));

        boolean inProgram = true;

        boolean inMenu = true;
        int menuOption = 0;

        int editFlashcardOption;
        boolean changed;

        int gameOption;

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
                    System.out.println("Thanks for using Flashcard Guru!");
                    inProgram = false;
                    break;
                case 1: //GAME
                    if (data.getFlashcards() == null || data.getFlashcards().length == 0) {
                        System.out.println("Please make flashcards before starting a game!");
                        inMenu = true;
                        break;
                    }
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
                            inMenu = true;
                            break;
                        case 2: //WRITE MODE
                            writeMode(data);
                            inMenu = true;
                            break;
                        case 3: //CHAIN MODE
                            chainMode(data);
                            inMenu = true;
                            break;
                    }
                    break;
                case 2: //EDIT FLASHCARDS
                    while (!inMenu) {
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
                                if (data.getFlashcards().length == 0) {
                                    System.out.println("No flashcards left to remove.");
                                    break;
                                }
                                changed = false;

                                System.out.println("[-----------------------------]");
                                System.out.println("[-------SELECT FLASHCARD------]");
                                System.out.println("[-----------------------------]");
                                System.out.println(data.displayFlashcards());
                                while (true) {
                                    if (data.getFlashcards().length == 0) {
                                        System.out.println("No more flashcards left.");
                                        break;
                                    }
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
                                                    System.out.print("[1] - Change Term\n[2] - Change Definition\n[3] - Starred On/Off\n[0] - Exit\nEnter Option: ");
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
                                                                    String newTerm;
                                                                    while (true) {
                                                                        System.out.print("Enter new term: ");
                                                                        newTerm = scan.nextLine();
                                                                        if (newTerm != null && !newTerm.isEmpty()) {
                                                                            boolean isDuplicated = false;
                                                                            Flashcard selected = data.getFlashcards()[option - 1];
                                                                            for (Flashcard f : data.getFlashcards()) {
                                                                                if (f != selected && newTerm.equals(f.getTerm())
                                                                                        && selected.getDefinition().equals(f.getDefinition())) {
                                                                                    System.out.println("Change failed due to duplicate flashcard detection.. Please change the term or definition.");
                                                                                    System.out.print("Enter Option: ");
                                                                                    isDuplicated = true;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if (!isDuplicated) break;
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
                                                                case 2: //CHANGE DEFINITION
                                                                    changed = true;
                                                                    String newDefinition;
                                                                    while (true) {
                                                                        System.out.print("Enter new definition: ");
                                                                        newDefinition = scan.nextLine();
                                                                        if (newDefinition != null && !newDefinition.isEmpty()) {
                                                                            boolean isDuplicated = false;
                                                                            Flashcard selected = data.getFlashcards()[option - 1];
                                                                            for (Flashcard f : data.getFlashcards()) {
                                                                                if (f != selected && newDefinition.equals(f.getDefinition())
                                                                                        && selected.getTerm().equals(f.getTerm())) {
                                                                                    System.out.println("Change failed due to duplicate flashcard detection. Please change the term or definition.");
                                                                                    System.out.print("Enter Option: ");
                                                                                    isDuplicated = true;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if (!isDuplicated) break;
                                                                        } else {
                                                                            System.out.println("Please type an valid string.");
                                                                            System.out.print("Enter Option: ");
                                                                        }
                                                                    }
                                                                    String oldDefinition = data.getFlashcards()[option - 1].getDefinition();
                                                                    data.changeDefinition(data.getFlashcards()[option - 1], newDefinition);
                                                                    System.out.println("Changed flashcard " + option + "'s definition from \"" + oldDefinition + "\" to "
                                                                            + "\"" + newDefinition + "\".");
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
                                                if (changed && finishedMessage()) {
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

        boolean lookingAtFlashcard;
        boolean inMode = true;
        while (inMode) {
            gameFlashcards.clear();
            boolean starred = askStarred(usableData);
            boolean termOrDefinition = askAnswerWithTermOrDefinitionFirst(); //false is term, true is definition
            boolean termOrDefinition2 = termOrDefinition; //to change back once termOrDefinition gets changed mid round
            boolean random = askRandom();

            int index = 0;
            if (starred) {
                for (Flashcard f : usableData.getFlashcards()) {
                    if (usableData.getFlashcards()[index].getStarred()) {
                        gameFlashcards.add(f);
                    }
                    index++;
                }
            } else {
                gameFlashcards.addAll(Arrays.asList(usableData.getFlashcards()));
            }

            if (random) {
                Collections.shuffle(gameFlashcards);
            }

            System.out.println("[-----------------------------]");
            System.out.println("[--------FLASHCARD MODE-------]");
            System.out.println("[-----------------------------]");
            System.out.println("Settings: ");

            if (starred) {
                System.out.println("Using STARRED Flashcards");
            } else {
                System.out.println("Using ALL Flashcards");
            }

            if (termOrDefinition) {
                System.out.println("Answering with TERM");
            } else {
                System.out.println("Answering with DEFINITION");
            }

            if (random) {
                System.out.println("Random order: ON");
            } else {
                System.out.println("Random order: OFF");
            }

            System.out.println("Type anything to begin Flashcard Mode!");
            scan.nextLine();

            int count = 0;
            for (Flashcard f : gameFlashcards) {
                termOrDefinition = termOrDefinition2;
                count++;
                lookingAtFlashcard = true;
                while (lookingAtFlashcard) {
                    System.out.println();
                    if (termOrDefinition) { //DISPLAYING TERM, ANSWERING WITH DEFINITION
                        if (f.getStarred()) {
                            System.out.println("{" + count + "} [STARRED] [TERM]: " + f.getTerm());
                            System.out.println();
                            System.out.print("[0] - See definition\n[1] - Next flashcard\nType nothing to unstar this flashcard.\nEnter option: ");
                        } else {
                            System.out.println("{" + count + "} [TERM]: " + f.getTerm());
                            System.out.println();
                            System.out.print("[0] - See definition\n[1] - Next flashcard\nType nothing to star this flashcard.\nEnter option: ");
                        }
                    } else { //DISPLAYING DEFINITION, ANSWERING WITH TERM
                        if (f.getStarred()) {
                            System.out.println("{" + count + "} [STARRED] [DEFINITION]: " + f.getDefinition());
                            System.out.println();
                            System.out.print("[0] - See term\n[1] - Next flashcard\nType nothing to unstar this flashcard.\nEnter option: ");
                        } else {
                            System.out.println("{" + count + "} [DEFINITION]: " + f.getDefinition());
                            System.out.println();
                            System.out.print("[0] - See term\n[1] - Next flashcard\nType nothing to star this flashcard.\nEnter option: ");
                        }
                    }

                    while (true) {
                        try {
                            String option2 = scan.nextLine();
                            if (option2.isBlank()) {
                                f.setStarred(!f.getStarred());
                                if (f.getStarred()) {
                                    System.out.println("Starred flashcard.");
                                    System.out.print("Enter Option: ");
                                } else {
                                    System.out.println("Unstarred flashcard.");
                                    System.out.print("Enter Option: ");
                                }
                            } else if (Integer.parseInt(option2) < 0 || Integer.parseInt(option2) > 1) {
                                System.out.println("Please type an integer between 0-1.");
                                System.out.print("Enter Option: ");
                            } else {
                                switch (Integer.parseInt(option2)) {
                                    case 0: //SEE TERM/DEFINITION
                                        termOrDefinition = !termOrDefinition;
                                        break;
                                    case 1: //NEXT FLASHCARD
                                        lookingAtFlashcard = false;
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

            System.out.println();
            System.out.println("Flashcard Mode finished! Would you like to restart?");
            System.out.println("[0] - Yes\n[1] - No");
            System.out.print("Enter Option: ");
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
        boolean inMode = true;
        while (inMode) {
            gameFlashcards.clear();
            boolean caseSensitive = askCaseSensitive();
            boolean starred = askStarred(usableData);
            boolean termOrDefinition = askAnswerWithTermOrDefinitionFirst(); //false is term, true is definition
            boolean random = askRandom();
            int index = 0;
            if (starred) {
                for (Flashcard f : usableData.getFlashcards()) {
                    if (usableData.getFlashcards()[index].getStarred()) {
                        gameFlashcards.add(f);
                    }
                    index++;
                }
            } else {
                gameFlashcards.addAll(Arrays.asList(usableData.getFlashcards()));
            }
            if (random) {
                Collections.shuffle(gameFlashcards);
            }

            System.out.println("[-----------------------------]");
            System.out.println("[----------WRITE MODE---------]");
            System.out.println("[-----------------------------]");
            System.out.println("Settings: ");

            if (caseSensitive) {
                System.out.println("Case-sensitive answers: ON");
            } else {
                System.out.println("Case-sensitive answers: OFF");
            }

            if (starred) {
                System.out.println("Using STARRED Flashcards");
            } else {
                System.out.println("Using ALL Flashcards");
            }

            if (termOrDefinition) {
                System.out.println("Answering with TERM");
            } else {
                System.out.println("Answering with DEFINITION");
            }

            if (random) {
                System.out.println("Random order: ON");
            } else {
                System.out.println("Random order: OFF");
            }

            System.out.println("Type anything to begin Write Mode!");
            scan.nextLine();

            int count = 0;
            int correct = 0;
            for (Flashcard f : gameFlashcards) {
                boolean mercy = false; //if wrong, user can veto to say they were right
                count++;
                while (true) {
                    System.out.println();
                    if (termOrDefinition) { //DISPLAYING TERM, ANSWERING WITH DEFINITION
                        if (f.getStarred()) {
                            System.out.println("{" + count + "} [STARRED] [TERM]: " + f.getTerm());
                            System.out.println();
                        } else {
                            System.out.println("{" + count + "} [TERM]: " + f.getTerm());
                            System.out.println();
                        }
                    } else { //DISPLAYING DEFINITION, ANSWERING WITH TERM
                        if (f.getStarred()) {
                            System.out.println("{" + count + "} [STARRED] [DEFINITION]: " + f.getDefinition());
                            System.out.println();
                        } else {
                            System.out.println("{" + count + "} [DEFINITION]: " + f.getDefinition());
                            System.out.println();
                        }
                    }

                    if (f.getStarred()) {
                        System.out.println("Enter nothing to unstar this flashcard.");
                    } else {
                        System.out.println("Enter nothing to star this flashcard.");
                    }

                    if (termOrDefinition) { //DISPLAYING TERM, ANSWERING WITH DEFINITION
                        System.out.print("Enter definition: ");
                    } else { //DISPLAYING DEFINITION, ANSWERING WITH TERM
                        System.out.print("Enter term: ");
                    }

                    String response = scan.nextLine();
                    if (response.isBlank()) {
                        f.setStarred(!f.getStarred());
                        if (f.getStarred()) {
                            System.out.println("Starred flashcard.");
                        } else {
                            System.out.println("Unstarred flashcard.");
                        }
                    } else if (!caseSensitive) {
                        if (termOrDefinition) { //ANSWERING WITH DEFINITION
                            if (response.equalsIgnoreCase(f.getDefinition())) {
                                correct++;
                                System.out.println("Correct! " + correct + "/" + gameFlashcards.size() + " questions correct.");
                            } else {
                                System.out.println("Incorrect. " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                System.out.println("Correct definition: " + f.getDefinition());
                                mercy = true;
                            }
                        } else { //ANSWERING WITH TERM
                            if (response.equalsIgnoreCase(f.getTerm())) {
                                correct++;
                                System.out.println("Correct! " + correct + "/" + gameFlashcards.size() + " questions correct.");
                            } else {
                                System.out.println("Incorrect. " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                System.out.println("Correct term: " + f.getTerm());
                                mercy = true;
                            }
                        }
                        break;
                    } else {
                        if (termOrDefinition) { //ANSWERING WITH DEFINITION
                            if (response.equals(f.getDefinition())) {
                                correct++;
                                System.out.println("Correct! " + correct + "/" + gameFlashcards.size() + " questions correct.");
                            } else {
                                System.out.println("Incorrect. " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                System.out.println("Correct Definition: " + f.getDefinition());
                                mercy = true;
                            }
                        } else { //ANSWERING WITH TERM
                            if (response.equals(f.getTerm())) {
                                correct++;
                                System.out.println("Correct! " + correct + "/" + gameFlashcards.size() + " questions correct.");
                            } else {
                                System.out.println("Incorrect. " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                System.out.println("Correct Term: " + f.getTerm());
                                mercy = true;
                            }
                        }
                        break;
                    }
                }
                if (mercy) {
                    System.out.println("Mark as correct?");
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
                                        correct++;
                                        System.out.println("Changed to correct. " + correct + "/" + gameFlashcards.size() + " questions correct.");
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

            System.out.println();
            System.out.println("Write Mode finished!");
            if (correct == 0) {
                System.out.println("Score: 0%");
            } else {
                System.out.println("Score: " + String.format("%.2f", 100 * (correct * 1.0 / gameFlashcards.size())) + "%");
            }
            System.out.println(correct + " questions correct, out of " + gameFlashcards.size() + " questions.");
            System.out.println("Would you like to restart?");
            System.out.println("[0] - Yes\n[1] - No");
            System.out.print("Enter Option: ");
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

    public static void chainMode(Database usableData) {
        System.out.println("[----------CHAIN MODE---------]");
        Scanner scan = new Scanner(System.in);
        ArrayList<Flashcard> gameFlashcards = new ArrayList<>();
        /*
        can have starred only
        randomized on default
        term or definition or both, so it's an integer 0-2
        multiple choice (4 choices), true or false, or written, which can be set to be case-sensitive or not
         */
        boolean inMode = true;
        while (inMode) {
            gameFlashcards.clear();

            boolean caseSensitive;
            boolean starred = askStarred(usableData);

            int index = 0;
            if (starred) {
                for (Flashcard f : usableData.getFlashcards()) {
                    if (usableData.getFlashcards()[index].getStarred()) {
                        gameFlashcards.add(f);
                    }
                    index++;
                }
            } else {
                gameFlashcards.addAll(Arrays.asList(usableData.getFlashcards()));
            }

            Collections.shuffle(gameFlashcards);

            int answerWithTermOrAnswerOrBoth = askAnswerWithTermOrDefinitionOrBoth(); //0 = term, 1 = answer, 2 = both
            int[] questionTypesReference = askQuestionTypes(gameFlashcards, starred);

            if (questionTypesReference[2] == 1) {
                caseSensitive  = askCaseSensitive();
            } else {
                caseSensitive = false;
            }
            int questionCount = gameFlashcards.size();
            Question[] questions = generateQuestions(gameFlashcards, questionCount, answerWithTermOrAnswerOrBoth, questionTypesReference[0], questionTypesReference[1], questionTypesReference[2], caseSensitive);

            System.out.println("[-----------------------------]");
            System.out.println("[----------CHAIN MODE---------]");
            System.out.println("[-----------------------------]");
            System.out.println("Settings: ");

            System.out.print("Question types: ");
            String types = "";
            if (questionTypesReference[0] == 1) {
                types += "MULTIPLE CHOICE, ";
            }
            if (questionTypesReference[1] == 1) {
                types += "TRUE OR FALSE, ";
            }
            if (questionTypesReference[2] == 1) {
                types += "WRITTEN, ";
            }
            types = types.substring(0, types.length() - 2);
            System.out.println(types);

            if (caseSensitive) {
                System.out.println("Case-sensitive answers: ON");
            } else {
                System.out.println("Case-sensitive answers: OFF");
            }

            if (starred) {
                System.out.println("Using STARRED Flashcards");
            } else {
                System.out.println("Using ALL Flashcards");
            }

            if (answerWithTermOrAnswerOrBoth == 0) {
                System.out.println("Answering with TERM");
            } else if (answerWithTermOrAnswerOrBoth == 1){
                System.out.println("Answering with DEFINITION");
            } else {
                System.out.println("Answering with BOTH TYPES");
            }

            System.out.println("Type anything to begin Write Mode!");
            scan.nextLine();

            int correct = 0;
            boolean mercy; //if wrong, user can veto to say they were right

            //RANDOMIZED RESPONSE

            //0 is answering with term
            //1 is answering with definition


            //RANDOMIZED QUESTION TYPE

            //0 is multiple choice
            //1 is true or false
            //2 is written
            int questionNumber = 0;
            int count = 0;
            int randomized = -1;
            String[][] multipleChoiceDisplay = null;
            int prevQuestionNumber = -1;

            questionLoop: while (true) { //to redisplay starred
                mercy = false;


                int response;
                String writtenResponse;
                System.out.println();
                if (questions[questionNumber].getRandomizedResponse() == 0) { //answering with term
                    if (questions[questionNumber].getFlashcard().getStarred()) {
                        System.out.println("{QUESTION " + (count + 1) + "} [STARRED] [DEFINITION]: " + questions[questionNumber].getFlashcard().getDefinition());
                    } else {
                        System.out.println("{QUESTION " + (count + 1) + "} [DEFINITION]: " + questions[questionNumber].getFlashcard().getDefinition());
                    }
                } else { //answering with definition
                    if (questions[questionNumber].getFlashcard().getStarred()) {
                        System.out.println("{QUESTION " + (count + 1) + "} [STARRED] [TERM]: " + questions[questionNumber].getFlashcard().getTerm());
                    } else {
                        System.out.println("{QUESTION " + (count + 1) + "} [TERM]: " + questions[questionNumber].getFlashcard().getTerm());
                    }
                }

                switch (questions[questionNumber].getRandomizedQuestionType()) {
                    case 0: //multiple choice
                        System.out.println();
                        if (prevQuestionNumber != questionNumber) {
                            multipleChoiceDisplay = generateMultipleChoiceDisplay(gameFlashcards, questions[questionNumber], questions[questionNumber].getRandomizedResponse());
                            prevQuestionNumber = questionNumber;
                        }
                        for (int i = 0; i < 4; i++) {
                            System.out.println("{" + (i + 1) + "} " + multipleChoiceDisplay[i][0]);
                        }

                        if (questions[questionNumber].getFlashcard().getStarred()) {
                            System.out.println("Enter nothing to unstar this flashcard.");
                        } else {
                            System.out.println("Enter nothing to star this flashcard.");
                        }
                        System.out.println();
                        if (questions[questionNumber].getRandomizedResponse() == 0) { //answering with term
                            System.out.print("Enter term: ");
                        } else { //answering with definition
                            System.out.print("Enter definition: ");
                        }

                        while (true) {
                            try {
                                String option2 = scan.nextLine();
                                if (option2.isBlank()) {
                                    questions[questionNumber].getFlashcard().setStarred(!questions[questionNumber].getFlashcard().getStarred());
                                    if (questions[questionNumber].getFlashcard().getStarred()) {
                                        System.out.println("Starred flashcard.");
                                    } else {
                                        System.out.println("Unstarred flashcard.");
                                    }

                                    continue questionLoop;
                                }

                                response = Integer.parseInt(option2);
                                if (response < 1 || response > 4) {
                                    System.out.println("Please type an integer between 1-4.");
                                    if (questions[questionNumber].getRandomizedResponse() == 0) { //answering with term
                                        System.out.print("Enter term: ");
                                    } else { //answering with definition
                                        System.out.print("Enter definition: ");
                                    }
                                } else {
                                    break;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Please type an integer between 1-4.");
                                if (questions[questionNumber].getRandomizedResponse() == 0) { //answering with term
                                    System.out.print("Enter term: ");
                                } else { //answering with definition
                                    System.out.print("Enter definition: ");
                                }
                            }
                        }

                        int correctRow = 0;
                        for (int i = 0; i < 4; i++) {
                            for (int j = 0; j < 2; j++) {
                                if (multipleChoiceDisplay[i][j].equals("1")) {
                                    correctRow = i + 1;
                                    break;
                                }
                            }
                        }

                        if (response != correctRow) {
                            System.out.println("Incorrect.");
                            if (questions[questionNumber].getRandomizedResponse() == 0) { //answering with term
                                System.out.println("Correct term: " + questions[questionNumber].getFlashcard().getTerm());
                            } else { //answering with definition
                                System.out.println("Correct definition: " + questions[questionNumber].getFlashcard().getDefinition());
                            }
                            mercy = true;
                        } else {
                            System.out.println("Correct!");
                            correct++;
                            System.out.println("Your score: " + correct);
                        }
                        break;
                    case 1: //true or false
                        if (randomized == -1) {
                            randomized = (int) (Math.random() * questions.length);
                        }
                        if (questions[questionNumber].getRandomizedResponse() == 0) {
                            System.out.println("[TERM]: " + questions[randomized].getFlashcard().getTerm());
                        } else {
                            System.out.println("[DEFINITION]: " + questions[randomized].getFlashcard().getDefinition());
                        }
                        System.out.print("[0] - True\n[1] - False\nEnter Option: ");

                        while (true) {
                            try {
                                String option2 = scan.nextLine();

                                if (option2.isBlank()) {
                                    questions[questionNumber].getFlashcard().setStarred(!questions[questionNumber].getFlashcard().getStarred());
                                    if (questions[questionNumber].getFlashcard().getStarred()) {
                                        System.out.println("Starred flashcard.");
                                    } else {
                                        System.out.println("Unstarred flashcard.");
                                    }
                                    continue questionLoop;
                                }
                                response = Integer.parseInt(option2);
                                if (response < 0 || response > 1) {
                                    System.out.println("Please type an integer between 0-1.");
                                    System.out.print("Enter Option: ");
                                } else {
                                    break;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Please type an integer between 0-1.");
                                System.out.print("Enter Option: ");
                            }
                        }

                        if (questions[questionNumber].getRandomizedResponse() == 0) { //answering with term
                            if ((response == 0 && questions[questionNumber].getFlashcard().getTerm().equals(questions[randomized].getFlashcard().getTerm()))
                                    || (response == 1 && !questions[questionNumber].getFlashcard().getTerm().equals(questions[randomized].getFlashcard().getTerm()))) {
                                System.out.println("Correct!");
                                correct++;
                                System.out.println("Your score: " + correct);
                            } else {
                                System.out.println("Incorrect.");
                                System.out.println("Correct term: " + questions[questionNumber].getFlashcard().getTerm());
                                mercy = true;

                            }
                        } else { //answering with definition
                            if ((response == 0 && questions[questionNumber].getFlashcard().getDefinition().equals(questions[randomized].getFlashcard().getDefinition()))
                                    || (response == 1 && !questions[questionNumber].getFlashcard().getDefinition().equals(questions[randomized].getFlashcard().getDefinition()))) {
                                System.out.println("Correct!");
                                correct++;
                                System.out.println("Your score: " + correct);
                            } else {
                                System.out.println("Incorrect.");
                                System.out.println("Correct definition: " + questions[questionNumber].getFlashcard().getDefinition());
                                mercy = true;
                            }
                        }
                        break;
                    case 2: //written
                        System.out.println();
                        if (questions[questionNumber].getFlashcard().getStarred()) {
                            System.out.println("Enter nothing to unstar this flashcard.");
                        } else {
                            System.out.println("Enter nothing to star this flashcard.");
                        }
                        System.out.println();
                        if (questions[questionNumber].getRandomizedResponse() == 0) { //answering with term
                            System.out.print("Enter term: ");
                        } else { //answering with definition
                            System.out.print("Enter definition: ");
                        }

                        writtenResponse = scan.nextLine();
                        if (writtenResponse.isBlank()) {
                            questions[questionNumber].getFlashcard().setStarred(!questions[questionNumber].getFlashcard().getStarred());
                            if (questions[questionNumber].getFlashcard().getStarred()) {
                                System.out.println("Starred flashcard.");
                            } else {
                                System.out.println("Unstarred flashcard.");
                            }
                            continue questionLoop;
                        } else if (!caseSensitive) {
                            if (questions[questionNumber].getRandomizedResponse() == 1) { //ANSWERING WITH DEFINITION
                                if (writtenResponse.equalsIgnoreCase(questions[questionNumber].getFlashcard().getDefinition())) {
                                    correct++;
                                    System.out.println("Correct! " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                } else {
                                    System.out.println("Incorrect. " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                    System.out.println("Correct definition: " + questions[questionNumber].getFlashcard().getDefinition());
                                    mercy = true;
                                }
                            } else { //ANSWERING WITH TERM
                                if (writtenResponse.equalsIgnoreCase(questions[questionNumber].getFlashcard().getTerm())) {
                                    correct++;
                                    System.out.println("Correct! " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                } else {
                                    System.out.println("Incorrect. " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                    System.out.println("Correct term: " + questions[questionNumber].getFlashcard().getTerm());
                                    mercy = true;
                                }
                            }
                            break;
                        } else {
                            if (questions[questionNumber].getRandomizedResponse() == 1) { //ANSWERING WITH DEFINITION
                                if (writtenResponse.equals(questions[questionNumber].getFlashcard().getDefinition())) {
                                    correct++;
                                    System.out.println("Correct! " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                } else {
                                    System.out.println("Incorrect. " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                    System.out.println("Correct Definition: " + questions[questionNumber].getFlashcard().getDefinition());
                                    mercy = true;
                                }
                            } else { //ANSWERING WITH TERM
                                if (writtenResponse.equals(questions[questionNumber].getFlashcard().getTerm())) {
                                    correct++;
                                    System.out.println("Correct! " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                } else {
                                    System.out.println("Incorrect. " + correct + "/" + gameFlashcards.size() + " questions correct.");
                                    System.out.println("Correct Term: " + questions[questionNumber].getFlashcard().getTerm());
                                    mercy = true;
                                }
                            }
                            break;
                        }
                }

                if (mercy) {
                    System.out.println("Mark as correct?");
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
                                        correct++;
                                        System.out.println("Changed to correct. New score: " + correct);
                                        mercy = false;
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
                //if still has mercy, then terminating the game
                if (mercy) {
                    inMode = false;
                    break;
                }

                //to keep the game going
                if (questionNumber == questions.length - 1) {
                    questions = generateQuestions(gameFlashcards, gameFlashcards.size(), answerWithTermOrAnswerOrBoth, questionTypesReference[0], questionTypesReference[1], questionTypesReference[2], caseSensitive);
                    questionNumber = 0;
                    prevQuestionNumber = -1;
                } else {
                    questionNumber++;
                }

                randomized = -1;
                count++;
            }

            System.out.println();
            System.out.println("Chain Mode finished!");
            System.out.println("Score: " + correct);
            System.out.println("Would you like to restart?");
            System.out.println("[0] - Yes\n[1] - No");
            System.out.print("Enter Option: ");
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
                                    break;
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

    public static boolean askAnswerWithTermOrDefinitionFirst() {
        //false = term
        //true = definition
        Scanner scan = new Scanner(System.in);
        System.out.println("Show term or definition first?");
        System.out.print("[0] - Term\n[1] - Definition\nEnter option: ");
        while (true) {
            try {
                int option2 = Integer.parseInt(scan.nextLine());
                if (option2 < 0 || option2 > 1) {
                    System.out.println("Please type an integer between 0-1.");
                    System.out.print("Enter Option: ");
                } else {
                    return switch (option2) {
                        case 0 -> false;
                        case 1 -> true;
                        default -> throw new IllegalStateException("Unexpected value: " + option2);
                    };
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type an integer between 0-1.");
                System.out.print("Enter Option: ");
            }
        }
    }

    public static boolean askRandom() {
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
                    return switch (option2) {
                        case 0 -> true;
                        case 1 -> false;
                        default -> throw new IllegalStateException("Unexpected value: " + option2);
                    };
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type an integer between 0-1.");
                System.out.print("Enter Option: ");
            }
        }
    }

    public static boolean askCaseSensitive() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Case-sensitive answers?");
        System.out.print("[0] - Yes\n[1] - No\nEnter option: ");
        while (true) {
            try {
                int option2 = Integer.parseInt(scan.nextLine());
                if (option2 < 0 || option2 > 1) {
                    System.out.println("Please type an integer between 0-1.");
                    System.out.print("Enter Option: ");
                } else {
                    return switch (option2) {
                        case 0 -> true;
                        case 1 -> false;
                        default -> throw new IllegalStateException("Unexpected value: " + option2);
                    };
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type an integer between 0-1.");
                System.out.print("Enter Option: ");
            }
        }
    }

    public static int askAnswerWithTermOrDefinitionOrBoth() {
        Scanner scan = new Scanner(System.in);
        int answerWithTermOrAnswerOrBoth; //0 = term, //1 = answer, //2 = both
        System.out.println("Answer with term, answer, or both?");
        System.out.print("[0] - Term\n[1] - Answer\n[2] - Both\nEnter option(s): ");
        while (true) {
            try {
                answerWithTermOrAnswerOrBoth = Integer.parseInt(scan.nextLine());
                if (answerWithTermOrAnswerOrBoth < 0 || answerWithTermOrAnswerOrBoth > 2) {
                    System.out.println("Please type an integer between 0-2.");
                    System.out.print("Enter Option: ");
                } else {
                    return answerWithTermOrAnswerOrBoth;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type an integer between 0-2.");
                System.out.print("Enter Option: ");
            }
        }
    }

    public static int[] askQuestionTypes(ArrayList<Flashcard> gameFlashcards, boolean starred) {
        //Question[] questions = generateQuestions(gameFlashcards, questionCount, answerWithTermOrAnswerOrBoth, qMultiChoice, qTrueFalse, qWritten, caseSensitive);
        //(Flashcard[]) gameFlashcards provided by writeMode() preemptively
        //(int) questionCount provided by length of gameFlashcards
        //(int) answerWithTermOrAnswerOrBoth provided by askAnswerWithTermOrAnswerOrBoth() preemptively
        //(int) qMultiChoice provided by THIS METHOD
        //(int) qTrueFalse provided by THIS METHOD
        //(int) qWritten provided by THIS METHOD
        //(boolean) caseSensitive provided AFTERWARD, if qWritten == 1

        Scanner scan = new Scanner(System.in);
        System.out.println("Please pick at least one: Multiple choice, true or false, or written questions?");
        System.out.println("To pick multiple, format your choices like \"0 1 2\".");
        System.out.print("[0] - Multiple Choice\n[1] - True or False\n[2] - Written Questions\nEnter option(s): ");
        int qMultiChoice; //0 = no, 1 = yes
        int qTrueFalse; //0 = no, 1 = yes
        int qWritten; //0 = no, 1 = yes
        boolean failed;
        boolean duplicated;
        boolean notEnough;
        while (true) {
            try {
                failed = false;
                duplicated = false;
                notEnough = false;
                qMultiChoice = 0; //0 = no, 1 = yes
                qTrueFalse = 0; //0 = no, 1 = yes
                qWritten = 0; //0 = no, 1 = yes
                String toBeFormatted = scan.nextLine().trim();

                if (toBeFormatted.isEmpty()) {
                    System.out.println("Please choose at least one question type.");
                    failed = true;
                }

                String[] formatted = toBeFormatted.split("\\s+");
                if (!failed) {
                    for (String s : formatted) {
                        if (Integer.parseInt(s) < 0 || Integer.parseInt(s) > 2) {
                            System.out.println("Please type integers between 0-2.");
                            System.out.print("Enter Option(s): ");
                            failed = true;
                            break;
                        }
                    }
                }
                boolean good = false;
                if (!failed) {
                    for (String s : formatted) {
                        if (Integer.parseInt(s) == 0) { //MULTIPLE CHOICE
                            if (gameFlashcards.size() < 4) {
                                notEnough = true;
                                if (starred) {
                                    System.out.println("Starred multiple choice requires at least 4 starred flashcards.");
                                } else {
                                    good = false;
                                    System.out.println("Multiple choice requires at least 4 flashcards.");
                                }
                                System.out.print("Enter Option(s): ");
                                break;
                            } else {
                                if (qMultiChoice == 0) {
                                    good = true;
                                    qMultiChoice = 1;
                                } else {
                                    good = false;
                                    System.out.println("Please don't type duplicate integers.");
                                    System.out.print("Enter Option(s): ");
                                    duplicated = true;
                                    break;
                                }
                            }
                        } else if (Integer.parseInt(s) == 1) { //TRUE OR FALSE
                            if (qTrueFalse == 0) {
                                good = true;
                                qTrueFalse = 1;
                            } else {
                                good = false;
                                System.out.println("Please don't type duplicate integers.");
                                System.out.print("Enter Option(s): ");
                                duplicated = true;
                                break;
                            }
                        } else {
                            if (qWritten == 0) { //WRITTEN
                                good = true;
                                qWritten = 1;
                            } else {
                                good = false;
                                System.out.println("Please don't type duplicate integers.");
                                System.out.print("Enter Option(s): ");
                                duplicated = true;
                                break;
                            }
                        }

                    }
                }

                if (!failed && !duplicated && !notEnough && good) {
                    return new int[] {qMultiChoice, qTrueFalse, qWritten};
                }
            } catch (NumberFormatException e) {
                System.out.println("Please type integers between 0-2.");
                System.out.print("Enter Option: ");
            }
        }
    }

    public static String[][] generateMultipleChoiceDisplay(ArrayList<Flashcard> gameFlashcards, Question question, int randomizedResponse) {
        ArrayList<Flashcard> usedFlashcards = new ArrayList<>();
        String[][] returnedChoices = new String[4][2]; //{term/answer}, "{0 = incorrect, 1 = correct}
        usedFlashcards.add(question.getFlashcard());

        while (usedFlashcards.size() < 4) {
            Flashcard selectedFlashcard = gameFlashcards.get((int) (Math.random() * gameFlashcards.size()));
            if (!usedFlashcards.contains(selectedFlashcard)) {
                usedFlashcards.add(selectedFlashcard);
            }
        }

        for (int i = 0; i < 4; i++) {
            Flashcard f = usedFlashcards.get(i);

            if (randomizedResponse == 0) {
                returnedChoices[i][0] = f.getTerm();
            } else {
                returnedChoices[i][0] = f.getDefinition();
            }
            returnedChoices[i][1] = (f == question.getFlashcard()) ? "1" : "0"; //attaches correct answer to the right object
        }

        Collections.shuffle(Arrays.asList(returnedChoices));

        return returnedChoices;
    }

    public static Question[] generateQuestions(ArrayList<Flashcard> gameFlashcards, int questionCount,
                                          int answerWithTermOrDefinitionOrBoth, int qMultiChoice,
                                          int qTrueFalse, int qWritten,
                                          boolean caseSensitive) {
        if (gameFlashcards == null || gameFlashcards.isEmpty()) {
            return new Question[0];
        }

        ArrayList<Flashcard> shuffle = new ArrayList<>(gameFlashcards);
        Collections.shuffle(shuffle);

        HashSet<Flashcard> usedFlashcards = new HashSet<>();
        ArrayList<Integer> questionTypes = new ArrayList<>();

        if (qMultiChoice == 1) questionTypes.add(0);
        if (qTrueFalse == 1) questionTypes.add(1);
        if (qWritten == 1) questionTypes.add(2);

        if (questionTypes.isEmpty()) {
            return new Question[0];
        }

        for (Flashcard f : shuffle) {
            usedFlashcards.add(f);
        }

        questionCount = Math.min(questionCount, usedFlashcards.size());
        usedFlashcards.clear();

        Question[] newQuestions = new Question[questionCount];
        int i = 0;
        for (Flashcard f : shuffle) {
            if (!usedFlashcards.add(f)) {
                continue;
            }

            if (i >= newQuestions.length) {
                break;
            }

            int randomizedResponse = answerWithTermOrDefinitionOrBoth;
            if (answerWithTermOrDefinitionOrBoth == 2) {
                randomizedResponse = (int) (Math.random() * 2);
            }
            int randomizedQuestionType = questionTypes.get((int) (Math.random() * questionTypes.size()));

            newQuestions[i] = new Question(f, randomizedResponse, randomizedQuestionType);
            i++;
        }
        return newQuestions;

    }
}
