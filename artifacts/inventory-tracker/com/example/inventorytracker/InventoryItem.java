package com.example.inventorytracker;

public class InventoryItem {

    private int id;
    private String itemName;
    private int quantity;
    private String description;

    // Constructor used by RecyclerView dummy items (name + quantity only)
    public InventoryItem(String itemName, int quantity) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.description = "";
    }

    // FULL constructor used by DatabaseHelper.getAllItems()
    public InventoryItem(int id, String itemName, int quantity, String description) {
        this.id = id;
        this.itemName = itemName;
        this.quantity = quantity;
        this.description = description;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
