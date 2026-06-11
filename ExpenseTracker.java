import java.io.*;
import java.util.*;

class Expense {
    String category;
    double amount;

    Expense(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return category + " - " + amount;
    }
}

public class ExpenseTracker {
    static ArrayList<Expense> expenses = new ArrayList<>();
    static final String FILE_NAME = "expenses.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadExpenses();

        while (true) {
            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Calculate Total");
            System.out.println("4. Delete Expense");
            System.out.println("5. Search Expense");
            System.out.println("6. Exit");
            System.out.println("Enter your Choice: ");
            int choice;
            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice! Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    addExpense(sc);
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    calculateTotal();
                    break;
                case 4:
                    deleteExpense(sc);
                    break;
                case 5:
                    searchExpense(sc);
                    break;
                case 6:
                    saveExpenses();
                    System.out.println("Data saved. Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
        }
    }
}
    static void addExpense(Scanner sc) {
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount;
        try {
            amount = sc.nextDouble();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid amount! Expense not added.");
            sc.nextLine();
            return;
        }

        expenses.add(new Expense(category, amount));
        System.out.println("Expense added Successfully!");
    }

    static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        System.out.println("\n===== Your Expenses =====");
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    static void deleteExpense(Scanner sc) {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        viewExpenses();

        System.out.print("Enter expense number to delete: ");
        int index;
        try {
            index = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.nextLine();
            return;
        }

        if (index > 0 && index <= expenses.size()) {
            expenses.remove(index - 1);
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Invalid index!");
        }
    }

    static void searchExpense(Scanner sc) {
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        for(Expense e : expenses) {

    if(e.category.equalsIgnoreCase(category)) {
            System.out.println(e);
    }
        }
    }

    static void calculateTotal() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.amount;
        }
        System.out.println("Total Expenses: " + total);

        double budget = 5000;

        if(total > budget) {
            System.out.println("Warning! Budget Exceeded");
        }else {
            System.out.println("Within Budget");
        }
    }

    static void saveExpenses() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                pw.println(e.category + "," + e.amount);
            }
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    static void loadExpenses() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    try {
                        String category = parts[0];
                        double amount = Double.parseDouble(parts[1]);
                        expenses.add(new Expense(category, amount));
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping malformed expense amount in file: " + line);
                    }
                } else {
                    System.out.println("Skipping malformed line in file: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading expenses from file.");
        }
    }
}
