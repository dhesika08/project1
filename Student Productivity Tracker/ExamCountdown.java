import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ExamCountdown {
    public static void showDaysLeft(LocalDate examDate) {
        long days = ChronoUnit.DAYS.between(LocalDate.now(), examDate);
        System.out.println("Days Left: " + days);
    }
}