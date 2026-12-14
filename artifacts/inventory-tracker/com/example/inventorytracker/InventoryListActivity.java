
package com.example.inventorytracker;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class InventoryListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private InventoryAdapter adapter;
    private DatabaseHelper db;

    private EditText searchInput;
    private Spinner filterSpinner;

    private TextView lowStockAlert;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory_list);

        // Initialize database
        db = new DatabaseHelper(this);

        // Initialize interface components
        recyclerView = findViewById(R.id.recyclerViewInventory);
        searchInput = findViewById(R.id.editTextSearchInventory);
        filterSpinner = findViewById(R.id.spinnerInventoryFilter);
        lowStockAlert = findViewById(R.id.textLowStockAlert);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Configure stock status filters to display all items,
        // items currently in stock, or items that are out of stock.
        String[] filterOptions = {
                "All Items",
                "In Stock",
                "Out of Stock"
        };

        ArrayAdapter<String> filterAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                filterOptions
        );

        filterAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        filterSpinner.setAdapter(filterAdapter);

        // Add Item button
        Button addItemButton = findViewById(R.id.button5);

        addItemButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    InventoryListActivity.this,
                    AddItemActivity.class
            );

            startActivity(intent);
        });

        // Open the inventory report screen to display inventory summaries.
        Button reportButton = findViewById(R.id.buttonInventoryReport);

        reportButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    InventoryListActivity.this,
                    InventoryReportActivity.class
            );
            startActivity(intent);
        });

        // Logout button
        Button logoutButton = findViewById(R.id.button6);


        logoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    InventoryListActivity.this,
                    MainActivity.class
            );

            startActivity(intent);
            finish();
        });

        // Monitor changes to the search field and automatically
        // refresh the inventory list as the user types
        searchInput.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                applyFilters();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Apply the selected stock filter whenever the user
        // changes the inventory status selection.
        filterSpinner.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id) {

                        applyFilters();
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {
                    }
                }
        );

        // Load initial inventory
        loadInventoryItems();
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Refresh inventory when returning to this screen
        loadInventoryItems();
    }

    // Load all inventory records using current filters
    private void loadInventoryItems() {
        applyFilters();
        updateLowStockAlert();
    }

    // Retrieve low-stock inventory records from the database.
    // Display an alert listing item names and remaining quantities.

    private void updateLowStockAlert() {

        List<InventoryItem> lowStockItems = db.getLowStockItems();

        StringBuilder alert = new StringBuilder();

        if (lowStockItems.isEmpty()) {

            alert.append("All inventory items have sufficient stock!");

        } else {

            alert.append("LOW STOCK ALERT\n");

            for (InventoryItem item : lowStockItems) {

                alert.append("\n")
                        .append(item.getItemName())
                        .append(" - ")
                        .append(item.getQuantity())
                        .append(" remaining");
            }
        }

        lowStockAlert.setText(alert.toString());
    }


    // Apply the search text and selected stock status filter.
    // Refresh the RecyclerView with matching inventory records.
    private void applyFilters() {

        if (db == null || recyclerView == null) {
            return;
        }

        String searchText = searchInput.getText().toString();

        String stockFilter = filterSpinner.getSelectedItem() == null
                ? "All Items"
                : filterSpinner.getSelectedItem().toString();

        List<InventoryItem> itemList = db.getFilteredItems(
                searchText,
                stockFilter
        );

        if (adapter == null) {
            adapter = new InventoryAdapter(itemList, this);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateItems(itemList);
        }
    }
}
