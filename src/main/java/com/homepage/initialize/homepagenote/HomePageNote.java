package com.homepage.initialize.homepagenote;

public class HomePageNote {
    private long id;
    private String note;

    public HomePageNote() {
    }

    public HomePageNote(long id, String note) {
        this.id = id;
        this.note = note;
    }

    public HomePageNote(String note) {
        this.note = note;
    }

    public long getId() {
        return id;
    }

    public String getNote() {
        return note;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "HomePageNote{" +
                "id=" + id +
                ", note='" + note + '\'' +
                '}';
    }
}
