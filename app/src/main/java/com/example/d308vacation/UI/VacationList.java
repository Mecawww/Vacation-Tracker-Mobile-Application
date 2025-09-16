package com.example.d308vacation.UI;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.content.Intent;
import android.view.Menu;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.SearchView;

import com.example.d308vacation.Database.Repository;
import com.example.d308vacation.Entities.Excursion;
import com.example.d308vacation.Entities.Vacation;
import com.example.d308vacation.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class VacationList extends AppCompatActivity {
    private Repository repository;
    private VacationAdapter vacationAdapter;
    private List<Vacation> allVacations = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vacation_list);

        FloatingActionButton fab = findViewById(R.id.floatingActionButton);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationList.this, VacationDetails.class);
                startActivity(intent);
            }
        });

        RecyclerView recyclerView = findViewById(R.id.recyclerview);
        repository = new Repository(getApplication());
        allVacations = repository.getmAllVacations();
        vacationAdapter = new VacationAdapter(this);
        recyclerView.setAdapter(vacationAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        vacationAdapter.setVacations(allVacations);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.menu_vacation_list, menu);

        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        searchView.setQueryHint("Search vacations..");

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterVacations(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterVacations(newText);
                return true;
            }
        });

        return true;
    }

    private void filterVacations(String query) {
        List<Vacation> filteredList = new ArrayList<>();
        for (Vacation vacation : allVacations) {
            if (vacation.getVacationTitle().toLowerCase().contains(query.toLowerCase()) ||
                vacation.getVacationHotel().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(vacation);
            }
        }
        vacationAdapter.setVacations(filteredList);
    }

    @Override
    protected void onResume() {
        super.onResume();
        allVacations = repository.getmAllVacations();
        vacationAdapter.setVacations(allVacations);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId()==R.id.sample) {
            repository = new Repository(getApplication());
            //Toast.makeText(VacationList.this,"input sample data",Toast.LENGTH_LONG).show();
            Vacation vacation = new Vacation(0, "Japan", "Hyatt", "08/15/2025", "08/25/2025");
            repository.insert(vacation);
            vacation = new Vacation(0, "Maldives", "Marriott", "03/01/2026", "03/10/2026");
            repository.insert(vacation);
            Excursion excursion = new Excursion("Snorkeling", 0, 1, "08/20/2025");
            repository.insert(excursion);
            excursion = new Excursion("Guided Tour", 0, 2, "03/04/2026");
            repository.insert(excursion);

            allVacations = repository.getmAllVacations();
            vacationAdapter.setVacations(allVacations);
            return true;
        }
        if(item.getItemId()==android.R.id.home){
            this.finish();
            return true;
        }

        if(item.getItemId()== R.id.action_report) {
            Intent intent = new Intent(VacationList.this, ReportActivity.class);
            startActivity(intent);
            return true;
        }
        return true;
    }
}