package com.example.simulating_operations_of_a_condominium_owners_association_gp56.suad;

import java.io.Serializable;

public class SystemLog implements Serializable {

    private String logId;
    private String date;
    private String username;
    private String activity;

    public SystemLog(String logId, String date, String username, String activity) {
        this.logId = logId;
        this.date = date;
        this.username = username;
        this.activity = activity;
    }

    public String getLogId() {
        return logId;
    }

    public void setLogId(String logId) {
        this.logId = logId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    @Override
    public String toString() {
        return "SystemLog{" +
                "logId='" + logId + '\'' +
                ", date='" + date + '\'' +
                ", username='" + username + '\'' +
                ", activity='" + activity + '\'' +
                '}';
    }
}
