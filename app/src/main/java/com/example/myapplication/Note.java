package com.example.myapplication;

import java.util.Date;

public class Note {
    private String title;
    private String content;
    private Date createdDate;

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        this.createdDate = new Date();
    }
    public String getTitle() {
        return title;
    }
    public String getContent() {
        return content;
    }
    public Date getCreatedDate() {
        return createdDate;
    }

    public String getSummary() {
        if (content.length() <= 30) {
            return content;
        } else {
            return content.substring(0, 30) + "...";
        }
    }
}