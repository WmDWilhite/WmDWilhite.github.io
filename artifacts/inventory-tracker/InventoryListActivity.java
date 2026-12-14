package com.example.inventorytracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class InventoryListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private InventoryAdapter adapter;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory_list);

        // Database
        db = new DatabaseHelper(this);

        // Navigation buttons
        Button addItemButton = findViewById(R.id.button5);
        Button logoutButton = findViewById(R.id.button6);

        addItemButton.setOnClickListener(v -> {
            Intent intent = new Intent(InventoryListActivity.this, AddItemActivity.class);
            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(InventoryListActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // RecyclerView setup
        recyclerView = findViewById(R.id.recyclerViewInventory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Load items from DB
        loadInventoryItems();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadInventoryItems();  // Refresh list when returning from AddItemActivity
    }

    private void loadInventoryItems() {
        List<InventoryItem> itemList = db.getAllItems();
        adapter = new InventoryAdapter(itemList,this);
        recyclerView.setAdapter(adapter);
    }
}
