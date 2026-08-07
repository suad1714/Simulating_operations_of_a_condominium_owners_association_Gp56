
package condo.hoaapp;

public class Invoice implements java.io.Serializable {
    private String invoiceId;
    private String unitNumber;
    private String ownerName;
    private String amount;
    private String dueDate;
    private String description;
    private String status;

    public Invoice() {}

    public Invoice(String invoiceId, String unitNumber, String ownerName, String amount,
                   String dueDate, String description, String status) {
        this.invoiceId = invoiceId;
        this.unitNumber = unitNumber;
        this.ownerName = ownerName;
        this.amount = amount;
        this.dueDate = dueDate;
        this.description = description;
        this.status = status;
    }

    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }

    public String getUnitNumber() { return unitNumber; }
    public void setUnitNumber(String unitNumber) { this.unitNumber = unitNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }

    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}