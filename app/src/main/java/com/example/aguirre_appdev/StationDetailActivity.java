package com.example.aguirre_appdev;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import com.example.aguirre_appdev.databinding.ActivityStationDetailBinding;

public class StationDetailActivity extends AppCompatActivity {

    public static final String EXTRA_STATION = "extra_station";
    public static final String EXTRA_STATUS = "extra_status";
    public static final String EXTRA_NOTE = "extra_note";

    private ActivityStationDetailBinding binding;
    private String stationName;

    private final String[] statuses = {
            "Operational",
            "Issue Logged",
            "Under Maintenance"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityStationDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        stationName = getIntent().getStringExtra(EXTRA_STATION);

        if (stationName == null) {
            stationName = "Unknown Station";
        }

        binding.tvDetailTitle.setText("Inspecting " + stationName);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statuses
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        binding.spStatus.setAdapter(adapter);

        binding.btnSaveInspection.setOnClickListener(v -> saveInspection());
    }

    private void saveInspection() {
        String selectedStatus =
                binding.spStatus.getSelectedItem().toString();

        String issueNote =
                binding.etIssueNote.getText().toString().trim();

        Intent resultIntent = new Intent();
        resultIntent.putExtra(EXTRA_STATION, stationName);
        resultIntent.putExtra(EXTRA_STATUS, selectedStatus);
        resultIntent.putExtra(EXTRA_NOTE, issueNote);

        setResult(RESULT_OK, resultIntent);
        finish();
    }
}