package model.model;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Product;

@ExcludeFromJacocoGeneratedReport
public class TestProduct {
    private Product testProduct;

    @BeforeEach
    void runBefore() {
        testProduct = new Product("test", 0);
    }

    @Test
    void testProduct() {
        assertEquals(0, testProduct.getProductAmount());
        assertEquals("test", testProduct.getProductName());
    }

    @Test
    void testUpdateAmountFromZerotoZero() {
        testProduct.updateAmount(0);
        assertEquals(0, testProduct.getProductAmount());
    }

    @Test
    void testUpdateAmountExistingPostitiveToZero() {
        testProduct.updateAmount(10);
        assertEquals(10, testProduct.getProductAmount());
        testProduct.updateAmount(0);
        assertEquals(0, testProduct.getProductAmount());
    }

    @Test
    void testToJson() {
        Product product = new Product("coffee bags", 20);
        JSONObject json = product.toJson();
        assertEquals("coffee bags", json.getString("name"));
        assertEquals(20, json.getInt("amount"));
    }

    @Test
    void testToString() {
        Product product = new Product("coffee bags", 20);
        assertEquals("coffee bags : 20", product.toString());
    }

}
