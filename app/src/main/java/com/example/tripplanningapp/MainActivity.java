package com.example.tripplanningapp;


import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_SEARCH_TEXT = "search_text";

    private RecyclerView recyclerView;
    private EditText edtSearch;
    private FloatingActionButton fabAdd;

    private ArrayList<TripItem> allTrips = new ArrayList<>();
    private TripAdapter adapter;

    private final ActivityResultLauncher<Intent> addEditLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        // always reload from storage after add/edit
                        allTrips = TripStorage.loadTrips(MainActivity.this);
                        applyFilter(edtSearch.getText().toString());
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerTrips);
        edtSearch = findViewById(R.id.edtSearch);
        fabAdd = findViewById(R.id.fabAdd);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        allTrips = TripStorage.loadTrips(this);
        adapter = new TripAdapter(allTrips, new TripAdapter.OnTripClickListener() {
            @Override
            public void onTripClick(TripItem item) {
                Intent i = new Intent(MainActivity.this, TripDetailsActivity.class);
                i.putExtra("trip", item);
                startActivity(i);
            }

            @Override
            public void onTripLongClick(TripItem item) {
                Intent i = new Intent(MainActivity.this, AddEditTripActivity.class);
                i.putExtra("trip", item);
                addEditLauncher.launch(i);
            }
        });
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddEditTripActivity.class);
            addEditLauncher.launch(i);
        });

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilter(s.toString());
            }
        });

        if (savedInstanceState != null) {
            String txt = savedInstanceState.getString(KEY_SEARCH_TEXT, "");
            edtSearch.setText(txt);
            applyFilter(txt);
        }
    }

    private void applyFilter(String text) {
        text = text.toLowerCase();
        ArrayList<TripItem> filtered = new ArrayList<>();
        for (TripItem item : allTrips) {
            if (item.getTitle().toLowerCase().contains(text)
                    || item.getDestination().toLowerCase().contains(text)) {
                filtered.add(item);
            }
        }
        adapter.updateList(filtered);
    }

    @Override
    protected void onSaveInstanceState(@Nullable Bundle outState) {
        super.onSaveInstanceState(outState);
        if (outState != null) {
            outState.putString(KEY_SEARCH_TEXT, edtSearch.getText().toString());
        }
    }
}
