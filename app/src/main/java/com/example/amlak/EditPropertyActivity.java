
package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class EditPropertyActivity extends Activity {

    EditText etTitle, etAddress, etPrice, etArea, etRooms;
    int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_property);

        etTitle = findViewById(R.id.etEditTitle);
        etAddress = findViewById(R.id.etEditAddress);
        etPrice = findViewById(R.id.etEditPrice);
        etArea = findViewById(R.id.etEditArea);
        etRooms = findViewById(R.id.etEditRooms);

        position = getIntent().getIntExtra("position", -1);

        if (position < 0) {
            finish();
            return;
        }

        JSONArray properties = PropertyStorage.getProperties(this);

        if (position >= properties.length()) {
            finish();
            return;
        }

        JSONObject property = properties.optJSONObject(position);

        if (property == null) {
            finish();
            return;
        }

        etTitle.setText(property.optString("title"));
        etAddress.setText(property.optString("address"));
        etPrice.setText(property.optString("price"));
        etArea.setText(property.optString("area"));
        etRooms.setText(property.optString("rooms"));

        Button btnUpdate = findViewById(R.id.btnUpdateProperty);

        btnUpdate.setOnClickListener(v -> {

            String title = etTitle.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String price = etPrice.getText().toString().trim();
            String area = etArea.getText().toString().trim();
            String rooms = etRooms.getText().toString().trim();

            if (title.isEmpty() || address.isEmpty() || price.isEmpty()) {
                Toast.makeText(this,
                    "عنوان، آدرس و قیمت الزامی هستند",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            PropertyStorage.updateProperty(
                this, position, title, address, price, area, rooms
            );

            Toast.makeText(this,
                "اطلاعات ملک ویرایش شد",
                Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}
