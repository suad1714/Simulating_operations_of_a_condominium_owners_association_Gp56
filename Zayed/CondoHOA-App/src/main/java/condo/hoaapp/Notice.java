
package condo.hoaapp;


public class Notice implements java.io.Serializable {
    private String noticeId;
    private String title;
    private String body;
    private String publishDate;
    private String audience;

    public Notice() {}

    public Notice(String noticeId, String title, String body, String publishDate, String audience) {
        this.noticeId = noticeId;
        this.title = title;
        this.body = body;
        this.publishDate = publishDate;
        this.audience = audience;
    }

    public String getNoticeId() { return noticeId; }
    public void setNoticeId(String noticeId) { this.noticeId = noticeId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public String getPublishDate() { return publishDate; }
    public void setPublishDate(String publishDate) { this.publishDate = publishDate; }

    public String getAudience() { return audience; }
    public void setAudience(String audience) { this.audience = audience; }
}