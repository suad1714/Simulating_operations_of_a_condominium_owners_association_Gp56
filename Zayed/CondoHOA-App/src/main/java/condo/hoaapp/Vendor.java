
package condo.hoaapp;


public class Vendor implements java.io.Serializable {
    private String vendorId;
    private String companyName;
    private String serviceType;
    private String contactPerson;
    private String phone;
    private String contractStart;
    private String contractEnd;

    public Vendor() {}

    public Vendor(String vendorId, String companyName, String serviceType, String contactPerson,
                  String phone, String contractStart, String contractEnd) {
        this.vendorId = vendorId;
        this.companyName = companyName;
        this.serviceType = serviceType;
        this.contactPerson = contactPerson;
        this.phone = phone;
        this.contractStart = contractStart;
        this.contractEnd = contractEnd;
    }

    public String getVendorId() { return vendorId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getContractStart() { return contractStart; }
    public void setContractStart(String contractStart) { this.contractStart = contractStart; }

    public String getContractEnd() { return contractEnd; }
    public void setContractEnd(String contractEnd) { this.contractEnd = contractEnd; }
}