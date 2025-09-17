package com.example.d308vacation.Entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "excursions")
public class Excursion extends TripItem {
    @PrimaryKey(autoGenerate = true)
    private int excursionID;
    private int vacationID;

    public Excursion() {
        super();
    }

    public Excursion(String title, int excursionID, int vacationID, String date) {
        super(title, date);
        this.excursionID = excursionID;
        this.vacationID = vacationID;
    }

    public String getExcursionDate() {
        return getDate();
    }

    public void setExcursionDate(String date) {
        setDate(date);
    }

    public int getVacationID() {
        return vacationID;
    }

    public void setVacationID(int vacationID) {
        this.vacationID = vacationID;
    }

    public String getExcursionTitle() {
        return getTitle();
    }

    public void setExcursionTitle(String title) {
        setTitle(title);
    }

    public int getExcursionID() {
        return excursionID;
    }

    public void setExcursionID(int excursionID) {
        this.excursionID = excursionID;
    }

    @Override
    public String getDetails() {
        return "Excursion: " + getTitle() + " on " + getDate();
    }
}
