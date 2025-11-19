package model.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Inventory;
import model.Product;
import persistence.JsonReader;
import persistence.JsonWriter;


// This class is referenced from the JsonSerialization Demo

@ExcludeFromJacocoGeneratedReport
class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testWriterEmptyInventory() {
        try {
            Inventory inventory = new Inventory();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyInventory.json");
            writer.open();
            writer.write(inventory);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyInventory.json");
            inventory = reader.read();
            assertEquals(0, inventory.totalProducts());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralInventory() {
        try {
            Inventory inventory = new Inventory();
            inventory.addProduct("tea bags", 10);
            inventory.addProduct("flour bags", 25);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralInventory.json");
            writer.open();
            writer.write(inventory);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralInventory.json");
            inventory = reader.read();
            List<Product> products = inventory.getProducts();
            assertEquals(2, products.size());
            checkProduct("tea bags", 10, products.get(0));
            checkProduct("flour bags", 25, products.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}