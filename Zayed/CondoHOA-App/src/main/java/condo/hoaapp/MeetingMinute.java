
package condo.hoaapp;


public class MeetingMinute implements java.io.Serializable {
    private String minuteId;
    private String meetingId;
    private String date;
    private String attendees;
    private String decisions;
    private String actionItems;

    public MeetingMinute() {}

    public MeetingMinute(String minuteId, String meetingId, String date, String attendees,
                         String decisions, String actionItems) {
        this.minuteId = minuteId;
        this.meetingId = meetingId;
        this.date = date;
        this.attendees = attendees;
        this.decisions = decisions;
        this.actionItems = actionItems;
    }

    public String getMinuteId() { return minuteId; }
    public void setMinuteId(String minuteId) { this.minuteId = minuteId; }

    public String getMeetingId() { return meetingId; }
    public void setMeetingId(String meetingId) { this.meetingId = meetingId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getAttendees() { return attendees; }
    public void setAttendees(String attendees) { this.attendees = attendees; }

    public String getDecisions() { return decisions; }
    public void setDecisions(String decisions) { this.decisions = decisions; }

    public String getActionItems() { return actionItems; }
    public void setActionItems(String actionItems) { this.actionItems = actionItems; }
}