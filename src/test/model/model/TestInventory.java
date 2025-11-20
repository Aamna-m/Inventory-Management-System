package model.model;

import static org.junit.Assert.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Inventory;
import model.Product;

@ExcludeFromJacocoGeneratedReport
public class TestInventory {
    private Inventory testInventory;

    @BeforeEach
    void runBefore() {
        testInventory = new Inventory();

    }

    @Test
    void testInventory() {
        assertEquals(0, testInventory.totalProducts());
        assertEquals(0, testInventory.totalItems());
    }

    @Test
    void testTotalProductsZero() {
        assertEquals(0, testInventory.totalProducts());
    }

    @Test
    void testTotalProductsSingle() {
        testInventory.addProduct("coffee bags", 4);
        assertEquals(1, testInventory.totalProducts());
    }

    @Test
    void testaddProductGivenProduct() {
        Product p = new Product("coffee bags", 4);
        testInventory.addProduct(p);
        assertEquals(1, testInventory.totalProducts());
    }

    @Test
    void testTotalProductsMultiple() {
        assertEquals(0, testInventory.totalProducts());
        testInventory.addProduct("coffee bags", 4);
        assertEquals(1, testInventory.totalProducts());
        testInventory.addProduct("sugar bags", 10);
        assertEquals(2, testInventory.totalProducts());
    }

    @Test
    void testTotalItemsZeroProducts() {
        assertEquals(0, testInventory.totalItems());
    }

    @Test
    void testTotalItemsOneProductWithZeroItems() {
        testInventory.addProduct("coffee bags", 0);
        assertEquals(0, testInventory.totalItems());
    }

    @Test
    void testTotalItemsSingleProduct() {
        testInventory.addProduct("coffee bags", 20);
        assertEquals(20, testInventory.totalItems());
    }

    @Test
    void testTotalItemsMultipleProducts() {
        assertEquals(0, testInventory.totalItems());
        testInventory.addProduct("coffee bags", 20);
        assertEquals(20, testInventory.totalItems());
        testInventory.addProduct("sugar bags", 10);
        assertEquals(30, testInventory.totalItems());
    }

    @Test
    void testFindProductEmptyInventory() {
        assertEquals(null, testInventory.findProduct("coffee bags"));
    }

    @Test
    void testFindProductNoProductFound() {
        testInventory.addProduct("sugar bags", 10);
        assertEquals(null, testInventory.findProduct("coffee bags"));
    }

    @Test
    void testFindProductProductFound() {
        testInventory.addProduct("sugar bags", 10);
        Product p = testInventory.findProduct("sugar bags");
        assertEquals("sugar bags", p.getProductName());
    }

    @Test
    void testUpdateProductZeroPriorStock() {
        testInventory.addProduct("sugar bags", 0);
        testInventory.updateProduct("sugar bags", 10);
        Product p = testInventory.findProduct("sugar bags");
        assertEquals(10, p.getProductAmount());
    }

    @Test
    void testUpdateProductSettingToZero() {
        testInventory.addProduct("sugar bags", 20);
        testInventory.updateProduct("sugar bags", 0);
        Product p = testInventory.findProduct("sugar bags");
        assertEquals(0, p.getProductAmount());
    }

    @Test
    void testUpdateProductPriorStock() {
        testInventory.addProduct("sugar bags", 20);
        testInventory.updateProduct("sugar bags", 22);
        Product p = testInventory.findProduct("sugar bags");
        assertEquals(22, p.getProductAmount());
    }

    @Test
    void testViewProductsEmptyInventory() {
        List<String> p = testInventory.viewProducts();
        assertEquals(0, p.size());
    }

    @Test
    void testViewProductsSingle() {
        testInventory.addProduct("sugar bags", 20);
        List<String> p = testInventory.viewProducts();
        assertEquals(1, p.size());
        assertEquals("sugar bags: 20", p.get(0));
    }

    @Test
    void testViewProductsMultiple() {
        testInventory.addProduct("sugar bags", 20);
        testInventory.addProduct("coffee bags", 3);
        List<String> p = testInventory.viewProducts();
        assertEquals(2, p.size());
        assertEquals("coffee bags: 3", p.get(1));
    }

    @Test
    void testAddProductToEmptyInventory() {
        testInventory.addProduct("sugar bags", 20);
        assertEquals(1, testInventory.totalProducts());

    }

    @Test
    void testAddProductToInventoryWithSingleItem() {
        testInventory.addProduct("sugar bags", 20);
        testInventory.addProduct("coffee bags", 20);
        assertEquals(2, testInventory.totalProducts());

    }

    @Test
    void testRemoveProductInventoryWithSingleProduct() {
        testInventory.addProduct("sugar bags", 20);
        testInventory.removeProduct("sugar bags");
        assertEquals(0, testInventory.totalProducts());
    }

    @Test
    void testRemoveProductInventoryWithMultipleProducts() {
        testInventory.addProduct("sugar bags", 20);
        testInventory.addProduct("coffee bags", 30);
        testInventory.removeProduct("sugar bags");
        assertEquals(1, testInventory.totalProducts());
    }


}
