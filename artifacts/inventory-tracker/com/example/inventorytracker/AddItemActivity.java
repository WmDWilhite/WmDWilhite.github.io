package com.example.inventorytracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddItemActivity extends AppCompatActivity {

    private EditText itemNameInput, quantityInput, descriptionInput;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        // Database
        db = new DatabaseHelper(this);

        // Match EXACT XML IDs
        itemNameInput = findViewById(R.id.editTextText7);
        quantityInput = findViewById(R.id.editTextText8);
        descriptionInput = findViewById(R.id.editTextText9);

        Button saveItemButton = findViewById(R.id.button7);
        Button cancelButton = findViewById(R.id.button8);
        Button smsButton = findViewById(R.id.smsButton);

        // SAVE ITEM
        saveItemButton.setOnClickListener(v -> {

            String name = itemNameInput.getText().toString().trim();
            String quantityStr = quantityInput.getText().toString().trim();
            String description = descriptionInput.getText().toString().trim();

            if (name.isEmpty() || quantityStr.isEmpty()) {
                Toast.makeText(AddItemActivity.this, "Please fill out all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int quantity = Integer.parseInt(quantityStr);

            boolean success = db.insertItem(name, quantity, description);

            if (success) {
                Toast.makeText(AddItemActivity.this, "Item added!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(AddItemActivity.this, "Error adding item", Toast.LENGTH_SHORT).show();
            }

            // Return to inventory list
            Intent intent = new Intent(AddItemActivity.this, InventoryListActivity.class);
            startActivity(intent);
            finish();
        });

        // CANCEL
        cancelButton.setOnClickListener(v -> {
            Intent intent = new Intent(AddItemActivity.this, InventoryListActivity.class);
            startActivity(intent);
            finish();
        });

        // SMS SETTINGS
        smsButton.setOnClickListener(v -> {
            Intent intent = new Intent(AddItemActivity.this, SmsActivity.class);
            startActivity(intent);
        });
    }
}
