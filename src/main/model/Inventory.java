package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;
import org.json.JSONArray;
import persistence.Writable;

// Represents an inventory with a list of products, no two products have the same name
public class Inventory implements Writable {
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


    // REQUIRES: no product with name already exists in inventory and
    // and that amount >= 0
    // MODIFIES: this
    // EFFECTS: adds given product to inventory and logs it in console
    public void addProduct(Product p) {
        products.add(p);
        Event event = new Event("Added product: " + p.getProductName() + " with stock " + p.getProductAmount());
        EventLog.getInstance().logEvent(event);
    }

    // REQUIRES: product with this name exists in inventory
    // MODIFIES: this
    // EFFECTS: removes the product with given name from inventory and logs it in console 
    public void removeProduct(String name) {
        products.remove(findProduct(name));
        Event event = new Event("Removed product: " + name + " from inventory");
        EventLog.getInstance().logEvent(event);     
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

    // EFFECTS: returns an unmodifiable list of all Products in inventory (code
    // referenced from: getThingies() from Workroom Class)
    public List<Product> getProducts() {
        return Collections.unmodifiableList(this.products);
    }

    @Override
    // EFFECTS: returns this inventory as a JSON object
    // Referenced from the JsonSerialization Demo
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("products", productsToJson());
        return json;
    }

    // EFFECTS: returns products in this inventory as a JSON array
    // Referenced from the JsonSerialization Demo
    private JSONArray productsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Product p : products) {
            jsonArray.put(p.toJson());
        }
        return jsonArray;
    }

    // EFFECTS: logs that the inventory was saved
    public void logSaved() {
        Event event = new Event("Saved inventory to file");
        EventLog.getInstance().logEvent(event);
    }

    // EFFECTS: logs that the inventory was loaded
    public void logLoaded() {
        Event event = new Event("Loaded inventory from file");
        EventLog.getInstance().logEvent(event);
    }


}
