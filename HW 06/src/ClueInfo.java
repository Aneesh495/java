public class ClueInfo {
    private String category;
    private int points;
    private String clue;
    private String correctResponse;
    private boolean completed;

    public ClueInfo(String category, int points, String clue, String correctResponse) {
        this.category = category;
        this.points = points;
        this.clue = clue;
        this.correctResponse = correctResponse;
        this.completed = false;
    }

    public String getCategory() {
        return category;
    }

    public int getPoints() {
        return points;
    }

    public String getCorrectResponse() {
        return correctResponse;
    }

    public String getClue() {
        return clue;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}