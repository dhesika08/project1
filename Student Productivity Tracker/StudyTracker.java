import java.util.Scanner;
import java.util.InputMismatchException;

public class StudyTracker {

    private double studyHours;

    public void manageStudyHours(Scanner sc, StreakTracker streak) {
        System.out.print("Enter Today's Study Hours: ");
        double hours;
        try {
            hours = sc.nextDouble();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Study hours not updated.");
            sc.nextLine();
            return;
        }

        this.studyHours = hours;
        System.out.println("Total Study Hours = " + studyHours);

        streak.markStudyDay();
    }

    public double getStudyHours() {
        return studyHours;
    }
}
