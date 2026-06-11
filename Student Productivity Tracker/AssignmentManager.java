import java.util.ArrayList;
import java.util.Scanner;

public class AssignmentManager {

    ArrayList<String> assignments = new ArrayList<>();

    public void manageAssignments(Scanner sc) {
        System.out.print("Enter Assignment Name: ");
        String name = sc.nextLine();

        assignments.add(name);
        System.out.println("Assignment Added!");
    }
}