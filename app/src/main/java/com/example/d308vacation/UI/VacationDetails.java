package com.example.d308vacation.UI;

import android.Manifest;
import android.content.Intent;
import android.app.PendingIntent;
import android.app.AlarmManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import android.app.DatePickerDialog;
import android.widget.DatePicker;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308vacation.Database.Repository;
import com.example.d308vacation.Entities.Excursion;
import com.example.d308vacation.Entities.Vacation;
import com.example.d308vacation.Utils.InputSanitizer;
import com.example.d308vacation.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class VacationDetails extends AppCompatActivity {

    String title;
    String hotel;
    int vacationID;
    String startDate;
    String endDate;

    EditText editTitle;
    EditText editHotel;
    EditText editStartDate;
    EditText editEndDate;

    Repository repository;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vacation_details);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        1);
            }
        }

        FloatingActionButton fab = findViewById(R.id.floatingActionButton2);

        editTitle = findViewById(R.id.titletext);
        editHotel = findViewById(R.id.hoteltext);
        editStartDate = findViewById(R.id.starttext);
        editEndDate = findViewById(R.id.endtext);

        vacationID = getIntent().getIntExtra("id", -1);
        title = getIntent().getStringExtra("title");
        hotel = getIntent().getStringExtra("hotel");
        startDate = getIntent().getStringExtra("startdate");
        endDate = getIntent().getStringExtra("enddate");
        editTitle.setText(title);
        editHotel.setText(hotel);
        editStartDate.setText(startDate);
        editEndDate.setText(endDate);

        editStartDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog(editStartDate);
            }
        });

        editEndDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog(editEndDate);
            }
        });


        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationDetails.this, ExcursionDetails.class);
                intent.putExtra("vacationID", vacationID);
                intent.putExtra("vacationStart", editStartDate.getText().toString());
                intent.putExtra("vacationEnd", editEndDate.getText().toString());
                startActivity(intent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;


        });
        RecyclerView recyclerView = findViewById(R.id.excursionrecyclerview);
        repository = new Repository(getApplication());
        final ExcursionAdapter excursionAdapter = new ExcursionAdapter(
                this,
                vacationID,
                editStartDate.getText().toString(),
                editEndDate.getText().toString()
        );
        recyclerView.setAdapter(excursionAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        List<Excursion> filteredExcursions = new ArrayList<>();
        for (Excursion e : repository.getmAllExcursions()) {
            if (e.getVacationID() == vacationID) filteredExcursions.add(e);
        }
        excursionAdapter.setExcursions(filteredExcursions);
    }

    private void showDatePickerDialog(final EditText target) {
        final Calendar calendar = Calendar.getInstance();

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        String date = String.format("%02d/%02d/%04d", month + 1, dayOfMonth, year);
                        target.setText(date);
                    }
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.show();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_vacation_details, menu);
        return true;
    }

    private boolean validateDates(String start, String end) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);

        try {
            Date startDate = sdf.parse(start);
            Date endDate = sdf.parse(end);

            if (endDate.before(startDate)) {
                Toast.makeText(this, "End date must be after start date.", Toast.LENGTH_LONG).show();
                return false;
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    private void vacationNotify(String dateStr, String vacationTitle, String type) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            Date date = sdf.parse(dateStr);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(Calendar.HOUR_OF_DAY, 9);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);

            Intent intent = new Intent(this, MyReceiver.class);
            intent.putExtra("title", vacationTitle);
            intent.putExtra("type", type);

            int requestCode = (vacationTitle + type).hashCode();

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    requestCode,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            if (alarmManager != null) {
                alarmManager.set(
                        AlarmManager.RTC_WAKEUP,
                        calendar.getTimeInMillis(),
                        pendingIntent
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to set notification.", Toast.LENGTH_SHORT).show();
        }
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.vacationsave) {

            String start = editStartDate.getText().toString();
            String end = editEndDate.getText().toString();

            if (!validateDates(start, end)) {
                return true;
            }

            Vacation vacation;
            if (vacationID == -1) {
                if (repository.getmAllVacations().size() == 0) vacationID = 1;
                else
                    vacationID = repository.getmAllVacations().get(repository.getmAllVacations().size() - 1).getVacationID() + 1;
                vacation = new Vacation(vacationID,
                        InputSanitizer.sanitize(editTitle.getText().toString()),
                        InputSanitizer.sanitize(editHotel.getText().toString()),
                        InputSanitizer.sanitize(editStartDate.getText().toString()),
                        InputSanitizer.sanitize(editEndDate.getText().toString()));
                repository.insert(vacation);
                this.finish();
            } else {
                vacation = new Vacation(vacationID,
                        InputSanitizer.sanitize(editTitle.getText().toString()),
                        InputSanitizer.sanitize(editHotel.getText().toString()),
                        InputSanitizer.sanitize(editStartDate.getText().toString()),
                        InputSanitizer.sanitize(editEndDate.getText().toString()));
                repository.update(vacation);
                this.finish();
            }
            return true;
        }

        if (item.getItemId() == R.id.vacationnotify) {
            vacationNotify(editStartDate.getText().toString(), editTitle.getText().toString(), "Start");
            vacationNotify(editEndDate.getText().toString(), editTitle.getText().toString(), "End");

            Toast.makeText(this, "Vacation Notification Set!", Toast.LENGTH_SHORT).show();

            return true;
        }

        if (item.getItemId() == R.id.vacationdelete) {
            List<Excursion> excursions = repository.getmAllExcursions();
            boolean hasExcursion = false;
            for (Excursion e : excursions) {
                if (e.getVacationID() == vacationID) {
                    hasExcursion = true;
                    break;
                }
            }

            if (hasExcursion) {
                Toast.makeText(this, "Unable to delete, vacation has an associated excursion.",
                        Toast.LENGTH_LONG).show();
            } else {
                Vacation vacation = new Vacation(vacationID, title, hotel, startDate, endDate);
                repository.delete(vacation);
                Toast.makeText(this, "Vacation deleted", Toast.LENGTH_SHORT).show();
                this.finish();
            }
            return true;
        }

        if (item.getItemId() == R.id.vacationshare) {
            String shareText = "Vacation: " + editTitle.getText().toString() +
                    "\nHotel: " + editHotel.getText().toString() +
                    "\nStart Date: " + editStartDate.getText().toString() +
                    "\nEnd Date: " + editEndDate.getText().toString();

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

            startActivity(Intent.createChooser(shareIntent, "Share Vacation Information"));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<Excursion> filteredExcursions = new ArrayList<>();
        for (Excursion e : repository.getmAllExcursions()) {
            if (e.getVacationID() == vacationID) {
                filteredExcursions.add(e);
            }
        }

        RecyclerView recyclerView = findViewById(R.id.excursionrecyclerview);
        ExcursionAdapter excursionAdapter = new ExcursionAdapter(this, vacationID, startDate, endDate);
        recyclerView.setAdapter(excursionAdapter);
        excursionAdapter.setExcursions(filteredExcursions);
    }

}