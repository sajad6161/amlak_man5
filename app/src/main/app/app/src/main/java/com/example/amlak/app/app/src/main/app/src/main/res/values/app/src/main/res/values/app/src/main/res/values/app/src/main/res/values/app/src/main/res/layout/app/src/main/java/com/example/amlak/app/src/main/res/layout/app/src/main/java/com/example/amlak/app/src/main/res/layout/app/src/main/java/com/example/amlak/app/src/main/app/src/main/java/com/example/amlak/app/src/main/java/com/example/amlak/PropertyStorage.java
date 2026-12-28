package com.example.amlak;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

public class PropertyStorage {

    private static final String PREF_NAME = "AmlakData";
    private static final String KEY_PROPERTIES = "properties";

    public static void saveProperty(
            Context context,
            String title,
            String address,
            String price,
            String area,
            String rooms) {

        try {
            SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

            String oldData = prefs.getString(KEY_PROPERTIES, "[]");

            JSONArray properties = new JSONArray(oldData);

            JSONObject property = new JSONObject();
            property.put("title", title);
            property.put("address", address);
            property.put("price", price);
            property.put("area", area);
            property.put("rooms", rooms);

            properties.put(property);

            prefs.edit()
                .putString(KEY_PROPERTIES, properties.toString())
                .apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static JSONArray getProperties(Context context) {

        try {
            SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

            return new JSONArray(
                prefs.getString(KEY_PROPERTIES, "[]")
            );

        } catch (Exception e) {
            return new JSONArray();
        }
    }
}
