package com.example.d308vacation.UI;

import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308vacation.Database.Repository;
import com.example.d308vacation.Entities.Excursion;
import com.example.d308vacation.Utils.InputSanitizer;
import com.example.d308vacation.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExcursionDetails extends AppCompatActivity {

    int excursionID;
    int vacationID;
    String excursionTitle;
    String excursionDate;
    String vacationStart;
    String vacationEnd;

    EditText editTitle;
    EditText editDate;

    Repository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_excursion_details);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        }

        repository = new Repository(getApplication());

        editTitle = findViewById(R.id.excursionTitle);
        editDate = findViewById(R.id.excursionDate);

        excursionID = getIntent().getIntExtra("excursionID", -1);
        vacationID = getIntent().getIntExtra("vacationID", -1);
        excursionTitle = getIntent().getStringExtra("title");
        excursionDate = getIntent().getStringExtra("excursionDate");
        vacationStart = getIntent().getStringExtra("vacationStart");
        vacationEnd = getIntent().getStringExtra("vacationEnd");

        editTitle.setText(excursionTitle);
        editDate.setText(excursionDate);

        editDate.setOnClickListener(v -> showDatePickerDialog(editDate));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void showDatePickerDialog(final EditText target) {
        final Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    String dateStr = String.format("%02d/%02d/%04d", month + 1, dayOfMonth, year);
                    target.setText(dateStr);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    public boolean validateDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty() || vacationStart == null || vacationEnd == null) {
            Toast.makeText(this, "Date format invalid", Toast.LENGTH_LONG).show();
            return false;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        try {
            Date excursionDate = sdf.parse(dateStr);
            Date start = sdf.parse(vacationStart);
            Date end = sdf.parse(vacationEnd);

            if (excursionDate.before(start) || excursionDate.after(end)) {
                Toast.makeText(this, "Excursion must be within vacation dates", Toast.LENGTH_LONG).show();
                return false;
            }
        } catch (Exception e) {
            Toast.makeText(this, "Date format invalid", Toast.LENGTH_LONG).show();
            return false;
        }
        return true;
    }

    private void setExcursionNotification(String dateStr, String title) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            Date date = sdf.parse(dateStr);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(Calendar.HOUR_OF_DAY, 9);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);

            Intent intent = new Intent(this, MyReceiver.class);
            intent.putExtra("title", title);
            intent.putExtra("type", "Excursion");

            int requestCode = (title + dateStr).hashCode();
            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    requestCode,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            if (alarmManager != null) {
                alarmManager.set(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to set notification.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_excursion_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.excursionsave) {
            String title = InputSanitizer.sanitize(editTitle.getText().toString());
            String date = InputSanitizer.sanitize(editDate.getText().toString());

            if (!validateDate(date)) return true;

            Excursion excursion;
            if (excursionID == -1) {
                excursion = new Excursion(title, 0, vacationID, date);
                repository.insert(excursion);
            } else {
                excursion = new Excursion(title, excursionID, vacationID, date);
                repository.update(excursion);
            }
            this.finish();
            return true;
        }

        if (item.getItemId() == R.id.excursionnotify) {
            setExcursionNotification(editDate.getText().toString(), editTitle.getText().toString());
            Toast.makeText(this, "Excursion Notification Set!", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == R.id.excursiondelete) {
            Excursion excursion = new Excursion(
                    editTitle.getText().toString(),
                    excursionID,
                    vacationID,
                    editDate.getText().toString()
            );
            repository.delete(excursion);
            Toast.makeText(this, "Excursion deleted", Toast.LENGTH_SHORT).show();
            this.finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    public void setVacationStart(String start) {
        this.vacationStart = start;
    }

    public void setVacationEnd(String end) {
        this.vacationEnd = end;
    }
}
