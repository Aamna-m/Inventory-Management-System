package persistence;

import model.Product;
import model.Inventory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;


// Represents a reader that reads workroom from JSON data stored in file
// Referenced from the JsonSerialization Demo
public class JsonReader {
        private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads inventory from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Inventory read() throws IOException {
        return null; // stub
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return null; // stub
    }

    // EFFECTS: parses inventory from JSON object and returns it
    private Inventory parseInventory(JSONObject jsonObject) {
        return null; // stub
    }

    // MODIFIES: inventory
    // EFFECTS: parses products from JSON object and adds them to inventory
    private void addProducts(Inventory inventory, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: inventory
    // EFFECTS: parses product from JSON object and adds it to inventory
    private void addProduct(Inventory inventory, JSONObject jsonObject) {
        // stub
    }
}