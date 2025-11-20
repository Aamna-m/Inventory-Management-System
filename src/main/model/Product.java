package model;

import org.json.JSONObject;
import persistence.Writable;

// Represents a Product with a name and quantity
public class Product implements Writable {
    private String name;
    private int amount;

    // REQUIRES: name is not empty, amount >= 0
    // EFFECTS: constructs a product with given name and amount
    public Product(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }

    // EFFECTS: returns the product name
    public String getProductName() {
        return name;
    }

    // EFFECTS: returns the product amount
    public int getProductAmount() {
        return amount;
    }

    // REQUIRES: amount >= 0
    // MODIFIES: this
    // EFFECTS: sets the product amount to the given value
    public void updateAmount(int amount) {
        this.amount = amount;
    }

    @Override
    // EFFECTS: returns product as a JSON object
    // Referenced from the JsonSerialization Demo
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("amount", amount);
        return json;
    }

    @Override
    // EFFECTS: returns string representing a product 
    public String toString() {
        return name + " : " + amount;
    }
}
