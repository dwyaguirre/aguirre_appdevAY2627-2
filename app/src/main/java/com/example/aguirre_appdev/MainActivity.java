package com.example.aguirre_appdev;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.aguirre_appdev.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private final String[] stations = {
            "PC-07",
            "PC-08",
            "PC-09"
    };

    private final HashMap<String, String> stationStatuses = new HashMap<>();
    private final HashMap<String, String> stationNotes = new HashMap<>();

    private ActivityResultLauncher<Intent> inspectionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initial station information
        for (String station : stations) {
            stationStatuses.put(station, "Awaiting inspection");
            stationNotes.put(station, "No inspection report available.");
        }

        // Restore saved station information after Activity recreation
        if (savedInstanceState != null) {
            for (String station : stations) {
                stationStatuses.put(
                        station,
                        savedInstanceState.getString(station + "_status",
                                "Awaiting inspection")
                );

                stationNotes.put(
                        station,
                        savedInstanceState.getString(station + "_note",
                                "No inspection report available.")
                );
            }
        }

        // Station selector
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                stations
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        binding.spStation.setAdapter(adapter);

        // Receive inspection results from StationDetailActivity
        inspectionLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK
                            && result.getData() != null) {

                        Intent data = result.getData();

                        String station = data.getStringExtra(
                                StationDetailActivity.EXTRA_STATION
                        );

                        String status = data.getStringExtra(
                                StationDetailActivity.EXTRA_STATUS
                        );

                        String note = data.getStringExtra(
                                StationDetailActivity.EXTRA_NOTE
                        );

                        if (station != null && status != null) {
                            stationStatuses.put(station, status);
                            stationNotes.put(
                                    station,
                                    note == null || note.isEmpty()
                                            ? "No additional notes."
                                            : note
                            );

                            updateStationDisplay();
                            Toast.makeText(
                                    this,
                                    "Inspection saved for " + station,
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
        );

        // Update display when selecting another station
        binding.spStation.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id) {
                        updateStationDisplay();
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {
                    }
                }
        );

        // Inspect selected station: EXPLICIT INTENT
        binding.btnInspect.setOnClickListener(v -> {
            String selectedStation =
                    binding.spStation.getSelectedItem().toString();

            Intent intent = new Intent(
                    MainActivity.this,
                    StationDetailActivity.class
            );

            intent.putExtra(
                    StationDetailActivity.EXTRA_STATION,
                    selectedStation
            );

            inspectionLauncher.launch(intent);
        });

        // Share status: IMPLICIT INTENT
        binding.btnShareStatus.setOnClickListener(v -> shareStationStatus());

        // Maintenance support: IMPLICIT INTENT
        binding.btnMaintenance.setOnClickListener(v -> openMaintenanceSupport());

        updateStationDisplay();
    }

    private void updateStationDisplay() {
        String station = binding.spStation.getSelectedItem() == null
                ? stations[0]
                : binding.spStation.getSelectedItem().toString();

        binding.tvStationStatus.setText(
                station + " — " + stationStatuses.get(station)
        );

        binding.tvStationNote.setText(stationNotes.get(station));
    }

    private void shareStationStatus() {
        String station = binding.spStation.getSelectedItem().toString();

        String report = "LabCheck Station Inspection\n"
                + "Station: " + station + "\n"
                + "Status: " + stationStatuses.get(station) + "\n"
                + "Notes: " + stationNotes.get(station);

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, report);

        startActivity(Intent.createChooser(
                shareIntent,
                "Share Station Status"
        ));
    }

    private void openMaintenanceSupport() {
        // Opens the device dialer without inventing a contact number.
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);

        try {
            startActivity(dialIntent);
        } catch (android.content.ActivityNotFoundException e) {
            Toast.makeText(
                    this,
                    "No dialer application is available.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        for (String station : stations) {
            outState.putString(
                    station + "_status",
                    stationStatuses.get(station)
            );

            outState.putString(
                    station + "_note",
                    stationNotes.get(station)
            );
        }

        super.onSaveInstanceState(outState);
    }
}