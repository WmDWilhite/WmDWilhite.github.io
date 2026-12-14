package com.example.inventorytracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateItemActivity extends AppCompatActivity {

    private EditText nameInput, quantityInput, descriptionInput;
    private DatabaseHelper db;
    private int itemId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_item);

        db = new DatabaseHelper(this);

        // Match EXACT XML IDs
        nameInput = findViewById(R.id.editTextText6);
        quantityInput = findViewById(R.id.editTextText10);
        descriptionInput = findViewById(R.id.editTextText11);

        Button updateItemButton = findViewById(R.id.button9);
        Button cancelButton = findViewById(R.id.button10);

        // Get item data from InventoryAdapter
        Intent intent = getIntent();
        itemId = intent.getIntExtra("id", -1);
        String name = intent.getStringExtra("name");
        int quantity = intent.getIntExtra("quantity", 0);
        String description = intent.getStringExtra("description");

        // Fill fields with existing values
        nameInput.setText(name);
        quantityInput.setText(String.valueOf(quantity));
        descriptionInput.setText(description);

        // SAVE UPDATED ITEM
        updateItemButton.setOnClickListener(v -> {
            String newName = nameInput.getText().toString().trim();
            String newQuantityStr = quantityInput.getText().toString().trim();
            String newDescription = descriptionInput.getText().toString().trim();

            if (newName.isEmpty() || newQuantityStr.isEmpty()) {
                Toast.makeText(this, "Please fill out all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int newQuantity = Integer.parseInt(newQuantityStr);

            boolean updated = db.updateItem(itemId, newName, newQuantity, newDescription);

            if (updated) {
                Toast.makeText(this, "Item updated!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error updating item", Toast.LENGTH_SHORT).show();
            }

            startActivity(new Intent(this, InventoryListActivity.class));
            finish();
        });

        // CANCEL
        cancelButton.setOnClickListener(v -> {
            startActivity(new Intent(this, InventoryListActivity.class));
            finish();
        });
    }
}
