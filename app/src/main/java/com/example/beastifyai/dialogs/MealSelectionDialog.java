package com.example.beastifyai.dialogs;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.example.beastifyai.R;
import com.example.beastifyai.models.MealType;

public class MealSelectionDialog extends DialogFragment {
    private OnMealTypeSelectedListener listener;

    public interface OnMealTypeSelectedListener {
        void onMealTypeSelected(MealType mealType);
    }

    public void setOnMealTypeSelectedListener(OnMealTypeSelectedListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_meal_selection, null);

        Spinner mealTypeSpinner = view.findViewById(R.id.spinnerMealType);
        ArrayAdapter<MealType> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                MealType.values()
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        mealTypeSpinner.setAdapter(adapter);

        builder.setView(view)
                .setTitle("Select Meal Type")
                .setPositiveButton("Confirm", (dialog, which) -> {
                    if (listener != null) {
                        MealType selectedMealType = (MealType) mealTypeSpinner.getSelectedItem();
                        listener.onMealTypeSelected(selectedMealType);
                    }
                })
                .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        return builder.create();
    }
} 