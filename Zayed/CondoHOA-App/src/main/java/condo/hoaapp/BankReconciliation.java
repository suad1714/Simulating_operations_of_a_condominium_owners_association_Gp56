
package condo.hoaapp;

public class BankReconciliation implements java.io.Serializable {
    private String reconciliationId;
    private String month;
    private String bookBalance;
    private String bankBalance;
    private String difference;
    private String status;
    private String reconciledBy;
    private String reconciledDate;

    public BankReconciliation() {}

    public BankReconciliation(String reconciliationId, String month, String bookBalance, String bankBalance,
                              String difference, String status, String reconciledBy, String reconciledDate) {
        this.reconciliationId = reconciliationId;
        this.month = month;
        this.bookBalance = bookBalance;
        this.bankBalance = bankBalance;
        this.difference = difference;
        this.status = status;
        this.reconciledBy = reconciledBy;
        this.reconciledDate = reconciledDate;
    }

    public String getReconciliationId() { return reconciliationId; }
    public void setReconciliationId(String reconciliationId) { this.reconciliationId = reconciliationId; }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public String getBookBalance() { return bookBalance; }
    public void setBookBalance(String bookBalance) { this.bookBalance = bookBalance; }

    public String getBankBalance() { return bankBalance; }
    public void setBankBalance(String bankBalance) { this.bankBalance = bankBalance; }

    public String getDifference() { return difference; }
    public void setDifference(String difference) { this.difference = difference; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getReconciledBy() { return reconciledBy; }
    public void setReconciledBy(String reconciledBy) { this.reconciledBy = reconciledBy; }

    public String getReconciledDate() { return reconciledDate; }
    public void setReconciledDate(String reconciledDate) { this.reconciledDate = reconciledDate; }
}