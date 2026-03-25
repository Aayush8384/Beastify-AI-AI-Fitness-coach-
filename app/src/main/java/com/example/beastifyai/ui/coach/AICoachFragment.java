package com.example.beastifyai.ui.coach;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.beastifyai.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;


public class AICoachFragment extends Fragment {
    private RecyclerView workoutPlanRecyclerView;
    private TextView welcomeMessage;
    private TextView aiRecommendation;
    private TextView todayFocus;
    private TextView todayTip;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_ai_coach, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        setupWorkoutPlan();
        updateTodaysFocus();
    }

    private void initViews(View view) {
        workoutPlanRecyclerView = view.findViewById(R.id.workoutPlanRecyclerView);
        welcomeMessage = view.findViewById(R.id.welcomeMessage);
        aiRecommendation = view.findViewById(R.id.aiRecommendation);
        todayFocus = view.findViewById(R.id.todayFocus);
        todayTip = view.findViewById(R.id.todayTip);

        // TODO: Get user's name from preferences
        welcomeMessage.setText("Hey there! 👋");
        aiRecommendation.setText("Based on your 5-day workout preference, here's your personalized plan:");
    }

    private void setupWorkoutPlan() {
        List<WorkoutDay> workoutPlan = generateWorkoutPlan();
        WorkoutPlanAdapter adapter = new WorkoutPlanAdapter(workoutPlan);
        workoutPlanRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        workoutPlanRecyclerView.setAdapter(adapter);
    }

    private List<WorkoutDay> generateWorkoutPlan() {
        List<WorkoutDay> plan = new ArrayList<>();
        plan.add(new WorkoutDay("Day 1", "Chest + Triceps", "🏋️‍♂️", 
            "Bench Press 4x8-12\nIncline DB Press 3x10\nTricep Pushdowns 3x12"));
        plan.add(new WorkoutDay("Day 2", "Back + Biceps", "💪", 
            "Deadlifts 4x8\nPull-ups 3x10\nBarbell Curls 3x12"));
        plan.add(new WorkoutDay("Day 3", "Legs", "🦵", 
            "Squats 4x8-12\nLeg Press 3x12\nCalf Raises 4x15"));
        plan.add(new WorkoutDay("Day 4", "Shoulders", "🏋️", 
            "Military Press 4x8-12\nLateral Raises 3x12\nFront Raises 3x12"));
        plan.add(new WorkoutDay("Day 5", "Full Body", "💪", 
            "Compound movements\nHIIT Cardio\nCore workout"));
        return plan;
    }

    private void updateTodaysFocus() {
        int dayOfWeek = Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
        // Adjust for Sunday being 1 in Calendar
        int workoutDay = (dayOfWeek - 2 + 7) % 7;
        
        if (workoutDay < 5) {
            List<WorkoutDay> plan = generateWorkoutPlan();
            WorkoutDay today = plan.get(workoutDay);
            todayFocus.setText(today.getTitle() + " - " + today.getSubtitle());
            todayTip.setText("💡 Tip: Focus on proper form and controlled movements");
        } else {
            todayFocus.setText("Rest Day - Focus on recovery and mobility");
            todayTip.setText("💡 Tip: Stay hydrated and get 7-8 hours of sleep for optimal recovery");
        }
    }

    private static class WorkoutDay {
        private final String title;
        private final String subtitle;
        private final String emoji;
        private final String details;

        WorkoutDay(String title, String subtitle, String emoji, String details) {
            this.title = title;
            this.subtitle = subtitle;
            this.emoji = emoji;
            this.details = details;
        }

        public String getTitle() { return title; }
        public String getSubtitle() { return subtitle; }
        public String getEmoji() { return emoji; }
        public String getDetails() { return details; }
    }

    private static class WorkoutPlanAdapter extends RecyclerView.Adapter<WorkoutPlanAdapter.ViewHolder> {
        private final List<WorkoutDay> workoutPlan;

        WorkoutPlanAdapter(List<WorkoutDay> workoutPlan) {
            this.workoutPlan = workoutPlan;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_workout_day, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            WorkoutDay day = workoutPlan.get(position);
            holder.titleText.setText(day.getTitle());
            holder.subtitleText.setText(String.format("%s %s", day.getEmoji(), day.getSubtitle()));
            holder.detailsText.setText(day.getDetails());
        }

        @Override
        public int getItemCount() {
            return workoutPlan.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView titleText;
            TextView subtitleText;
            TextView detailsText;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                titleText = itemView.findViewById(R.id.workoutDayTitle);
                subtitleText = itemView.findViewById(R.id.workoutDaySubtitle);
                detailsText = itemView.findViewById(R.id.workoutDayDetails);
            }
        }
    }
} 