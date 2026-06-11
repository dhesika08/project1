public class Dashboard {

    public static void showDashboard(AttendanceManager attendance, StudyTracker study, GoalManager goals){

        System.out.println("\n==== STUDENT DASHBOARD ====");

        System.out.println("Attendance % : " + attendance.getAttendancePercentage());

        System.out.println("Study Hours : " + study.getStudyHours());

        System.out.println("Goals Added : " + goals.getCompletedGoals());

        double score = (attendance.getAttendancePercentage() * 0.4) + (study.getStudyHours() * 0.3) + (goals.getCompletedGoals() * 10 * 0.3);

        System.out.println("Productivity Score : " + score);
    }

}