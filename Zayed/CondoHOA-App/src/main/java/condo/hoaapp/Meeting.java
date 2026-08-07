
package condo.hoaapp;


public class Meeting implements java.io.Serializable {
    private String meetingId;
    private String title;
    private String date;
    private String time;
    private String location;
    private String agenda;

    public Meeting() {}

    public Meeting(String meetingId, String title, String date, String time, String location, String agenda) {
        this.meetingId = meetingId;
        this.title = title;
        this.date = date;
        this.time = time;
        this.location = location;
        this.agenda = agenda;
    }

    public String getMeetingId() { return meetingId; }
    public void setMeetingId(String meetingId) { this.meetingId = meetingId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAgenda() { return agenda; }
    public void setAgenda(String agenda) { this.agenda = agenda; }
}