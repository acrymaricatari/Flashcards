package src;

import java.util.ArrayList;
import java.util.Scanner;

public class Database {
    public ArrayList<Flashcard> flashcards;
    //REMEMBER TO MAKE THIS PRIVATE ONCE FINISHED
    //ONLY PUBLIC TO EASE PLAYTESTING

    public Database() {
        flashcards = new ArrayList<>();
    }

    public void makeFlashcard() {
        Scanner scan = new Scanner(System.in);
        String addTerm = "";
        String addAnswer = "";
        boolean isDuplicate = true;
        while (isDuplicate) {
            isDuplicate = false;
            while (true) {
                System.out.print("Enter term: ");
                addTerm = scan.nextLine();
                if (addTerm != null && !addTerm.isEmpty()) {
                    break;
                } else {
                    System.out.print("Invalid text.");
                }
            }
            while (true) {
                System.out.print("Enter answer: ");
                addAnswer = scan.nextLine();
                if (addAnswer != null && !addAnswer.isEmpty()) {
                    break;
                } else {
                    System.out.print("Invalid text.");
                }
            }
            for (Flashcard f : flashcards) {
                if (f.getTerm().equals(addTerm) && f.getAnswer().equals(addAnswer)) {
                    isDuplicate = true;
                    break;
                }
            }
        }
        this.flashcards.add(new Flashcard(addTerm, addAnswer));
    }

    public void removeFlashcard(Flashcard selected) {
        if (selected == null) {
            return;
        }

        this.flashcards.remove(selected);
    }

    public Flashcard[] getFlashcards() {
        return this.flashcards.toArray(new Flashcard[0]);
    }

    public void changeTerm(Flashcard selected, String term) {
        int index = 0;
        for (Flashcard f : this.flashcards) {
            if (f.equals(selected)) {
                break;
            }
            index++;
        }
        flashcards.get(index).setTerm(term);
    }

    public void changeAnswer(Flashcard selected, String answer) {
        int index = 0;
        for (Flashcard f : this.flashcards) {
            if (f.equals(selected)) {
                break;
            }
            index++;
        }
        flashcards.get(index).setAnswer(answer);
    }

    public void changeStarred(Flashcard selected) {
        int index = 0;
        for (Flashcard f : this.flashcards) {
            if (f.equals(selected)) {
                break;
            }
            index++;
        }
        if (flashcards.get(index).getStarred()) {
            flashcards.get(index).setStarred(false);
        } else {
            flashcards.get(index).setStarred(true);
        }
    }

    public String displayFlashcards() {
        String display = "[-------FLASHCARD LIST--------]\n";
        int count = 0;
        for (Flashcard f : this.flashcards) {
            count++;
            display += "{" + count + "} " + f.toString() + "\n";
        }
        return display;
    }
}

