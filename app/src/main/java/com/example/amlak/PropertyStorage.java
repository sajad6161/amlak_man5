package com.example.amlak;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;

public class PropertyStorage {

    private static final String PREFS_NAME = "amlak_storage";
    private static final String KEY_PROPERTIES = "properties";

    public static JSONArray getProperties(Context context) {

        SharedPreferences prefs =
            context.getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
            );

        String json = prefs.getString(KEY_PROPERTIES, "[]");

        try {
            return new JSONArray(json);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    public static void saveProperties(
        Context context,
        JSONArray properties
    ) {

        SharedPreferences prefs =
            context.getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
            );

        prefs.edit()
            .putString(KEY_PROPERTIES, properties.toString())
            .apply();
    }

    public static void addProperty(
        Context context,
        org.json.JSONObject property
    ) {

        JSONArray properties = getProperties(context);

        properties.put(property);

        saveProperties(context, properties);
    }
}
