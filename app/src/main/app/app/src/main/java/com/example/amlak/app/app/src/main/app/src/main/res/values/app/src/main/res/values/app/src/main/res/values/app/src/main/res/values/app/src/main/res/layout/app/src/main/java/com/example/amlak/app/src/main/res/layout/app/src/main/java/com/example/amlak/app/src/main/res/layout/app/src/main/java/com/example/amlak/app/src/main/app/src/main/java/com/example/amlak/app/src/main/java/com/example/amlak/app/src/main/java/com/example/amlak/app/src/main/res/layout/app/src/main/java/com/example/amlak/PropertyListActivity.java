package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.ArrayAdapter;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class PropertyListActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_property_list);

        ListView listView = findViewById(R.id.listProperties);

        JSONArray properties = PropertyStorage.getProperties(this);

        ArrayList<String> items = new ArrayList<>();

        for (int i = 0; i < properties.length(); i++) {
            try {
                JSONObject property = properties.getJSONObject(i);

                String item =
                    "نام ملک: " + property.optString("title") +
                    "\nآدرس: " + property.optString("address") +
                    "\nقیمت: " + property.optString("price") +
                    "\nمتراژ: " + property.optString("area") +
                    "\nتعداد اتاق: " + property.optString("rooms");

                items.add(item);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (items.isEmpty()) {
            items.add("هنوز ملکی ثبت نشده است.");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_list_item_1,
            items
        );

        listView.setAdapter(adapter);
    }
}
