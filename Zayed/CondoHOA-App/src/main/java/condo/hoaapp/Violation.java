
package condo.hoaapp;


public class Violation implements java.io.Serializable {
    private String violationId;
    private String unitNumber;
    private String ownerName;
    private String ruleBroken;
    private String date;
    private String status;
    private String fine;

    public Violation() {}

    public Violation(String violationId, String unitNumber, String ownerName, String ruleBroken,
                     String date, String status, String fine) {
        this.violationId = violationId;
        this.unitNumber = unitNumber;
        this.ownerName = ownerName;
        this.ruleBroken = ruleBroken;
        this.date = date;
        this.status = status;
        this.fine = fine;
    }

    public String getViolationId() { return violationId; }
    public void setViolationId(String violationId) { this.violationId = violationId; }

    public String getUnitNumber() { return unitNumber; }
    public void setUnitNumber(String unitNumber) { this.unitNumber = unitNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getRuleBroken() { return ruleBroken; }
    public void setRuleBroken(String ruleBroken) { this.ruleBroken = ruleBroken; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFine() { return fine; }
    public void setFine(String fine) { this.fine = fine; }
}