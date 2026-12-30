public class BudgetService {

    private DataFile data;
    private int nextBudgetId;

    public BudgetService() {
        data = FileHandler.loadData();
        nextBudgetId = getNextBudgetId();
    }

    private int getNextBudgetId() {
        int largestId = 0;

        for (Budget budget : data.getBudgets()) {
            if (budget.getId() > largestId) {
                largestId = budget.getId();
            }
        }

        return largestId + 1;
    }

    private Budget findBudget(int id) {
        for (Budget budget : data.getBudgets()) {
            if (budget.getId() == id) {
                return budget;
            }
        }

        return null;
    }

    private void save() {
        FileHandler.saveData(data);
    }

    public void createBudget(String month, String category,
                             double limit) {
        if (month == null || month.trim().isEmpty()
                || category == null || category.trim().isEmpty()
                || !Double.isFinite(limit) || limit <= 0) {
            System.out.println("Enter a month, category and positive limit.");
            return;
        }

        Budget budget = new Budget(nextBudgetId++, month.trim(),
                category.trim(), limit);

        data.getBudgets().add(budget);
        save();
        System.out.println("Budget created.");
    }

    public void viewBudgets() {
        if (data.getBudgets().isEmpty()) {
            System.out.println("No budget records found.");
            return;
        }

        for (Budget budget : data.getBudgets()) {
            System.out.println(budget);
        }
    }

    public void updateLimit(int id, double newLimit) {
        Budget budget = findBudget(id);

        if (budget == null) {
            System.out.println("Budget not found.");
            return;
        }

        if (!Double.isFinite(newLimit) || newLimit <= 0) {
            System.out.println("Enter a positive spending limit.");
            return;
        }

        budget.setLimit(newLimit);
        save();
        System.out.println("Spending limit updated.");
    }

    public void deleteBudget(int id) {
        Budget budget = findBudget(id);

        if (budget == null) {
            System.out.println("Budget not found.");
            return;
        }

        data.getBudgets().remove(budget);
        save();
        System.out.println("Budget deleted.");
    }
}