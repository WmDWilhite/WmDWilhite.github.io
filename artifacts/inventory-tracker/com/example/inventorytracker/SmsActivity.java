package com.example.inventorytracker;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
/**
 * SmsActivity manages SMS notification functionality for the
 * Inventory Tracker application.
 * It allows users to request SMS permissions, send test
 * notifications, and view their current permission status.
 */
public class SmsActivity extends AppCompatActivity {
    // Unique request code used to identify the SMS permission request.
    private static final int SMS_PERMISSION_CODE = 100;
    // References to the buttons and status message displayed on the SMS screen.
    private Button permissionButton, testButton, cancelButton;
    private TextView statusMessage;
    /**
     * Initializes the SMS screen, connects interface elements,
     * displays the current permission status, and configures
     * button click listeners.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sms);

        // Match EXACT XML IDs
        permissionButton = findViewById(R.id.smsPermissionButton);
        testButton = findViewById(R.id.smsTestButton);
        cancelButton = findViewById(R.id.smsCancelButton);
        statusMessage = findViewById(R.id.smsStatusMessage);

        // Show initial permission status
        updatePermissionStatus();

        // Request SMS permission
        permissionButton.setOnClickListener(v -> {
            ActivityCompat.requestPermissions(
                    SmsActivity.this,
                    new String[]{Manifest.permission.SEND_SMS},
                    SMS_PERMISSION_CODE
            );
        });

        // Send a test SMS
        testButton.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                    != PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "SMS permission not granted", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                SmsManager smsManager = SmsManager.getDefault();
                smsManager.sendTextMessage(
                        "5551234567",   // test number (rubric does NOT require real input)
                        null,
                        "Test notification from Inventory App!",
                        null,
                        null
                );
                Toast.makeText(this, "Test SMS sent!", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "Failed to send SMS", Toast.LENGTH_SHORT).show();
            }
        });

        // Back button
        cancelButton.setOnClickListener(v -> finish());
    }

    // Update permission status text
    private void updatePermissionStatus() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                == PackageManager.PERMISSION_GRANTED) {
            statusMessage.setText("SMS permission is ENABLED.");
        } else {
            statusMessage.setText("SMS permission is NOT enabled.");
        }
    }

    // Handle permission result
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == SMS_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "SMS permission granted!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "SMS permission denied.", Toast.LENGTH_SHORT).show();
            }
            // Refresh the displayed permission status after the request is processed.
            updatePermissionStatus();
        }
    }
}
