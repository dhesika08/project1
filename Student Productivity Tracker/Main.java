import java.util.Scanner;
import java.time.LocalDate;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AttendanceManager attendance = new AttendanceManager();
        StudyTracker study = new StudyTracker();
        GoalManager goals = new GoalManager();
        AssignmentManager assignments = new AssignmentManager();
        StreakTracker streak = new StreakTracker();
        StudyPlanner planner = new StudyPlanner();
        MoodTracker mood = new MoodTracker();
        HackClubtracker hackClub = new HackClubtracker();

        while(true) {
            System.out.println("\n===== STUDENT PRODUCTIVITY TRACKER =====");
            System.out.println("1. Attendance Tracker");
            System.out.println("2. Study Hours Tracker");
            System.out.println("3. Goal Manager");
            System.out.println("4. Assignment Manager");
            System.out.println("5. Dashboard");
            System.out.println("6. Study Planner");
            System.out.println("7. Mood Tracker");
            System.out.println("8. Coding Tracker");
            System.out.println("9. Achievement System");
            System.out.println("10.Career Readiness");
            System.out.println("11.Exam Countdown");
            System.out.println("12.Exit");

            System.out.print("Enter Choice: ");
            int choice;
            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid Choice! Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch(choice) {

                case 1:
                    attendance.manageAttendance(sc);
                    break;

                case 2:
                    study.manageStudyHours(sc, streak);
                    break;

                case 3:
                    goals.manageGoals(sc);
                    break;

                case 4:
                    assignments.manageAssignments(sc);
                    break;

                case 5:
                    Dashboard.showDashboard(attendance, study, goals);
                    break;

                case 6:
                    planner.generatePlan();
                    break;

                case 7:
                    mood.setMood("Happy");
                    mood.displayMood();
                    break;

                case 8:
                    hackClub.addHours(2);
                    hackClub.showStats();
                    break;

                case 9:
                    AchievementSystem.showBadges(study.getStudyHours(), attendance.getAttendancePercentage(), goals.getCompletedGoals());
                    break;

                case 10:
                    System.out.print("Enter Number of Projects: ");
                    int projects = sc.nextInt();
                    System.out.print("Enter Number of Certifications: ");
                    int certifications = sc.nextInt();
                    double score = CareerReadiness.calculateScore(attendance.getAttendancePercentage(), study.getStudyHours(), projects, certifications);
                    System.out.println("Career Readiness Score: " + score);
                    break;

                case 11:
                    System.out.print("Enter Exam Year: ");
                    int year = sc.nextInt();
                    System.out.print("Enter Exam Month: ");
                    int month = sc.nextInt();
                    System.out.print("Enter Exam Day: ");
                    int day = sc.nextInt();
                    ExamCountdown.showDaysLeft(LocalDate.of(year, month, day));
                    break;

                case 12:
                    System.out.println("Thank you for using the Student Productivity Tracker!!!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
