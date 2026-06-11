public class HackClubtracker {
    private int codingHours;
    public void addHours(int hours) {
        codingHours += hours;
    }
    public void showStats() {
        System.out.println("Coding Hours: " + codingHours);
        System.out.println("Tokens Earned: "+ codingHours);
    }
}