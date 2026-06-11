import java.util.Scanner;
import java.util.InputMismatchException;

public class AttendanceManager {

    private int attended;
    private int total;

    public void manageAttendance(Scanner sc) {
        System.out.print("Classes Attended: ");
        int attendedVal;
        try {
            attendedVal = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Attendance not updated.");
            sc.nextLine();
            return;
        }

        System.out.print("Total Classes: ");
        int totalVal;
        try {
            totalVal = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Attendance not updated.");
            sc.nextLine();
            return;
        }

        this.attended = attendedVal;
        this.total = totalVal;

        System.out.println("Attendance Percentage = " + getAttendancePercentage() + "%");

        AttendanceWarning.checkAttendance(getAttendancePercentage());
    }

    public double getAttendancePercentage() {
        if (total == 0)
            return 0;

        return (attended * 100.0) / total;

    }
}
