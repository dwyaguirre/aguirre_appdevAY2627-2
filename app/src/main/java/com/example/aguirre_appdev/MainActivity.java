package com.example.aguirre_appdev;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.aguirre_appdev.databinding.ActivityMainBinding;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LabCheckLifecycle";
    private static final String KEY_LOG = "key_lifecycle_log";
    private static final String LAB_ROOM = "CompLab 1";

    private ActivityMainBinding binding;
    private final StringBuilder traceBuilder = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.tvAppInfo.setText(
                "Application ID: " + getPackageName()
                        + "\nLab Room: " + LAB_ROOM
        );

        if (savedInstanceState != null) {
            traceBuilder.append(
                    savedInstanceState.getString(KEY_LOG, "")
            );
        }

        recordEvent("onCreate");

        binding.btnSimulateTick.setOnClickListener(v ->
                recordEvent("Manual check-in probe (pkg="
                        + getPackageName() + ")")
        );

        binding.btnClearLog.setOnClickListener(v -> {
            traceBuilder.setLength(0);
            binding.tvLifecycleLog.setText("Lifecycle trace cleared.");
            Log.d(TAG, "Lifecycle log cleared");
        });
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        recordEvent("onRestart");
    }

    @Override
    protected void onStart() {
        super.onStart();
        recordEvent("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        recordEvent("onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        recordEvent("onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        recordEvent("onStop");
    }

    @Override
    protected void onDestroy() {
        recordEvent("onDestroy");
        super.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putString(KEY_LOG, traceBuilder.toString());
        super.onSaveInstanceState(outState);
    }

    private void recordEvent(String eventName) {
        String timestamp = new SimpleDateFormat(
                "HH:mm:ss",
                Locale.getDefault()
        ).format(new Date());

        String line = "[" + timestamp + "] " + eventName;

        traceBuilder.append(line).append("\n");

        Log.d(TAG, line);

        if (binding != null) {
            binding.tvLifecycleLog.setText(traceBuilder.toString());
        }
    }
}