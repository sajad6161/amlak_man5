
package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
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

            String title = etTitle.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String price = etPrice.getText().toString().trim();
            String area = etArea.getText().toString().trim();
            String rooms = etRooms.getText().toString().trim();

            if (title.isEmpty() ||
                address.isEmpty() ||
                price.isEmpty()) {

                Toast.makeText(this,
                    "عنوان، آدرس و قیمت الزامی هستند",
                    Toast.LENGTH_SHORT).show();

                return;
            }

            PropertyStorage.addProperty(
                this,
                title,
                address,
                price,
                area,
                rooms
            );

            Toast.makeText(this,
                "ملک با موفقیت ثبت شد",
                Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}
