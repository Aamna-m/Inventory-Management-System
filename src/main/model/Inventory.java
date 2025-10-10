package model;

import java.util.ArrayList;
import java.util.List;

// Represents an inventory with a list of products, no two products have the same name
public class Inventory {
    private List<Product> products;

    // EFFECTS: constructs an empty inventory with no products
    public Inventory() {
        products = new ArrayList<>();
    }

    // REQUIRES: no product with name already exists in inventory and
    // and that amount >= 0
    // MODIFIES: this
    // EFFECTS: creates a new product with given name and amount and adds it to
    // inventory
    public void addProduct(String name, int amount) {
        // stub
    }

    // REQUIRES: product with this name exists in inventory
    // MODIFIES: this
    // EFFECTS: removes the product with given name from inventory
    public void removeProduct(String name) {
        // stub
    }

    // EFFECTS: returns a list of strings of all the products and their quanities
    // empty if no products in inventry
    public List<String> viewProducts() {
        return null; // stub
    }

    // REQUIRES: product with given name exists in inventory
    // and updatedamount that >= 0
    // MODIFIES: this
    // EFFECTS: sets the quantity of the product with given name to the
    // updatedamount
    public void updateProduct(String name, int updatedamount) {
        // stub
    }

    // EFFECTS: returns the product with given name if it exists in inventory,
    // otherwise returns null
    public Product findProduct(String name) {
        return null; // stub
    }

    // EFFECTS: returns the total number of products in inventory
    public int totalProducts() {
        return 0; // stub
    }

    // EFFECTS: returns the sum of quantities of all products in inventory
    public int totalItems() {
        return 0; // stub
    }

}
