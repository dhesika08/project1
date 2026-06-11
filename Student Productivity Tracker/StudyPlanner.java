import java.util.Scanner;

public class StudyPlanner {
    public void generatePlan() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Subjects: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] subjects = new String[n];

        for(int i = 0; i<n; i++) {
            System.out.print("Subject " + (i+1) + ": ");
            subjects[i] = sc.nextLine();
        }
        System.out.println("\n==== TODAY'S PLAN ====");

        for(String s : subjects) {
            System.out.println(s + " -> 2 Hours Study");
        }
    }
}