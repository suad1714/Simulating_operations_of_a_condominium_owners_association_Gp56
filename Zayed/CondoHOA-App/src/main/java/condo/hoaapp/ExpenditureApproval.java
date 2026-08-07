
package condo.hoaapp;


public class ExpenditureApproval implements java.io.Serializable {
    private String approvalId;
    private String transactionId;
    private String description;
    private double amount;
    private String status;
    private String decidedBy;
    private String decisionDate;

    public ExpenditureApproval() {}

    public ExpenditureApproval(String approvalId, String transactionId, String description,
                               double amount, String status, String decidedBy, String decisionDate) {
        this.approvalId = approvalId;
        this.transactionId = transactionId;
        this.description = description;
        this.amount = amount;
        this.status = status;
        this.decidedBy = decidedBy;
        this.decisionDate = decisionDate;
    }

    public String getApprovalId() { return approvalId; }
    public void setApprovalId(String approvalId) { this.approvalId = approvalId; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDecidedBy() { return decidedBy; }
    public void setDecidedBy(String decidedBy) { this.decidedBy = decidedBy; }

    public String getDecisionDate() { return decisionDate; }
    public void setDecisionDate(String decisionDate) { this.decisionDate = decisionDate; }
}