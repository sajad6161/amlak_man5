package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddPropertyActivity extends Activity {

    EditText etTitle, etAddress, etPrice, etArea, etRooms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_property);

        etTitle = findViewById(R.id.etTitle);
        etAddress = findViewById(R.id.etAddress);
        etPrice = findViewById(R.id.etPrice);
        etArea = findViewById(R.id.etArea);
        etRooms = findViewById(R.id.etRooms);

        Button btnSave = findViewById(R.id.btnSaveProperty);

        btnSave.setOnClickListener(v -> {

            String title = etTitle.getText().toString();
            String address = etAddress.getText().toString();
            String price = etPrice.getText().toString();

            if (title.isEmpty() || address.isEmpty() || price.isEmpty()) {
                Toast.makeText(this,
                    "لطفاً اطلاعات ضروری را وارد کنید",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                "اطلاعات ملک دریافت شد",
                Toast.LENGTH_SHORT).show();
        });
    }
}
