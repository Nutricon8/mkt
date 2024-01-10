package com.codespear.mkt.data;

public class Inbox {
    String title;
    String description;
    String date;
    String id;
    Boolean read;

    public Inbox (String title, String description, String date, String id, Boolean read) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.id = id;
        this.read = read;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public  String getId() {
        return id;
    }

    public Boolean getRead() {
        return read;
    }

    public void setRead(Boolean read) {
        this.read = read;
    }
}
