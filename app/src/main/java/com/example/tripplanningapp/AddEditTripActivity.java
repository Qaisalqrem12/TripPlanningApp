package com.example.tripplanningapp;


import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;

public class AddEditTripActivity extends AppCompatActivity {

    private EditText edtTitle, edtDestination, edtNotes;
    private Button btnPickDate, btnSave;
    private TextView txtSelectedDate;
    private RadioGroup radioType;
    private RadioButton radioLeisure, radioWork, radioFamily;
    private CheckBox checkImportant;
    private Switch switchVisa;

    private ArrayList<TripItem> trips;
    private TripItem editingTrip = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_trip);

        edtTitle = findViewById(R.id.edtTitle);
        edtDestination = findViewById(R.id.edtDestination);
        edtNotes = findViewById(R.id.edtNotes);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnSave = findViewById(R.id.btnSave);
        txtSelectedDate = findViewById(R.id.txtSelectedDate);
        radioType = findViewById(R.id.radioType);
        radioLeisure = findViewById(R.id.radioLeisure);
        radioWork = findViewById(R.id.radioWork);
        radioFamily = findViewById(R.id.radioFamily);
        checkImportant = findViewById(R.id.checkImportant);
        switchVisa = findViewById(R.id.switchVisa);

        trips = TripStorage.loadTrips(this);

        if (getIntent() != null && getIntent().hasExtra("trip")) {
            editingTrip = (TripItem) getIntent().getSerializableExtra("trip");
            fillFields(editingTrip);
        }

        btnPickDate.setOnClickListener(v -> openDatePicker());

        btnSave.setOnClickListener(v -> saveTrip());
    }

    private void fillFields(TripItem item) {
        edtTitle.setText(item.getTitle());
        edtDestination.setText(item.getDestination());
        edtNotes.setText(item.getNotes());
        txtSelectedDate.setText(item.getDate());

        switch (item.getTripType()) {
            case "Work":
                radioWork.setChecked(true);
                break;
            case "Family":
                radioFamily.setChecked(true);
                break;
            default:
                radioLeisure.setChecked(true);
                break;
        }

        checkImportant.setChecked(item.isImportant());
        switchVisa.setChecked(item.isRequiresVisa());
    }

    private void openDatePicker() {
        final Calendar c = Calendar.getInstance();
        int y = c.get(Calendar.YEAR);
        int m = c.get(Calendar.MONTH);
        int d = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    String date = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                    txtSelectedDate.setText(date);
                },
                y, m, d);
        dialog.show();
    }

    private void saveTrip() {
        String title = edtTitle.getText().toString().trim();
        String dest = edtDestination.getText().toString().trim();
        String date = txtSelectedDate.getText().toString();
        String notes = edtNotes.getText().toString().trim();

        if (title.isEmpty() || dest.isEmpty() || date.equals("No date selected")) {
            Toast.makeText(this, "Please fill title, destination and date", Toast.LENGTH_SHORT).show();
            return;
        }

        String type;
        int checkedId = radioType.getCheckedRadioButtonId();
        if (checkedId == R.id.radioWork) type = "Work";
        else if (checkedId == R.id.radioFamily) type = "Family";
        else type = "Leisure";

        boolean important = checkImportant.isChecked();
        boolean visa = switchVisa.isChecked();

        if (editingTrip == null) {
            long id = System.currentTimeMillis();
            TripItem item = new TripItem(id, title, dest, date, type, visa, important, notes);
            trips.add(item);
        } else {
            for (int i = 0; i < trips.size(); i++) {
                if (trips.get(i).getId() == editingTrip.getId()) {
                    editingTrip.setTitle(title);
                    editingTrip.setDestination(dest);
                    editingTrip.setDate(date);
                    editingTrip.setTripType(type);
                    editingTrip.setImportant(important);
                    editingTrip.setRequiresVisa(visa);
                    editingTrip.setNotes(notes);
                    trips.set(i, editingTrip);
                    break;
                }
            }
        }

        TripStorage.saveTrips(this, trips);
        setResult(RESULT_OK);
        finish();
    }
}
