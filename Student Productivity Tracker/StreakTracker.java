public class StreakTracker {

    private int currentStreak = 0;
    private int bestStreak = 0;

    public void markStudyDay() {

        currentStreak++;

        if(currentStreak > bestStreak) {
            bestStreak = currentStreak;
        }

        System.out.println("Current Streak: " + currentStreak);

        System.out.println("Best Streak: " + bestStreak);
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public int getBestStreak() {
        return bestStreak;
    }
}