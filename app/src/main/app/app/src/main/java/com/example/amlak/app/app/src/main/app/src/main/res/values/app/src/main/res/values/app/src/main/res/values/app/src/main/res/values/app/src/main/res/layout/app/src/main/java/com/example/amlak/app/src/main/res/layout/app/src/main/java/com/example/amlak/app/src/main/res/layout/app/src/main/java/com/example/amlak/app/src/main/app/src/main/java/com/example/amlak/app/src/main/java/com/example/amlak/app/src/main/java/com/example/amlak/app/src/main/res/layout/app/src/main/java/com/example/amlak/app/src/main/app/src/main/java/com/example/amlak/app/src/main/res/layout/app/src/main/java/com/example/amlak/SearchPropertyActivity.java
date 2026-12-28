package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class SearchPropertyActivity extends Activity {

    EditText etSearch;
    ListView listView;
    ArrayList<String> results;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_property);

        etSearch = findViewById(R.id.etSearch);
        listView = findViewById(R.id.listSearchResults);

        Button btnSearch = findViewById(R.id.btnSearchProperty);

        results = new ArrayList<>();

        adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_list_item_1,
            results
        );

        listView.setAdapter(adapter);

        btnSearch.setOnClickListener(v -> searchProperties());
    }

    private void searchProperties() {

        String query = etSearch.getText().toString().trim();

        results.clear();

        JSONArray properties = PropertyStorage.getProperties(this);

        for (int i = 0; i < properties.length(); i++) {

            try {
                JSONObject property = properties.getJSONObject(i);

                String title = property.optString("title");
                String address = property.optString("address");

                if (title.toLowerCase().contains(query.toLowerCase())
                    || address.toLowerCase().contains(query.toLowerCase())) {

                    results.add(
                        "نام ملک: " + title +
                        "\nآدرس: " + address +
                        "\nقیمت: " + property.optString("price") +
                        "\nمتراژ: " + property.optString("area") +
                        "\nاتاق: " + property.optString("rooms")
                    );
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        adapter.notifyDataSetChanged();

        if (results.isEmpty()) {
            Toast.makeText(this,
                "ملکی پیدا نشد",
                Toast.LENGTH_SHORT).show();
        }
    }
}
