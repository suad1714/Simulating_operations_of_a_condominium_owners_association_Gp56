package com.example.simulating_operations_of_a_condominium_owners_association_gp56.suad;

import java.io.Serializable;

public class InventoryItem implements Serializable {

    private int itemId;
    private String itemName;
    private int quantity;
    private String category;
    private String status;

    public InventoryItem(int itemId, String itemName, int quantity, String category, String status) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.category = category;
        this.status = status;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "InventoryItem{" +
                "itemId=" + itemId +
                ", itemName='" + itemName + '\'' +
                ", quantity=" + quantity +
                ", category='" + category + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
