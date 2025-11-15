package com.example.function;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {

    Button btnWifi, btnBluetooth, btnLocation;


    @SuppressLint("ObsoleteSdkInt")
    @RequiresApi(api = Build.VERSION_CODES.Q)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnWifi = findViewById(R.id.btnWifi);
        btnBluetooth = findViewById(R.id.btnBluetooth);
        btnLocation = findViewById(R.id.btnLocation);

        // Wi-Fi Button Click
        btnWifi.setOnClickListener(v -> {
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
            if (wifiManager.isWifiEnabled()) {
                Toast.makeText(this, "Wi-Fi is already ON", Toast.LENGTH_SHORT).show();
            } else {
                showEnableDialog("Wi-Fi", Settings.ACTION_WIFI_SETTINGS);
            }
        });

        // Bluetooth Button Click
        btnBluetooth.setOnClickListener(v -> {
            BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
            if (bluetoothAdapter != null && bluetoothAdapter.isEnabled()) {
                Toast.makeText(this, "Bluetooth is already ON", Toast.LENGTH_SHORT).show();
            } else {
                showEnableDialog("Bluetooth", Settings.ACTION_BLUETOOTH_SETTINGS);
            }
        });

        // Location Button Click
        btnLocation.setOnClickListener(v -> {
            LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
            boolean gpsEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);

            if (gpsEnabled) {
                Toast.makeText(this, "Location is already ON", Toast.LENGTH_SHORT).show();
            } else {
                showEnableDialog("Location", Settings.ACTION_LOCATION_SOURCE_SETTINGS);
            }
        });

    }

    // Method to show dialog and open settings
    private void showEnableDialog(String featureName, String settingsAction) {
        new AlertDialog.Builder(this)
                .setTitle(featureName + " is OFF")
                .setMessage("Do you want to turn ON " + featureName + "?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    Intent intent = new Intent(settingsAction);
                    startActivity(intent);
                })
                .setNegativeButton("No", null)
                .show();

    }
}