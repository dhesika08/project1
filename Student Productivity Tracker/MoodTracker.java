public class MoodTracker {
    private String mood;
    public void setMood(String mood) {
        this.mood = mood;
    }
    public void displayMood() {
        System.out.println("Today's Mood: " + mood);
    }
}