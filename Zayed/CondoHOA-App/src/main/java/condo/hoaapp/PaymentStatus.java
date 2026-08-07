
package condo.hoaapp;

public class PaymentStatus implements java.io.Serializable {
    private String paymentId;
    private String invoiceId;
    private String unitNumber;
    private String ownerName;
    private String amount;
    private String paidDate;
    private String method;
    private String status;

    public PaymentStatus() {}

    public PaymentStatus(String paymentId, String invoiceId, String unitNumber, String ownerName,
                         String amount, String paidDate, String method, String status) {
        this.paymentId = paymentId;
        this.invoiceId = invoiceId;
        this.unitNumber = unitNumber;
        this.ownerName = ownerName;
        this.amount = amount;
        this.paidDate = paidDate;
        this.method = method;
        this.status = status;
    }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }

    public String getUnitNumber() { return unitNumber; }
    public void setUnitNumber(String unitNumber) { this.unitNumber = unitNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }

    public String getPaidDate() { return paidDate; }
    public void setPaidDate(String paidDate) { this.paidDate = paidDate; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}