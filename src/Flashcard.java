package src;

public class Flashcard {
    private String term;
    private String definition;
    private boolean starred;

    public Flashcard(String term, String definition) {
        this.term = term;
        this.definition = definition;
        this.starred = false;
    }

    public Flashcard (String term, String definition, boolean starred) {
        this.term = term;
        this.definition = definition;
        this.starred = starred;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public void setStarred(boolean starred) {
        this.starred = starred;
    }

    public String getTerm() {
        return this.term;
    }

    public String getDefinition() {
        return this.definition;
    }

    public boolean getStarred() {
        return this.starred;
    }

    public String toString() {
        if (starred) {
            return "[TERM]: " + this.term + " [DEFINITION]: " + this.definition + " [STARRED]";
        } else {
            return "[TERM]: " + this.term + " [DEFINITION]: " + this.definition + " [UNSTARRED]";
        }
    }

    public boolean equals(Object o) {
        if (o instanceof Flashcard f) {
            return this.term.equals(f.getTerm()) && this.definition.equals(f.getDefinition());
        } else {
            return false;
        }
    }

    public int hashCode() {
        return java.util.Objects.hash(this.term, this.definition);
    }
}
