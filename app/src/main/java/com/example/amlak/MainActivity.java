
package com.example.amlak;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends Activity {

    LinearLayout propertyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("املاک من");
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 20, 10, 20);
        root.addView(title);

        Button addButton = new Button(this);
        addButton.setText("ثبت ملک جدید");

        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                MainActivity.this,
                AddPropertyActivity.class
            );
            startActivity(intent);
        });

        root.addView(addButton);

        ScrollView scrollView = new ScrollView(this);

        propertyList = new LinearLayout(this);
        propertyList.setOrientation(LinearLayout.VERTICAL);

        scrollView.addView(propertyList);

        root.addView(scrollView,
            new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0, 1
            ));

        setContentView(root);

        loadProperties();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (propertyList != null) {
            loadProperties();
        }
    }

    private void loadProperties() {

        propertyList.removeAllViews();

        JSONArray properties =
            PropertyStorage.getProperties(this);

        if (properties.length() == 0) {
            TextView empty = new TextView(this);
            empty.setText("هنوز ملکی ثبت نشده است");
            empty.setTextSize(18);
            empty.setGravity(Gravity.CENTER);
            propertyList.addView(empty);
            return;
        }

        for (int i = 0; i < properties.length(); i++) {

            JSONObject property =
                properties.optJSONObject(i);

            if (property == null) continue;

            final int position = i;

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(20, 20, 20, 20);

            TextView details = new TextView(this);

            details.setText(
                "عنوان: " + property.optString("title") +
                "\nآدرس: " + property.optString("address") +
                "\nقیمت: " + property.optString("price") +
                "\nمتراژ: " + property.optString("area") +
                "\nاتاق: " + property.optString("rooms")
            );

            details.setTextSize(17);
            card.addView(details);

            Button editButton = new Button(this);
            editButton.setText("ویرایش ملک");

            editButton.setOnClickListener(v -> {

                Intent intent = new Intent(
                    MainActivity.this,
                    EditPropertyActivity.class
                );

                intent.putExtra("position", position);
                startActivity(intent);
            });

            card.addView(editButton);
            propertyList.addView(card);
        }
    }
}
