package com.example.test2.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test2.R;
import com.example.test2.model.Drink;

import java.util.ArrayList;
import java.util.List;

public class DrinksAdapter extends RecyclerView.Adapter<DrinksAdapter.DrinkViewHolder> {

    private List<Drink> items = new ArrayList<>();

    public void setItems(List<Drink> list) {
        items.clear();
        if (list != null) items.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DrinkViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_drink, parent, false);
        return new DrinkViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull DrinkViewHolder holder, int position) {
        Drink d = items.get(position);
        holder.tvName.setText(d.getName());
        holder.tvStrength.setText("Strength: " + d.getStrength());
        holder.tvDesc.setText(d.getDescription());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class DrinkViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvStrength, tvDesc;
        public DrinkViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvStrength = itemView.findViewById(R.id.tvStrength);
            tvDesc = itemView.findViewById(R.id.tvDesc);
        }
    }
}
