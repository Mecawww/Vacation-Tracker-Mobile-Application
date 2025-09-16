package com.example.d308vacation.UI;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308vacation.Database.Repository;
import com.example.d308vacation.Entities.Vacation;
import com.example.d308vacation.R;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Date;

public class ReportActivity extends AppCompatActivity {

    private Repository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        TextView titleView = findViewById(R.id.reportTitle);
        TextView timestampView = findViewById(R.id.reportTimestamp);
        RecyclerView recyclerView = findViewById(R.id.reportRecyclerView);

        String currentTime = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss", Locale.getDefault()).format(new Date());
        timestampView.setText("Created on: " + currentTime);

        repository = new Repository(getApplication());
        List<Vacation> allVacations = repository.getmAllVacations();

        ReportAdapter adapter = new ReportAdapter(allVacations);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
