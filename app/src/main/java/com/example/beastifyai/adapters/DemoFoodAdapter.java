package com.example.beastifyai.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.beastifyai.R;
import com.example.beastifyai.data.DemoFood;
import com.example.beastifyai.data.MealType;

import java.util.List;

public class DemoFoodAdapter extends RecyclerView.Adapter<DemoFoodAdapter.ViewHolder> {
    private List<DemoFood> demoFoods;
    private OnFoodClickListener listener;

    public interface OnFoodClickListener {
        void onFoodClick(DemoFood food);
    }

    public DemoFoodAdapter(List<DemoFood> demoFoods, OnFoodClickListener listener) {
        this.demoFoods = demoFoods;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_demo_food, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DemoFood food = demoFoods.get(position);
        holder.foodNameTextView.setText(food.getName());
        holder.caloriesTextView.setText(String.format("%d cal", food.getCalories()));
        
        holder.addButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onFoodClick(food);
            }
        });
    }

    @Override
    public int getItemCount() {
        return demoFoods.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView foodNameTextView;
        TextView caloriesTextView;
        ImageButton addButton;

        ViewHolder(View itemView) {
            super(itemView);
            foodNameTextView = itemView.findViewById(R.id.foodNameTextView);
            caloriesTextView = itemView.findViewById(R.id.caloriesTextView);
            addButton = itemView.findViewById(R.id.addButton);
        }
    }
} 