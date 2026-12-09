package com.example.inventorytracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toast.makeText(this, "MainActivity started", Toast.LENGTH_LONG).show();


        // Connect XML fields
        EditText usernameInput = findViewById(R.id.editTextText);
        EditText passwordInput = findViewById(R.id.editTextText2);
        Button loginButton = findViewById(R.id.button);
        Button createAccountButton = findViewById(R.id.button2);

        // Connect to database
        DatabaseHelper db = new DatabaseHelper(this);

        // LOGIN BUTTON
        loginButton.setOnClickListener(v -> {
            String username = usernameInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (db.checkUser(username, password)) {
                // Login success → go to inventory list
                Intent intent = new Intent(MainActivity.this, InventoryListActivity.class);
                startActivity(intent);
            } else {
                // Login failed
                Toast.makeText(MainActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });

        // CREATE ACCOUNT BUTTON
        createAccountButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CreateAccountActivity.class);
            startActivity(intent);
        });
    }
}
