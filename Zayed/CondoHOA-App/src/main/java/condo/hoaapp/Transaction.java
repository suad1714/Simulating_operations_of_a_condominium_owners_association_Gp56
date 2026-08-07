
package condo.hoaapp;

public class Transaction implements java.io.Serializable {
    private String transactionId;
    private String date;
    private String type;
    private String description;
    private String amount;
    private String category;

    public Transaction() {}

    public Transaction(String transactionId, String date, String type, String description,
                       String amount, String category) {
        this.transactionId = transactionId;
        this.date = date;
        this.type = type;
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}