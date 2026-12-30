import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        BudgetService service = new BudgetService();

        int choice;

        do
        {
            System.out.println("\n==============================");
            System.out.println("     BUDGEFY - BUDGET MANAGER");
            System.out.println("==============================");

            System.out.println("1. Create Budget");
            System.out.println("2. View Budgets");
            System.out.println("3. Update Budget Limit");
            System.out.println("4. Delete Budget");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:

                    System.out.print("Enter Month: ");
                    String month = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Budget Limit: ");
                    double limit = sc.nextDouble();

                    service.createBudget(month, category, limit);

                    break;

                case 2:

                    service.viewBudgets();

                    break;

                case 3:

                    System.out.println("\n===== EXISTING BUDGETS =====");

                    service.viewBudgets();

                    System.out.print("Enter Budget ID to update: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter new limit: ");
                    double newLimit = sc.nextDouble();

                    service.updateLimit(updateId, newLimit);

                    break;

                case 4:

                    System.out.println("\n===== EXISTING BUDGETS =====");

                    service.viewBudgets();

                    System.out.print("Enter Budget ID to delete: ");
                    int deleteId = sc.nextInt();

                    service.deleteBudget(deleteId);

                    break;

                case 0:

                    System.out.println("Thank you for using Budgefy!");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");

            }

        } while(choice != 0);

        sc.close();
    }
}