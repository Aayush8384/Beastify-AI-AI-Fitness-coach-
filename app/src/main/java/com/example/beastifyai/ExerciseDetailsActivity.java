package com.example.beastifyai;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExerciseDetailsActivity extends AppCompatActivity {
    private RecyclerView exerciseDetailsList;
    private String exerciseType;
    private List<Exercise> exercises;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise_details);

        exerciseType = getIntent().getStringExtra("exerciseType");
        TextView title = findViewById(R.id.exerciseTypeTitle);
        title.setText(exerciseType);

        exerciseDetailsList = findViewById(R.id.exerciseDetailsList);
        exerciseDetailsList.setLayoutManager(new LinearLayoutManager(this));

        // Initialize exercises based on type
        exercises = getExercisesForType(exerciseType);
        ExerciseDetailsAdapter adapter = new ExerciseDetailsAdapter(exercises);
        exerciseDetailsList.setAdapter(adapter);
    }

    private List<Exercise> getExercisesForType(String type) {
        List<Exercise> exercises = new ArrayList<>();
        switch (type) {
            case "Push Day":
                // Add all chest exercises
                exercises.add(new Exercise("Dumbbell Press", "Mid chest, stabilizers", 
                    "1. Lie flat on a bench with a dumbbell in each hand, feet flat on the floor.\n" +
                    "2. Hold dumbbells at chest level with palms facing forward.\n" +
                    "3. Press the weights upward until arms are fully extended.\n" +
                    "4. Slowly lower back to the starting position.\n" +
                    "5. Keep shoulder blades retracted and core tight."));
                exercises.add(new Exercise("Incline Dumbbell Press", "Upper chest",
                    "1. Set bench at a 30-45° incline.\n" +
                    "2. Hold dumbbells at shoulder height with elbows bent.\n" +
                    "3. Press dumbbells upward while squeezing chest.\n" +
                    "4. Lower with control back to starting point.\n" +
                    "5. Don't lock elbows; maintain constant tension."));
                exercises.add(new Exercise("Cable Chest Flyes", "Inner and outer chest",
                    "1. Set pulleys slightly above shoulder level.\n" +
                    "2. Stand in the center, grab handles, and take a step forward.\n" +
                    "3. Slight bend in elbows, bring hands together in front of chest.\n" +
                    "4. Squeeze chest, then slowly return to start.\n" +
                    "5. Maintain a slight forward lean for stability."));

                // Add all shoulder exercises
                exercises.add(new Exercise("Shoulder Press", "Front and side deltoids",
                    "1. Sit/stand with dumbbells.\n" +
                    "2. Press overhead.\n" +
                    "3. Don't lock elbows at top.\n" +
                    "4. Lower to ear level.\n" +
                    "5. Keep core tight."));
                exercises.add(new Exercise("Lateral Raises", "Lateral deltoid",
                    "1. Hold dumbbells by sides.\n" +
                    "2. Raise arms sideways to shoulder level.\n" +
                    "3. Slight bend in elbows.\n" +
                    "4. Control down.\n" +
                    "5. No momentum."));
                exercises.add(new Exercise("Facepull", "Rear delts, posture",
                    "1. Use rope attachment at upper pulley.\n" +
                    "2. Pull rope towards forehead.\n" +
                    "3. Elbows flare outward.\n" +
                    "4. Squeeze shoulder blades.\n" +
                    "5. Control return."));

                // Add all tricep exercises
                exercises.add(new Exercise("Tricep Dips", "All tricep heads",
                    "1. Use parallel bars, arms extended.\n" +
                    "2. Keep torso upright or slightly forward.\n" +
                    "3. Lower body till elbows are bent 90°.\n" +
                    "4. Push back up by extending arms fully.\n" +
                    "5. Keep core tight throughout."));
                exercises.add(new Exercise("Overhead Extension", "Long head of triceps",
                    "1. Hold a dumbbell with both hands overhead.\n" +
                    "2. Keep elbows close to ears.\n" +
                    "3. Lower the weight behind head by bending elbows.\n" +
                    "4. Extend arms back up.\n" +
                    "5. Don't move upper arms; only forearms should move."));
                exercises.add(new Exercise("Tricep Pulldown", "Lateral tricep head",
                    "1. Use a cable machine with straight/angled bar.\n" +
                    "2. Stand upright, elbows tucked in.\n" +
                    "3. Pull bar down till arms are fully extended.\n" +
                    "4. Slowly let bar return upward.\n" +
                    "5. Do not swing or lean."));
                break;

            case "Pull Day":
                // Add all back exercises
                exercises.add(new Exercise("Lat Pulldown", "Outer and upper lats",
                    "1. Sit on machine, grip bar wider than shoulder width.\n" +
                    "2. Pull bar to upper chest.\n" +
                    "3. Squeeze lats, then return slowly.\n" +
                    "4. Don't swing or use momentum.\n" +
                    "5. Keep torso slightly leaned back."));
                exercises.add(new Exercise("Bent Over Rows", "Mid-back thickness",
                    "1. Hold barbell with overhand grip.\n" +
                    "2. Bend knees slightly, hinge at hips to 45°.\n" +
                    "3. Pull bar to lower chest/upper stomach.\n" +
                    "4. Squeeze shoulder blades.\n" +
                    "5. Lower with control."));
                exercises.add(new Exercise("Pull-ups", "Lats, teres major",
                    "1. Grip bar shoulder-width or wider.\n" +
                    "2. Hang with arms extended.\n" +
                    "3. Pull up until chin clears bar.\n" +
                    "4. Lower under control.\n" +
                    "5. Don't swing legs."));

                // Add all bicep exercises
                exercises.add(new Exercise("Bicep Curls", "Overall bicep mass",
                    "1. Stand with dumbbells/barbell.\n" +
                    "2. Curl weight by bending elbows only.\n" +
                    "3. Avoid swinging.\n" +
                    "4. Lower under control.\n" +
                    "5. Full range of motion."));
                exercises.add(new Exercise("Hammer Curls", "Brachialis, brachioradialis",
                    "1. Hold dumbbells with neutral grip.\n" +
                    "2. Curl up keeping wrist neutral.\n" +
                    "3. Squeeze at top.\n" +
                    "4. Lower under control.\n" +
                    "5. Keep elbows pinned."));
                exercises.add(new Exercise("Preacher Curls", "Short head",
                    "1. Sit at preacher bench.\n" +
                    "2. Curl bar/dumbbell slowly.\n" +
                    "3. Full squeeze at top.\n" +
                    "4. Lower until full stretch.\n" +
                    "5. Keep elbows fixed."));
                break;

            case "Leg Day":
                // Add leg exercises
                exercises.add(new Exercise("Squats", "Quadriceps, glutes, hamstrings",
                    "1. Stand with feet shoulder-width apart.\n" +
                    "2. Keep chest up and core tight.\n" +
                    "3. Lower body by bending knees and hips.\n" +
                    "4. Keep knees in line with toes.\n" +
                    "5. Push through heels to return to start."));
                exercises.add(new Exercise("Romanian Deadlifts", "Hamstrings, glutes",
                    "1. Hold barbell with overhand grip.\n" +
                    "2. Hinge at hips, keeping back straight.\n" +
                    "3. Lower bar along thighs until stretch in hamstrings.\n" +
                    "4. Drive hips forward to return to start.\n" +
                    "5. Keep bar close to body throughout."));
                exercises.add(new Exercise("Lunges", "Quadriceps, glutes, hamstrings",
                    "1. Step forward with one leg.\n" +
                    "2. Lower body until both knees are at 90°.\n" +
                    "3. Keep front knee above ankle.\n" +
                    "4. Push through front heel to return.\n" +
                    "5. Alternate legs."));

                // Add core exercises
                exercises.add(new Exercise("Plank", "Core stability",
                    "1. Start in push-up position on forearms.\n" +
                    "2. Keep body in straight line.\n" +
                    "3. Engage core and glutes.\n" +
                    "4. Hold position.\n" +
                    "5. Breathe steadily."));
                exercises.add(new Exercise("Russian Twists", "Obliques, core rotation",
                    "1. Sit with knees bent, feet off ground.\n" +
                    "2. Hold weight with both hands.\n" +
                    "3. Rotate torso side to side.\n" +
                    "4. Keep back straight.\n" +
                    "5. Control movement."));
                exercises.add(new Exercise("Leg Raises", "Lower abs",
                    "1. Lie flat on back.\n" +
                    "2. Keep legs straight.\n" +
                    "3. Raise legs to 90°.\n" +
                    "4. Lower with control.\n" +
                    "5. Keep lower back pressed to floor."));
                break;

            case "Upper Body":
                // Add all upper body exercises from Push and Pull days
                exercises.addAll(getExercisesForType("Push Day"));
                exercises.addAll(getExercisesForType("Pull Day"));
                break;

            case "Lower Body":
                // Add all lower body exercises from Leg Day
                exercises.addAll(getExercisesForType("Leg Day"));
                break;

            case "Full Body Workout":
                // Add exercises from all categories
                exercises.addAll(getExercisesForType("Push Day"));
                exercises.addAll(getExercisesForType("Pull Day"));
                exercises.addAll(getExercisesForType("Leg Day"));
                break;

            case "Core & Cardio":
                exercises.add(new Exercise("Plank", "Core stability",
                    "1. Start in push-up position on forearms.\n" +
                    "2. Keep body in straight line.\n" +
                    "3. Engage core and glutes.\n" +
                    "4. Hold position.\n" +
                    "5. Breathe steadily."));
                exercises.add(new Exercise("Russian Twists", "Obliques, core rotation",
                    "1. Sit with knees bent, feet off ground.\n" +
                    "2. Hold weight with both hands.\n" +
                    "3. Rotate torso side to side.\n" +
                    "4. Keep back straight.\n" +
                    "5. Control movement."));
                exercises.add(new Exercise("Mountain Climbers", "Cardio, core",
                    "1. Start in push-up position.\n" +
                    "2. Bring one knee to chest.\n" +
                    "3. Alternate legs quickly.\n" +
                    "4. Keep core tight.\n" +
                    "5. Maintain steady pace."));
                exercises.add(new Exercise("Burpees", "Full body cardio",
                    "1. Start standing.\n" +
                    "2. Drop to push-up position.\n" +
                    "3. Do a push-up.\n" +
                    "4. Jump feet to hands.\n" +
                    "5. Jump up with arms overhead."));
                break;

            default:
                exercises.add(new Exercise("Light Cardio", "General fitness",
                    "1. 30 minutes of walking or light jogging.\n" +
                    "2. Maintain steady pace.\n" +
                    "3. Keep heart rate elevated.\n" +
                    "4. Stay hydrated.\n" +
                    "5. Cool down properly."));
                break;
        }
        return exercises;
    }

    private static class Exercise {
        String name;
        String target;
        String steps;

        Exercise(String name, String target, String steps) {
            this.name = name;
            this.target = target;
            this.steps = steps;
        }
    }

    private static class ExerciseDetailsAdapter extends RecyclerView.Adapter<ExerciseDetailsAdapter.ExerciseViewHolder> {
        private final List<Exercise> exercises;
        private final Map<String, List<Exercise>> exercisesByBodyPart;

        ExerciseDetailsAdapter(List<Exercise> exercises) {
            this.exercises = exercises;
            this.exercisesByBodyPart = new HashMap<>();
            organizeExercisesByBodyPart();
        }

        private void organizeExercisesByBodyPart() {
            for (Exercise exercise : exercises) {
                String bodyPart = getBodyPartFromExercise(exercise);
                if (!exercisesByBodyPart.containsKey(bodyPart)) {
                    exercisesByBodyPart.put(bodyPart, new ArrayList<>());
                }
                exercisesByBodyPart.get(bodyPart).add(exercise);
            }
        }

        private String getBodyPartFromExercise(Exercise exercise) {
            if (exercise.target.toLowerCase().contains("chest")) {
                return "Chest";
            } else if (exercise.target.toLowerCase().contains("shoulder") || exercise.target.toLowerCase().contains("deltoid")) {
                return "Shoulders";
            } else if (exercise.target.toLowerCase().contains("tricep")) {
                return "Triceps";
            } else if (exercise.target.toLowerCase().contains("back") || exercise.target.toLowerCase().contains("lat")) {
                return "Back";
            } else if (exercise.target.toLowerCase().contains("bicep")) {
                return "Biceps";
            } else if (exercise.target.toLowerCase().contains("leg") || exercise.target.toLowerCase().contains("quad") || 
                      exercise.target.toLowerCase().contains("hamstring") || exercise.target.toLowerCase().contains("glute")) {
                return "Legs";
            } else if (exercise.target.toLowerCase().contains("core") || exercise.target.toLowerCase().contains("abs")) {
                return "Core";
            } else if (exercise.target.toLowerCase().contains("cardio")) {
                return "Cardio";
            }
            return "Other";
        }

        @NonNull
        @Override
        public ExerciseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_exercise_detail, parent, false);
            return new ExerciseViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ExerciseViewHolder holder, int position) {
            String bodyPart = (String) exercisesByBodyPart.keySet().toArray()[position];
            List<Exercise> bodyPartExercises = exercisesByBodyPart.get(bodyPart);
            
            holder.exerciseName.setText(bodyPart);
            holder.targetMuscles.setText(bodyPartExercises.size() + " exercises");
            holder.exerciseSteps.setText(""); // Clear steps initially
            
            // Set up expand/collapse functionality
            holder.expandButton.setOnClickListener(v -> {
                boolean isExpanded = holder.stepsContainer.getVisibility() == View.VISIBLE;
                holder.stepsContainer.setVisibility(isExpanded ? View.GONE : View.VISIBLE);
                holder.expandButton.setRotation(isExpanded ? 0 : 180);
                
                if (!isExpanded) {
                    // Create a new RecyclerView for exercises under this body part
                    RecyclerView exercisesRecyclerView = new RecyclerView(holder.itemView.getContext());
                    exercisesRecyclerView.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext()));
                    ExerciseListAdapter exerciseListAdapter = new ExerciseListAdapter(bodyPartExercises);
                    exercisesRecyclerView.setAdapter(exerciseListAdapter);
                    
                    // Clear previous views and add the new RecyclerView
                    holder.stepsContainer.removeAllViews();
                    holder.stepsContainer.addView(exercisesRecyclerView);
                }
            });
        }

        @Override
        public int getItemCount() {
            return exercisesByBodyPart.size();
        }

        static class ExerciseViewHolder extends RecyclerView.ViewHolder {
            TextView exerciseName;
            TextView targetMuscles;
            TextView exerciseSteps;
            ImageButton expandButton;
            LinearLayout stepsContainer;

            ExerciseViewHolder(@NonNull View itemView) {
                super(itemView);
                exerciseName = itemView.findViewById(R.id.exerciseName);
                targetMuscles = itemView.findViewById(R.id.targetMuscles);
                exerciseSteps = itemView.findViewById(R.id.exerciseSteps);
                expandButton = itemView.findViewById(R.id.expandButton);
                stepsContainer = itemView.findViewById(R.id.stepsContainer);
            }
        }
    }

    private static class ExerciseListAdapter extends RecyclerView.Adapter<ExerciseListAdapter.ExerciseItemViewHolder> {
        private final List<Exercise> exercises;

        ExerciseListAdapter(List<Exercise> exercises) {
            this.exercises = exercises;
        }

        @NonNull
        @Override
        public ExerciseItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_exercise_detail, parent, false);
            return new ExerciseItemViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ExerciseItemViewHolder holder, int position) {
            Exercise exercise = exercises.get(position);
            holder.exerciseName.setText(exercise.name);
            holder.targetMuscles.setText("Target: " + exercise.target);
            holder.exerciseSteps.setText(exercise.steps);
            
            holder.expandButton.setOnClickListener(v -> {
                boolean isExpanded = holder.stepsContainer.getVisibility() == View.VISIBLE;
                holder.stepsContainer.setVisibility(isExpanded ? View.GONE : View.VISIBLE);
                holder.expandButton.setRotation(isExpanded ? 0 : 180);
            });
        }

        @Override
        public int getItemCount() {
            return exercises.size();
        }

        static class ExerciseItemViewHolder extends RecyclerView.ViewHolder {
            TextView exerciseName;
            TextView targetMuscles;
            TextView exerciseSteps;
            ImageButton expandButton;
            LinearLayout stepsContainer;

            ExerciseItemViewHolder(@NonNull View itemView) {
                super(itemView);
                exerciseName = itemView.findViewById(R.id.exerciseName);
                targetMuscles = itemView.findViewById(R.id.targetMuscles);
                exerciseSteps = itemView.findViewById(R.id.exerciseSteps);
                expandButton = itemView.findViewById(R.id.expandButton);
                stepsContainer = itemView.findViewById(R.id.stepsContainer);
            }
        }
    }
} 