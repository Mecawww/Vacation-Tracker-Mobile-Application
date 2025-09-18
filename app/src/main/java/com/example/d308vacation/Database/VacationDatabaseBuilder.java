package com.example.d308vacation.Database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.d308vacation.Entities.Excursion;
import com.example.d308vacation.Entities.User;
import com.example.d308vacation.Entities.Vacation;
import com.example.d308vacation.dao.ExcursionDAO;
import com.example.d308vacation.dao.UserDAO;
import com.example.d308vacation.dao.VacationDAO;

@Database(entities = {Vacation.class, Excursion.class, User.class}, version = 6, exportSchema = false)
public abstract class VacationDatabaseBuilder extends RoomDatabase {
    public abstract VacationDAO vacationDAO();
    public abstract ExcursionDAO excursionDAO();
    public abstract UserDAO userDAO();
    private static volatile VacationDatabaseBuilder INSTANCE;

    static VacationDatabaseBuilder getDatabase(final Context context){
        if(INSTANCE==null){
            synchronized (VacationDatabaseBuilder.class) {
                if(INSTANCE==null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(), VacationDatabaseBuilder.class, "MyVacationDatabase.db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
