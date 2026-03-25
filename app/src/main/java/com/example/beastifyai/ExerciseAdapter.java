package com.example.beastifyai;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ExerciseAdapter extends RecyclerView.Adapter<ExerciseAdapter.ExerciseViewHolder> {
    private final String[] exercises;
    private final String[] descriptions;
    private final Context context;

    public ExerciseAdapter(Context context, String[] exercises, String[] descriptions) {
        this.context = context;
        this.exercises = exercises;
        this.descriptions = descriptions;
    }

    @NonNull
    @Override
    public ExerciseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_exercise, parent, false);
        return new ExerciseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExerciseViewHolder holder, int position) {
        holder.exerciseTitle.setText(exercises[position]);
        holder.exerciseDescription.setText(descriptions[position]);
        
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ExerciseDetailsActivity.class);
            intent.putExtra("exerciseType", exercises[position]);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return exercises.length;
    }

    static class ExerciseViewHolder extends RecyclerView.ViewHolder {
        TextView exerciseTitle;
        TextView exerciseDescription;

        ExerciseViewHolder(@NonNull View itemView) {
            super(itemView);
            exerciseTitle = itemView.findViewById(R.id.exerciseTitle);
            exerciseDescription = itemView.findViewById(R.id.exerciseDescription);
        }
    }
} 