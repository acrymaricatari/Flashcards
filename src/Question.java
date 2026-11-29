package src;

public class Question {
    private final Flashcard flashcard;
    private final int randomizedResponse;
    private final int randomizedQuestionType;


    public Question(Flashcard flashcard, int randomizedResponse, int randomizedQuestionType) {
        this.flashcard = flashcard;
        this.randomizedResponse = randomizedResponse;
        this.randomizedQuestionType = randomizedQuestionType;
    }

    public Flashcard getFlashcard() {
        return this.flashcard;
    }

    public int getRandomizedResponse() {
        return this.randomizedResponse;
    }

    public int getRandomizedQuestionType() {
        return this.randomizedQuestionType;
    }

    public boolean equals(Object o) {
        if (o instanceof Question q) {
            return this.flashcard.getTerm().equals(q.flashcard.getTerm())
                    && this.flashcard.getDefinition().equals(q.flashcard.getDefinition())
                    && this.randomizedResponse == q.getRandomizedResponse()
                    && this.randomizedQuestionType == q.getRandomizedQuestionType();
        } else {
            return false;
        }
    }
}
