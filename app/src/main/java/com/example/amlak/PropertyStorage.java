package com.example.amlak;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

public class PropertyStorage {

    private static final String PREFS_NAME = "amlak_storage";
    private static final String KEY_PROPERTIES = "properties";

    public static JSONArray getProperties(Context context) {

        SharedPreferences prefs =
            context.getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
            );

        try {
            return new JSONArray(
                prefs.getString(KEY_PROPERTIES, "[]")
            );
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
        String title,
        String address,
        String price,
        String area,
        String rooms
    ) {

        JSONObject property = new JSONObject();

        try {
            property.put("title", title);
            property.put("address", address);
            property.put("price", price);
            property.put("area", area);
            property.put("rooms", rooms);
        } catch (Exception e) {
            return;
        }

        JSONArray properties = getProperties(context);
        properties.put(property);

        saveProperties(context, properties);
    }

    public static void updateProperty(
        Context context,
        int position,
        String title,
        String address,
        String price,
        String area,
        String rooms
    ) {

        JSONArray properties = getProperties(context);

        if (position < 0 || position >= properties.length()) {
            return;
        }

        JSONObject property = properties.optJSONObject(position);

        if (property == null) {
            return;
        }

        try {
            property.put("title", title);
            property.put("address", address);
            property.put("price", price);
            property.put("area", area);
            property.put("rooms", rooms);

            saveProperties(context, properties);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
