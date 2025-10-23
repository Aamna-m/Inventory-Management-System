package model.persistence;

import model.Inventory;
import model.Product;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport

// Referenced from the JsonSerialization Demo
public class JsonTest {

    protected void checkProduct(String name, Integer amount, Product product) {
        assertEquals(name, product.getProductName());
        assertEquals(amount, product.getProductAmount());
    }
}
