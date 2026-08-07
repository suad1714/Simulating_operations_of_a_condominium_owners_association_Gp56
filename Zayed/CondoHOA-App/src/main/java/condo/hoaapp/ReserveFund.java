
package condo.hoaapp;

public class ReserveFund implements java.io.Serializable {
    private String entryId;
    private String date;
    private String type;
    private String amount;
    private String balance;
    private String purpose;
    private String approvedBy;

    public ReserveFund() {}

    public ReserveFund(String entryId, String date, String type, String amount, String balance,
                       String purpose, String approvedBy) {
        this.entryId = entryId;
        this.date = date;
        this.type = type;
        this.amount = amount;
        this.balance = balance;
        this.purpose = purpose;
        this.approvedBy = approvedBy;
    }

    public String getEntryId() { return entryId; }
    public void setEntryId(String entryId) { this.entryId = entryId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }

    public String getBalance() { return balance; }
    public void setBalance(String balance) { this.balance = balance; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }
}