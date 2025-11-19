package model.persistence;

import model.Inventory;
import model.Product;
import persistence.JsonReader;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@ExcludeFromJacocoGeneratedReport
class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Inventory inventory = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testReaderEmptyInventory() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyInventory.json");
        try {
            Inventory inventory = reader.read();
            assertEquals(0, inventory.totalProducts());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralInventory() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralInventory.json");
        try {
            Inventory inventory = reader.read();
            List<Product> products = inventory.getProducts();
            assertEquals(2, inventory.totalProducts());
            checkProduct("coffee bags", 10, products.get(0));
            checkProduct("sugar bags", 20, products.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
