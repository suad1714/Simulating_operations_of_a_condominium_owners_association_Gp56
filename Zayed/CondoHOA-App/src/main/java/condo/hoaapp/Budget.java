
package condo.hoaapp;

public class Budget implements java.io.Serializable {
    private String category;
    private String allocated;
    private String spent;
    private String remaining;
    private String fiscalYear;

    public Budget() {}

    public Budget(String category, String allocated, String spent, String remaining, String fiscalYear) {
        this.category = category;
        this.allocated = allocated;
        this.spent = spent;
        this.remaining = remaining;
        this.fiscalYear = fiscalYear;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getAllocated() { return allocated; }
    public void setAllocated(String allocated) { this.allocated = allocated; }

    public String getSpent() { return spent; }
    public void setSpent(String spent) { this.spent = spent; }

    public String getRemaining() { return remaining; }
    public void setRemaining(String remaining) { this.remaining = remaining; }

    public String getFiscalYear() { return fiscalYear; }
    public void setFiscalYear(String fiscalYear) { this.fiscalYear = fiscalYear; }
}