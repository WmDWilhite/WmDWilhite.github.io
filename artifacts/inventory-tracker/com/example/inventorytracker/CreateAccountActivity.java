package com.example.inventorytracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateAccountActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);

        // Match your XML IDs
        EditText usernameInput = findViewById(R.id.editTextText3);
        EditText passwordInput = findViewById(R.id.editTextText4);
        EditText confirmPasswordInput = findViewById(R.id.editTextText5);

        Button createAccountButton = findViewById(R.id.button3);
        Button cancelButton = findViewById(R.id.button4);

        // Database helper
        DatabaseHelper db = new DatabaseHelper(this);

        // CREATE ACCOUNT BUTTON LOGIC
        createAccountButton.setOnClickListener(v -> {
            String username = usernameInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();
            String confirmPassword = confirmPasswordInput.getText().toString().trim();

            // Validate fields
            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(CreateAccountActivity.this, "Please fill out all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(CreateAccountActivity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // Insert user into database
            boolean success = db.insertUser(username, password);

            if (success) {
                Toast.makeText(CreateAccountActivity.this, "Account created!", Toast.LENGTH_SHORT).show();

                // Return to login screen
                Intent intent = new Intent(CreateAccountActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(CreateAccountActivity.this, "Error creating account", Toast.LENGTH_SHORT).show();
            }
        });

        // CANCEL BUTTON LOGIC
        cancelButton.setOnClickListener(v -> {
            Intent intent = new Intent(CreateAccountActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
