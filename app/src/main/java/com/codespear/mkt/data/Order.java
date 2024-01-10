package com.codespear.mkt.data;

public class Order {
    String image;
    String title;
    String date;
    String url;
    Integer downloads;
    String id;

    public Order(String image, String title, String date, String url, Integer downloads, String id) {
        this.image = image;
        this.title = title;
        this.date = date;
        this.url = url;
        this.downloads = downloads;
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public String getUrl() {
        return url;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public String getId() {
        return id;
    }

    public void setDownloads(Integer downloads) {
        this.downloads = downloads;
    }
}
