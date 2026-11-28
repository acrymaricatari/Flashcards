package src;

public class Question {
    private final Flashcard flashcard;
    private final int randomizedResponse;
    private final int randomizedQuestionType;
    private final boolean caseSensitive;
    private boolean completed = false;
    private String writtenAnswer;
    private int multiChoiceAnswer;
    private boolean trueOrFalseAnswer;
    private boolean correct = false;

    public Question(Flashcard flashcard, int randomizedResponse, int randomizedQuestionType) {
        this.flashcard = flashcard;
        this.randomizedResponse = randomizedResponse;
        this.randomizedQuestionType = randomizedQuestionType;
        this.caseSensitive = false;
    }

    public Question(Flashcard flashcard, int randomizedResponse, int randomizedQuestionType, boolean caseSensitive) {
        this.flashcard = flashcard;
        this.randomizedResponse = randomizedResponse;
        this.randomizedQuestionType = randomizedQuestionType;
        this.caseSensitive = caseSensitive;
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

    public boolean getCaseSensitive() {
        return this.caseSensitive;
    }

    public boolean getCompleted() {
        return this.completed;
    }

    public void changeCompleted(boolean completed) {
        this.completed = completed;
    }

    public boolean getCorrect() {
        return this.correct;
    }

    public void changeCorrect(boolean correct) {
        this.correct = correct;
    }

    public String getWrittenAnswer() {
        return this.writtenAnswer;
    }

    public void setAnswer(String writtenAnswer) {
        this.writtenAnswer = writtenAnswer;
    }

    public int getMultiChoiceAnswer() {
        return this.multiChoiceAnswer;
    }

    public void setMultiChoiceAnswer(int multiChoiceAnswer) {
        this.multiChoiceAnswer = multiChoiceAnswer;
    }

    public boolean getTrueOrFalseAnswer() {
        return this.trueOrFalseAnswer;
    }

    public void setTrueOrFalseAnswer(boolean trueOrFalseAnswer) {
        this.trueOrFalseAnswer = trueOrFalseAnswer;
    }

    public boolean equals(Object o) {
        if (o instanceof Question q) {
            return this.flashcard.getTerm().equals(q.flashcard.getTerm())
                    && this.flashcard.getAnswer().equals(q.flashcard.getAnswer())
                    && this.randomizedResponse == q.getRandomizedResponse()
                    && this.randomizedQuestionType == q.getRandomizedQuestionType();
        } else {
            return false;
        }
    }
}
