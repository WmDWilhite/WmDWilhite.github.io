
package com.example.inventorytracker;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class InventoryReportActivity extends AppCompatActivity {

    private DatabaseHelper db;

    private TextView totalItemsText;
    private TextView totalQuantityText;
    private TextView inStockText;
    private TextView outOfStockText;
    private TextView inventoryDetailsText;
    private TextView lowStockText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory_report);

        db = new DatabaseHelper(this);

        totalItemsText = findViewById(R.id.textTotalItems);
        totalQuantityText = findViewById(R.id.textTotalQuantity);
        inStockText = findViewById(R.id.textInStock);
        outOfStockText = findViewById(R.id.textOutOfStock);
        lowStockText = findViewById(R.id.textLowStock);
        inventoryDetailsText = findViewById(R.id.textInventoryDetails);

        loadInventoryReport();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (db != null && totalItemsText != null) {
            loadInventoryReport();
        }
    }

    private void loadInventoryReport() {

        int totalItems = db.getTotalItemCount();
        int totalQuantity = db.getTotalQuantity();
        int inStock = db.getInStockCount();
        int outOfStock = db.getOutOfStockCount();
        int lowStock = db.getLowStockCount();

        totalItemsText.setText("Total Inventory Records: " + totalItems);
        totalQuantityText.setText("Total Units in Inventory: " + totalQuantity);
        inStockText.setText("Items In Stock: " + inStock);
        outOfStockText.setText("Items Out of Stock: " + outOfStock);
        //display Low Stock count
        lowStockText.setText("Low Stock Items (3 or Fewer): " + lowStock);


        List<InventoryItem> inventoryItems = db.getInventoryReport();
        // Retrieve items with Low stock (3 or fewer)
        List<InventoryItem> lowStockItems = db.getLowStockItems();


        StringBuilder report = new StringBuilder();

        report.append("\nLOW STOCK ITEMS\n");
        report.append("------------------------------\n");

        if (lowStockItems.isEmpty()) {
            report.append("No low-stock items found.\n");
        } else {
            for (InventoryItem item : lowStockItems) {
                report.append("Item: ")
                        .append(item.getItemName())
                        .append("\nQuantity: ")
                        .append(item.getQuantity())
                        .append("\n------------------------------\n");
            }
        }

        report.append("\nALL INVENTORY ITEMS\n");
        report.append("------------------------------\n");

        if (inventoryItems.isEmpty()) {
            report.append("No inventory records found.");
        } else {

            for (InventoryItem item : inventoryItems) {

                report.append("Item: ")
                        .append(item.getItemName())
                        .append("\nQuantity: ")
                        .append(item.getQuantity())
                        .append("\nDescription: ")
                        .append(item.getDescription())
                        .append("\n------------------------------\n");
            }
        }

        inventoryDetailsText.setText(report.toString());
    }
}
