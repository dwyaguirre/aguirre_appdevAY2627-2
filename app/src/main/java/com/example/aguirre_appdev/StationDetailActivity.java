package com.example.aguirre_appdev;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import com.example.aguirre_appdev.databinding.ActivityStationDetailBinding;

public class StationDetailActivity extends AppCompatActivity {

    public static final String EXTRA_STATION_ID = "extra_station_id";
    public static final String EXTRA_STATION_CODE = "extra_station_code";
    public static final String EXTRA_LAB_ROOM = "extra_lab_room";
    public static final String EXTRA_STATUS = "extra_status";
    public static final String EXTRA_ISSUE_NOTE = "extra_issue_note";

    private ActivityStationDetailBinding binding;

    private String stationId;
    private String stationCode;
    private String labRoom;
    private String currentStatus;

    private final String[] statuses = {
            "Ready",
            "Needs Check",
            "Issue Logged"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityStationDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent incoming = getIntent();

        stationId = incoming.getStringExtra(EXTRA_STATION_ID);
        stationCode = incoming.getStringExtra(EXTRA_STATION_CODE);
        labRoom = incoming.getStringExtra(EXTRA_LAB_ROOM);
        currentStatus = incoming.getStringExtra(EXTRA_STATUS);

        if (stationCode == null) {
            stationCode = "Unknown Station";
        }

        if (labRoom == null) {
            labRoom = "";
        }

        if (currentStatus == null) {
            currentStatus = "Ready";
        }

        binding.tvDetailTitle.setText(
                "Inspecting " + stationCode + " · " + labRoom
        );

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statuses
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        binding.spStatus.setAdapter(adapter);

        for (int i = 0; i < statuses.length; i++) {
            if (statuses[i].equals(currentStatus)) {
                binding.spStatus.setSelection(i);
                break;
            }
        }

        String existingNote = incoming.getStringExtra(EXTRA_ISSUE_NOTE);

        if (existingNote != null) {
            binding.etIssueNote.setText(existingNote);
        }

        binding.btnSaveInspection.setOnClickListener(v -> saveInspection());
    }

    private void saveInspection() {

        String selectedStatus =
                binding.spStatus.getSelectedItem().toString();

        String issueNote =
                binding.etIssueNote.getText().toString().trim();

        Intent resultIntent = new Intent();

        resultIntent.putExtra(EXTRA_STATION_ID, stationId);
        resultIntent.putExtra(EXTRA_STATION_CODE, stationCode);
        resultIntent.putExtra(EXTRA_LAB_ROOM, labRoom);
        resultIntent.putExtra(EXTRA_STATUS, selectedStatus);
        resultIntent.putExtra(EXTRA_ISSUE_NOTE, issueNote);

        setResult(RESULT_OK, resultIntent);
        finish();
    }
}