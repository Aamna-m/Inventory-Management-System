package model;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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

}
