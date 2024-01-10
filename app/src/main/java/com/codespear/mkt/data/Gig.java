package com.codespear.mkt.data;

public class Gig {
    String image;
    String title;
    String ratings;
    Integer price;
    String id;

    public Gig (String image, String title, String ratings, Integer price, String id) {
        this.image = image;
        this.title = title;
        this.ratings = ratings;
        this.price = price;
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }

    public String getRatings() {
        return ratings;
    }

    public Integer getPrice() {
        return price;
    }

    public String getId() {
        return id;
    }
}
