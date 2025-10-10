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
        Product product = new Product(name, amount);
        products.add(product);
    }

    // REQUIRES: product with this name exists in inventory
    // MODIFIES: this
    // EFFECTS: removes the product with given name from inventory
    public void removeProduct(String name) {
        products.remove(findProduct(name));
    }

    // EFFECTS: returns a list of strings of all the products and their quanities
    // empty if no products in inventry
    public List<String> viewProducts() {
        List<String> listOfProducts = new ArrayList<>();
        for (Product p : products) {
            String info = p.getProductName() + ": " + p.getProductAmount();
            listOfProducts.add(info);
        }
        return listOfProducts;
    }

    // REQUIRES: product with given name exists in inventory
    // and updatedamount that >= 0
    // MODIFIES: this
    // EFFECTS: sets the quantity of the product with given name to the
    // updatedamount
    public void updateProduct(String name, int updatedamount) {
        Product p = findProduct(name);
        p.updateAmount(updatedamount);
    }

    // EFFECTS: returns the product with given name if it exists in inventory,
    // otherwise returns null
    public Product findProduct(String name) {
        for (Product p : products) {
            if (p.getProductName().equals(name)) {
                return p;
            }
        }
        return null;
    }

    // EFFECTS: returns the total number of products in inventory
    public int totalProducts() {
        return products.size();
    }

    // EFFECTS: returns the sum of quantities of all products in inventory
    public int totalItems() {
        int total = 0;
        for (Product p : products) {
            total += p.getProductAmount();
        }
        return total;
    }

}
