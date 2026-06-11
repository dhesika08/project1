public class AchievementSystem {

    public static void showBadges(double studyHours,double attendance,int goals) {
        System.out.println("\n==== ACHIEVEMENTS ====");

        if(studyHours >= 50) 
            System.out.println("Study Master Badge");

        if(attendance >= 90) 
            System.out.println("Attendance Hero Badge");

        if(goals >= 10)
            System.out.println("Goal Crusher Badge");
    }
}


