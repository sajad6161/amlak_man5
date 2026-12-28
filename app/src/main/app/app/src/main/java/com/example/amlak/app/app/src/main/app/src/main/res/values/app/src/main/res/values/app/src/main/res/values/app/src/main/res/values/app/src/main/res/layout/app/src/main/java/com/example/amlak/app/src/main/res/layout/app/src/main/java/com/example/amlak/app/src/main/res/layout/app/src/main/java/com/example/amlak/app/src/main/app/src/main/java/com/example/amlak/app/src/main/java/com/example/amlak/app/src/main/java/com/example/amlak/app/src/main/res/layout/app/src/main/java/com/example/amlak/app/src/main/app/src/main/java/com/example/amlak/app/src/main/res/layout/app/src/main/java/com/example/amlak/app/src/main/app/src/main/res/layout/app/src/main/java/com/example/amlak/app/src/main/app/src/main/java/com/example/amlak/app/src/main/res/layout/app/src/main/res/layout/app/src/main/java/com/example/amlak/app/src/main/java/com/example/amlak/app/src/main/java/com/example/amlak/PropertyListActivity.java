package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import android.app.AlertDialog;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class PropertyListActivity extends Activity {

    ListView listView;
    ArrayList<String> items;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_property_list);

        listView = findViewById(R.id.listProperties);

        items = new ArrayList<>();

        adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_list_item_1,
            items
        );

        listView.setAdapter(adapter);

        listView.setOnItemLongClickListener((parent, view, position, id) -> {

            new AlertDialog.Builder(this)
                .setTitle("حذف ملک")
                .setMessage("آیا از حذف این ملک مطمئن هستید؟")
                .setPositiveButton("بله", (dialog, which) -> {

                    PropertyStorage.deleteProperty(this, position);

                    loadProperties();

                    Toast.makeText(this,
                        "ملک حذف شد",
                        Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("خیر", null)
                .show();

            return true;
        });

        loadProperties();
    }

    private void loadProperties() {

        items.clear();

        JSONArray properties = PropertyStorage.getProperties(this);

        for (int i = 0; i < properties.length(); i++) {

            try {
                JSONObject property = properties.getJSONObject(i);

                items.add(
                    "نام ملک: " + property.optString("title") +
                    "\nآدرس: " + property.optString("address") +
                    "\nقیمت: " + property.optString("price") +
                    "\nمتراژ: " + property.optString("area") +
                    "\nاتاق: " + property.optString("rooms") +
                    "\n\nبرای حذف، چند لحظه روی ملک نگه دارید."
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (items.isEmpty()) {
            items.add("هنوز ملکی ثبت نشده است.");
        }

        adapter.notifyDataSetChanged();
    }
}
