package com.example.tripplanningapp;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class TripDetailsActivity extends AppCompatActivity {

    private TextView txtTitleDetail, txtInfoDetail, txtNotesDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        txtTitleDetail = findViewById(R.id.txtTitleDetail);
        txtInfoDetail = findViewById(R.id.txtInfoDetail);
        txtNotesDetail = findViewById(R.id.txtNotesDetail);

        TripItem item = (TripItem) getIntent().getSerializableExtra("trip");
        if (item != null) {
            txtTitleDetail.setText(item.getTitle());

            String info = "Destination: " + item.getDestination() +
                    "\nDate: " + item.getDate() +
                    "\nType: " + item.getTripType() +
                    "\nImportant: " + (item.isImportant() ? "Yes" : "No") +
                    "\nRequires visa: " + (item.isRequiresVisa() ? "Yes" : "No");

            txtInfoDetail.setText(info);

            txtNotesDetail.setText("Notes:\n" + item.getNotes());
        }
    }
}
