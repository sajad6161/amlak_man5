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

            JSONArray properties = getProperties(context);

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

    public static void deleteProperty(Context context, int position) {

        JSONArray properties = getProperties(context);
        JSONArray newProperties = new JSONArray();

        for (int i = 0; i < properties.length(); i++) {

            if (i != position) {
                newProperties.put(properties.optJSONObject(i));
            }
        }

        SharedPreferences prefs =
            context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        prefs.edit()
            .putString(KEY_PROPERTIES, newProperties.toString())
            .apply();
    }
}
