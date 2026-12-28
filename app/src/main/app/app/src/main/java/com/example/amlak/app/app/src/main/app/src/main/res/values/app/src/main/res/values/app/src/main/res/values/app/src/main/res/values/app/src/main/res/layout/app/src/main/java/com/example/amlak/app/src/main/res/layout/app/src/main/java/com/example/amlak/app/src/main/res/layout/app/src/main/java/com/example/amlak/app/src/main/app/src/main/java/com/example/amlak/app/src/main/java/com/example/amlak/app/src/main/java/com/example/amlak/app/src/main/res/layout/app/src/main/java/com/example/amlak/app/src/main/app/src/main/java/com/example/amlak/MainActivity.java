package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnList = findViewById(R.id.btnList);
        Button btnSearch = findViewById(R.id.btnSearch);
        Button btnAbout = findViewById(R.id.btnAbout);

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(this, AddPropertyActivity.class));
        });

        btnList.setOnClickListener(v -> {
            startActivity(new Intent(this, PropertyListActivity.class));
        });

        btnSearch.setOnClickListener(v ->
            Toast.makeText(this, "جستجوی ملک به‌زودی فعال می‌شود",
                Toast.LENGTH_SHORT).show()
        );

        btnAbout.setOnClickListener(v ->
            Toast.makeText(this, "اپلیکیشن املاک من",
                Toast.LENGTH_SHORT).show()
        );
    }
}
