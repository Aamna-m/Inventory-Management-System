package model;

// Represents a Product with a name and quantity
public class Product {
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

}
