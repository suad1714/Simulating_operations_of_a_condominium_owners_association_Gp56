package condo.hoaapp;

public class AuditLog implements java.io.Serializable {
    private String logId;
    private String timestamp;
    private String user;
    private String action;
    private String targetModule;
    private String details;

    public AuditLog() {}

    public AuditLog(String logId, String timestamp, String user, String action,
                    String targetModule, String details) {
        this.logId = logId;
        this.timestamp = timestamp;
        this.user = user;
        this.action = action;
        this.targetModule = targetModule;
        this.details = details;
    }

    public String getLogId() { return logId; }
    public void setLogId(String logId) { this.logId = logId; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getTargetModule() { return targetModule; }
    public void setTargetModule(String targetModule) { this.targetModule = targetModule; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}