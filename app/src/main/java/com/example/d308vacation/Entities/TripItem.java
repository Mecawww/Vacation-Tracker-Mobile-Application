package com.example.d308vacation.Entities;

//Parent class for vacations and excursions
public class TripItem {
    private String title;
    private String date;

    public TripItem() {}

    public TripItem(String title, String date) {
        this.title = title;
        this.date = date;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
    public String getDetails() {
        return title + " on " + date;
    }
}
