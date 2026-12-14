package com.example.inventorytracker;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class InventoryAdapter extends RecyclerView.Adapter<InventoryAdapter.InventoryViewHolder> {

    private List<InventoryItem> itemList;
    private DatabaseHelper db;
    private Context context;

    public InventoryAdapter(List<InventoryItem> itemList, Context context) {
        this.itemList = itemList;
        this.context = context;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public InventoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.inventory_item_row, parent, false);
        return new InventoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InventoryViewHolder holder, int position) {
        InventoryItem item = itemList.get(position);

        // Bind data to views
        holder.itemName.setText(item.getItemName());
        holder.itemQuantity.setText(String.valueOf(item.getQuantity()));

        // DELETE BUTTON LOGIC
        holder.deleteButton.setOnClickListener(v -> {
            boolean deleted = db.deleteItem(item.getId());

            if (deleted) {
                itemList.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, itemList.size());
                Toast.makeText(context, "Item deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Error deleting item", Toast.LENGTH_SHORT).show();
            }
        });

        // CLICK ITEM TO EDIT (Rubric Requirement)
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, UpdateItemActivity.class);
            intent.putExtra("id", item.getId());
            intent.putExtra("name", item.getItemName());
            intent.putExtra("quantity", item.getQuantity());
            intent.putExtra("description", item.getDescription());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class InventoryViewHolder extends RecyclerView.ViewHolder {

        TextView itemName, itemQuantity;
        Button deleteButton;

        public InventoryViewHolder(@NonNull View itemView) {
            super(itemView);

            itemName = itemView.findViewById(R.id.itemName);
            itemQuantity = itemView.findViewById(R.id.itemQuantity);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }
}
