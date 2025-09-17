package com.example.d308vacation.Entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vacations")
public class Vacation extends TripItem {

    @PrimaryKey(autoGenerate = true)
    public int vacationID;
    private String vacationHotel;
    private String endDate;

    public Vacation() {
        super();
    }

    public Vacation(int vacationID, String title, String vacationHotel, String startDate, String endDate) {
        super(title, startDate);
        this.vacationID = vacationID;
        this.vacationHotel = vacationHotel;
        this.endDate = endDate;
    }

    public int getVacationID() {
        return vacationID;
    }

    public void setVacationID(int vacationID) {
        this.vacationID = vacationID;
    }

    public String getVacationTitle() {
        return getTitle();
    }

    public void setVacationTitle(String title) {
        setTitle(title);
    }

    public String getVacationHotel() {
        return vacationHotel;
    }

    public void setVacationHotel(String vacationHotel) {
        this.vacationHotel = vacationHotel;
    }

    public String getStartDate() {return getDate();}

    public void setStartDate(String startDate) {setDate(startDate);}

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getDetails() {
        return "Vacation: " + getTitle() + " at " + vacationHotel + " from " + getDate() + " to " + endDate;
    }
}
