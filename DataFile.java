import java.io.Serializable;
import java.util.ArrayList;

public class DataFile implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Budget> budgets = new ArrayList<>();

    public ArrayList<Budget> getBudgets() {
        return budgets;
    }
}