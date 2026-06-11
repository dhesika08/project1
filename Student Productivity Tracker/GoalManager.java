import java.util.ArrayList;
import java.util.Scanner;

public class GoalManager {

    private ArrayList<String> goals = new ArrayList<>();

    public void manageGoals(Scanner sc) {
        System.out.print("Enter Goal: ");
        String goal = sc.nextLine();

        goals.add(goal);
        System.out.println("Goal Added!");
    }

    public int getCompletedGoals() {
        return goals.size();
    }
}