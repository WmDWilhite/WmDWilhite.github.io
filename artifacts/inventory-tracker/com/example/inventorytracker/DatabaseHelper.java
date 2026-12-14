
package com.example.inventorytracker;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String TAG = "DatabaseHelper";

    private static final String DATABASE_NAME = "InventoryTracker.db";
    private static final int DATABASE_VERSION = 1;

    // Table names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_INVENTORY = "inventory";

    // Column names
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_ITEM_NAME = "itemName";
    private static final String COLUMN_QUANTITY = "quantity";
    private static final String COLUMN_DESCRIPTION = "description";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // ------------------------------------------------
    // DATABASE CREATION AND UPGRADING
    // ------------------------------------------------

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_USERS_TABLE =
                "CREATE TABLE " + TABLE_USERS + " (" +
                        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_USERNAME + " TEXT, " +
                        COLUMN_PASSWORD + " TEXT)";

        String CREATE_INVENTORY_TABLE =
                "CREATE TABLE " + TABLE_INVENTORY + " (" +
                        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_ITEM_NAME + " TEXT, " +
                        COLUMN_QUANTITY + " INTEGER, " +
                        COLUMN_DESCRIPTION + " TEXT)";

        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_INVENTORY_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        // Future database changes should use explicit migration
        // statements so existing inventory and account records
        // are preserved.

        Log.i(TAG, "Database upgrade requested: "
                + oldVersion + " to " + newVersion);
    }

    // ------------------------------------------------
    // INPUT VALIDATION
    // ------------------------------------------------
    
    private boolean isValidUsername(String username) {
        return username != null && !username.trim().isEmpty();
    }

    private boolean isValidPassword(String password) {
        return password != null && !password.trim().isEmpty();
    }
    // Validate inventory information before database operations.
    // Require an item name and prevent negative inventory quantities.
    private boolean isValidItem(String itemName, int quantity) {
        return itemName != null
                && !itemName.trim().isEmpty()
                && quantity >= 0;
    }

    // ------------------------------------------------
    // USER FUNCTIONS
    // ------------------------------------------------

    public boolean insertUser(String username, String password) {

        if (!isValidUsername(username) || !isValidPassword(password)) {
            Log.w(TAG, "Invalid user information supplied.");
            return false;
        }

        try {
            SQLiteDatabase db = this.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put(COLUMN_USERNAME, username.trim());
            values.put(COLUMN_PASSWORD, password);

            long result = db.insert(TABLE_USERS, null, values);

            return result != -1;

        } catch (SQLiteException e) {
            Log.e(TAG, "Error inserting user.", e);
            return false;
        }
    }

    public boolean checkUser(String username, String password) {

        if (!isValidUsername(username) || !isValidPassword(password)) {
            return false;
        }

        try {
            SQLiteDatabase db = this.getReadableDatabase();

            String selection = COLUMN_USERNAME + "=? AND "
                    + COLUMN_PASSWORD + "=?";

            String[] selectionArgs = {
                    username.trim(),
                    password
            };

            try (Cursor cursor = db.query(
                    TABLE_USERS,
                    new String[]{COLUMN_ID},
                    selection,
                    selectionArgs,
                    null,
                    null,
                    null)) {

                return cursor.moveToFirst();
            }

        } catch (SQLiteException e) {
            Log.e(TAG, "Error checking user credentials.", e);
            return false;
        }
    }

    // ------------------------------------------------
    // INVENTORY FUNCTIONS
    // ------------------------------------------------

    public boolean insertItem(String itemName, int quantity, String description) {

        if (!isValidItem(itemName, quantity)) {
            Log.w(TAG, "Invalid inventory information supplied.");
            return false;
        }

        try {
            SQLiteDatabase db = this.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put(COLUMN_ITEM_NAME, itemName.trim());
            values.put(COLUMN_QUANTITY, quantity);
            values.put(COLUMN_DESCRIPTION,
                    description == null ? "" : description.trim());

            long result = db.insert(TABLE_INVENTORY, null, values);

            return result != -1;

        } catch (SQLiteException e) {
            Log.e(TAG, "Error inserting inventory item.", e);
            return false;
        }
    }

    public boolean updateItem(int id, String itemName,
                              int quantity, String description) {

        if (id <= 0 || !isValidItem(itemName, quantity)) {
            Log.w(TAG, "Invalid inventory update information.");
            return false;
        }

        try {
            SQLiteDatabase db = this.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put(COLUMN_ITEM_NAME, itemName.trim());
            values.put(COLUMN_QUANTITY, quantity);
            values.put(COLUMN_DESCRIPTION,
                    description == null ? "" : description.trim());

            int result = db.update(
                    TABLE_INVENTORY,
                    values,
                    COLUMN_ID + "=?",
                    new String[]{String.valueOf(id)}
            );

            return result > 0;

        } catch (SQLiteException e) {
            Log.e(TAG, "Error updating inventory item.", e);
            return false;
        }
    }

    public boolean deleteItem(int id) {

        if (id <= 0) {
            Log.w(TAG, "Invalid inventory item ID.");
            return false;
        }

        try {
            SQLiteDatabase db = this.getWritableDatabase();

            int result = db.delete(
                    TABLE_INVENTORY,
                    COLUMN_ID + "=?",
                    new String[]{String.valueOf(id)}
            );

            return result > 0;

        } catch (SQLiteException e) {
            Log.e(TAG, "Error deleting inventory item.", e);
            return false;
        }
    }


    // ------------------------------------------------
    // INVENTORY SEARCH AND FILTERING
    // ------------------------------------------------
    // Search inventory records by item name or description.
    // Combine search criteria with the selected stock status filter.
    public List<InventoryItem> getFilteredItems(
            String searchText, String stockFilter) {

        StringBuilder selection = new StringBuilder();
        List<String> selectionArgs = new ArrayList<>();

        // Search item names and descriptions
        if (searchText != null && !searchText.trim().isEmpty()) {

            selection.append("(")
                    .append(COLUMN_ITEM_NAME)
                    .append(" LIKE ? OR ")
                    .append(COLUMN_DESCRIPTION)
                    .append(" LIKE ?)");

            String searchValue = "%" + searchText.trim() + "%";

            selectionArgs.add(searchValue);
            selectionArgs.add(searchValue);
        }

        // Apply inventory quantity filter
        if ("In Stock".equals(stockFilter)) {

            if (selection.length() > 0) {
                selection.append(" AND ");
            }

            selection.append(COLUMN_QUANTITY).append(" > 0");

        } else if ("Out of Stock".equals(stockFilter)) {

            if (selection.length() > 0) {
                selection.append(" AND ");
            }

            selection.append(COLUMN_QUANTITY).append(" = 0");
        }

        String finalSelection = selection.length() == 0
                ? null : selection.toString();

        String[] finalArgs = selectionArgs.isEmpty()
                ? null : selectionArgs.toArray(new String[0]);

        return queryInventory(finalSelection, finalArgs);
    }

    // Reusable method for retrieving inventory records
    private List<InventoryItem> queryInventory(
            String selection, String[] selectionArgs) {

        List<InventoryItem> itemList = new ArrayList<>();

        try {
            SQLiteDatabase db = this.getReadableDatabase();

            String[] columns = {
                    COLUMN_ID,
                    COLUMN_ITEM_NAME,
                    COLUMN_QUANTITY,
                    COLUMN_DESCRIPTION
            };

            try (Cursor cursor = db.query(
                    TABLE_INVENTORY,
                    columns,
                    selection,
                    selectionArgs,
                    null,
                    null,
                    COLUMN_ITEM_NAME + " COLLATE NOCASE ASC")) {

                while (cursor.moveToNext()) {

                    int id = cursor.getInt(
                            cursor.getColumnIndexOrThrow(COLUMN_ID));

                    String name = cursor.getString(
                            cursor.getColumnIndexOrThrow(COLUMN_ITEM_NAME));

                    int quantity = cursor.getInt(
                            cursor.getColumnIndexOrThrow(COLUMN_QUANTITY));

                    String description = cursor.getString(
                            cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));

                    itemList.add(new InventoryItem(
                            id, name, quantity, description));
                }
            }

        } catch (SQLiteException e) {
            Log.e(TAG, "Error querying inventory.", e);
        }

        return itemList;
    }

    // Retrieve all inventory items
    public List<InventoryItem> getAllItems() {
        return getFilteredItems("", "All Items");
    }

    // ------------------------------------------------
    // INVENTORY REPORTING AND STATISTICS
    // ------------------------------------------------

    // Get the total number of inventory records
    public int getTotalItemCount() {
        return getInventoryCount(null);
    }

    // Get the number of inventory records currently in stock
    public int getInStockCount() {
        return getInventoryCount(COLUMN_QUANTITY + " > 0");
    }

    // Get the number of inventory records that are out of stock
    public int getOutOfStockCount() {
        return getInventoryCount(COLUMN_QUANTITY + " = 0");
    }
    // Count inventory records with quantities between 1 and 3.
    // These records are considered low stock for reporting.
    public int getLowStockCount() {
        return getInventoryCount(
                COLUMN_QUANTITY + " > 0 AND " +
                        COLUMN_QUANTITY + " <= 3"
        );
    }

    // Shared method for counting inventory records
    private int getInventoryCount(String selection) {
        try {
            SQLiteDatabase db = this.getReadableDatabase();

            try (Cursor cursor = db.query(
                    TABLE_INVENTORY,
                    new String[]{"COUNT(*)"},
                    selection,
                    null,
                    null,
                    null,
                    null
            )) {
                if (cursor.moveToFirst()) {
                    return cursor.getInt(0);
                }
            }

        } catch (SQLiteException e) {
            Log.e(TAG, "Error counting inventory records.", e);
        }

        return 0;
    }

    // Get the combined quantity of all inventory
    public int getTotalQuantity() {
        try {
            SQLiteDatabase db = this.getReadableDatabase();

            try (Cursor cursor = db.rawQuery(
                    "SELECT COALESCE(SUM(" + COLUMN_QUANTITY +
                            "), 0) FROM " + TABLE_INVENTORY,
                    null
            )) {
                if (cursor.moveToFirst()) {
                    return cursor.getInt(0);
                }
            }

        } catch (SQLiteException e) {
            Log.e(TAG, "Error calculating total inventory quantity.", e);
        }

        return 0;
    }

    // Retrieve all inventory records for the report
    public List<InventoryItem> getInventoryReport() {
        return getAllItems();
    }

    // Retrieve inventory items with quantities between 1 and 3.
    // These records are displayed in the inventory low-stock alert.
    public List<InventoryItem> getLowStockItems() {
        return queryInventory(
                COLUMN_QUANTITY + " > 0 AND " +
                COLUMN_QUANTITY + " <= 3",
                null
        );
    }

}
