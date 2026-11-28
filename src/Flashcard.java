package src;

public class Flashcard {
    private String term;
    private String answer;
    private boolean starred;

    public Flashcard(String term, String answer) {
        this.term = term;
        this.answer = answer;
        this.starred = false;
    }

    public Flashcard (String term, String answer, boolean starred) {
        this.term = term;
        this.answer = answer;
        this.starred = starred;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setStarred(boolean starred) {
        this.starred = starred;
    }

    public String getTerm() {
        return this.term;
    }

    public String getAnswer() {
        return this.answer;
    }

    public boolean getStarred() {
        return this.starred;
    }

    public String toString() {
        return "[TERM]: " + this.term + " [ANSWER]: " + this.answer + " [STARRED]: " + this.starred;
    }

    public boolean equals(Object o) {
        if (o instanceof Flashcard f) {
            return this.term.equals(f.getTerm()) && this.answer.equals(f.getAnswer());
        } else {
            return false;
        }
    }
}

