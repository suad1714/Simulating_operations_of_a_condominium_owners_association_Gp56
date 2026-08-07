
package condo.hoaapp;


public class Owner implements java.io.Serializable {
    private String ownerId;
    private String unitNumber;
    private String fullName;
    private String phone;
    private String email;

    public Owner() {}

    public Owner(String ownerId, String unitNumber, String fullName, String phone, String email) {
        this.ownerId = ownerId;
        this.unitNumber = unitNumber;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public String getUnitNumber() { return unitNumber; }
    public void setUnitNumber(String unitNumber) { this.unitNumber = unitNumber; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}