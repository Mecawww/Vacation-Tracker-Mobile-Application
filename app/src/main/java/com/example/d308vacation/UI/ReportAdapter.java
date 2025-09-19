package com.example.d308vacation.UI;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308vacation.Entities.Vacation;
import com.example.d308vacation.R;

import java.util.ArrayList;
import java.util.List;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.ReportViewHolder> {

    private final List<Vacation> vacations = new ArrayList<>();

    public ReportAdapter() {
    }

    public void setVacations(List<Vacation> newVacations) {
        vacations.clear();
        if (newVacations != null) {
            vacations.addAll(newVacations);
        }
        notifyDataSetChanged();
    }

    public static class ReportViewHolder extends RecyclerView.ViewHolder {
        TextView title, hotel, startDate, endDate;

        public ReportViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.reportVacationTitle);
            hotel = itemView.findViewById(R.id.reportVacationHotel);
            startDate = itemView.findViewById(R.id.reportStartDate);
            endDate = itemView.findViewById(R.id.reportEndDate);
        }
    }

    @NonNull
    @Override
    public ReportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.report_list_item, parent, false);
        return new ReportViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ReportViewHolder holder, int position) {
        Vacation vacation = vacations.get(position);
        holder.title.setText(vacation.getVacationTitle());
        holder.hotel.setText(vacation.getVacationHotel());
        holder.startDate.setText(vacation.getStartDate());
        holder.endDate.setText(vacation.getEndDate());
    }

    @Override
    public int getItemCount() {
        return vacations.size();
    }
}