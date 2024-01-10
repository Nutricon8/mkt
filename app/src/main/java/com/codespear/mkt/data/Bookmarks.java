package com.codespear.mkt.data;

import java.util.List;

public class Bookmarks {
    List<Gig> bookmarks;
    public Bookmarks(List<Gig> bookmarks) {
        this.bookmarks = bookmarks;
    }

    public List<Gig> getBookmarks() {
        return bookmarks;
    }

    public void setBookmarks(List<Gig> bookmarks) {
        this.bookmarks = bookmarks;
    }
}
