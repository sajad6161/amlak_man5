
package com.example.amlak;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

public class PropertyStorage {

    private static final String PREF_NAME = "amlak_preferences";
    private static final String KEY_PROPERTIES = "properties";

    public static JSONArray getProperties(Context context) {
        try {
            SharedPreferences prefs =
                context.getSharedPreferences(
                    PREF_NAME,
                    Context.MODE_PRIVATE
                );

            String data = prefs.getString(KEY_PROPERTIES, "[]");

            return new JSONArray(data);

        } catch (Exception e) {
            e.printStackTrace();
            return new JSONArray();
        }
    }

    public static void addProperty(
        Context context,
        String title,
        String address,
        String price,
        String area,
        String rooms
    ) {
        try {
            JSONArray properties = getProperties(context);

            JSONObject property = new JSONObject();

            property.put("title", title);
            property.put("address", address);
            property.put("price", price);
            property.put("area", area);
            property.put("rooms", rooms);

            properties.put(property);

            saveProperties(context, properties);

        } catch (Exception e) {
            e.printStackTrace();
        }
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
        try {
            JSONArray properties = getProperties(context);

            if (position < 0 || position >= properties.length()) {
                return;
            }

            JSONObject property = new JSONObject();

            property.put("title", title);
            property.put("address", address);
            property.put("price", price);
            property.put("area", area);
            property.put("rooms", rooms);

            properties.put(position, property);

            saveProperties(context, properties);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteProperty(
        Context context,
        int position
    ) {
        try {
            JSONArray properties = getProperties(context);

            if (position < 0 || position >= properties.length()) {
                return;
            }

            JSONArray updated = new JSONArray();

            for (int i = 0; i < properties.length(); i++) {
                if (i != position) {
                    updated.put(properties.getJSONObject(i));
                }
            }

            saveProperties(context, updated);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void saveProperties(
        Context context,
        JSONArray properties
    ) {
        SharedPreferences prefs =
            context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
            );

        prefs.edit()
            .putString(KEY_PROPERTIES, properties.toString())
            .apply();
    }
}
