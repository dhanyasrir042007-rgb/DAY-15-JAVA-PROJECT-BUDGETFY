import java.io.Serializable;

public class Budget implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String month;
    private String category;
    private double limit;

    // Constructor
    public Budget(int id, String month,
                  String category, double limit) {

        this.id = id;
        this.month = month;
        this.category = category;
        this.limit = limit;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getMonth() {
        return month;
    }

    public String getCategory() {
        return category;
    }

    public double getLimit() {
        return limit;
    }

    // Setter
    public void setLimit(double limit) {
        this.limit = limit;
    }

    // Display budget details
    @Override
    public String toString() {
        return id + " | " + month + " | " + category
                + " | Rs. " + String.format("%.2f", limit);
    }
}