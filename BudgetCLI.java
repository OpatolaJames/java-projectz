// Import Scanner so the program can read user input from the console.
import java.util.Scanner;

public class BudgetCLI {

    // Store one expense amount for each category:
    // Food, Transport, Internet, and rent/utilities.
    public static int[] amount = {0, 0, 0, 0};

    // Ask the user to choose an expense category and enter the amount spent.
    public static void expenses(Scanner scanner) {

        // The category at each position matches the amount at the same position.
        String[] categories = {"Food", "Transport", "Internet", "rent/utilities"};

        // Display the numbered list of expense categories.
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        // Read the user's category selection.
        System.out.print("Enter a number: ");
        int userChoice = scanner.nextInt();

        // Consume the newline left behind by nextInt().
        scanner.nextLine();

        // Convert the user's 1-based choice to a 0-based array index.
        int CategoryIndex = userChoice - 1;

        // Ask for and store the amount spent in the selected category.
        System.out.print("Enter the amount spent on " + categories[CategoryIndex] + ": ");
        amount[CategoryIndex] = scanner.nextInt();
    }

    public static void main(String a[]) {
        // Create a Scanner to read input from the console.
        Scanner scanner = new Scanner(System.in);

        // Start with 0 so the menu appears at least once.
        int choice = 0;

        // Keep showing the menu until the user chooses 5 to quit.
        while (choice != 5) {
            System.out.println("1. Enter expenses");
            System.out.println("2. View expenses");
            System.out.println("3. Check budget");
            System.out.println("4. Category summary");
            System.out.println("5. Quit");
            System.out.println();

            // Read the user's menu selection.
            System.out.print("Enter a number: ");
            choice = scanner.nextInt();

            // Consume the newline left behind by nextInt().
            scanner.nextLine();

            // Run the action associated with the selected menu option.
            switch (choice) {
                case 1:
                    // Collect an expense for a category.
                    expenses(scanner);
                    System.out.println("Expenses entered successfully");
                    break;

                case 2:
                    // Display the expense amounts stored in the array.
                    System.out.println(java.util.Arrays.toString(amount));
                    break;

                case 3:
                    // Placeholder message for the budget-checking feature.
                    System.out.println("Budget printed!");
                    break;

                case 4:
                    // Placeholder message for the category-summary feature.
                    System.out.println("Categories displayed!");
                    break;

                case 5:
                    // Notify the user that the application is terminating.
                    System.out.println("Terminating application...");
                    break;

                default:
                    // Handle menu selections that do not match options 1–5.
                    System.out.println("Enter a valid number!");
            }
        }
    }
}