package com.example.beastifyai.data.db;

import androidx.room.TypeConverter;
import com.example.beastifyai.data.model.MealType;

public class MealTypeConverter {
    @TypeConverter
    public static MealType fromString(String value) {
        return value == null ? null : MealType.valueOf(value);
    }

    @TypeConverter
    public static String toString(MealType type) {
        return type == null ? null : type.name();
    }
} 