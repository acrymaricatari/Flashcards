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
        String addDefinition = "";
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
                System.out.print("Enter definition: ");
                addDefinition = scan.nextLine();
                if (addDefinition != null && !addDefinition.isEmpty()) {
                    break;
                } else {
                    System.out.print("Invalid text.");
                }
            }
            for (Flashcard f : flashcards) {
                if (f.getTerm().equals(addTerm) && f.getDefinition().equals(addDefinition)) {
                    System.out.println("Change failed due to duplicate flashcard detection.. Please change the term or definition.");
                    isDuplicate = true;
                    break;
                }
            }
        }
        this.flashcards.add(new Flashcard(addTerm, addDefinition));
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
        if (selected == null || !flashcards.contains(selected)) {
            return;
        } else {
            selected.setTerm(term);
        }
    }

    public void changeDefinition(Flashcard selected, String definition) {
        if (selected == null || !flashcards.contains(selected)) {
            return;
        } else {
            selected.setDefinition(definition);
        }
    }

    public void changeStarred(Flashcard selected) {
        if (selected == null || !flashcards.contains(selected)) {
            return;
        } else {
            if (selected.getStarred()) {
                selected.setStarred(false);
            } else {
                selected.setStarred(true);
            }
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
