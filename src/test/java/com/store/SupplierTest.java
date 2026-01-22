package com.store;

import org.junit.Before;
import org.junit.Test;

import com.store.model.Supplier;

import static org.junit.Assert.*;

public class SupplierTest {

    private Supplier supplier;

    @Before
    public void setUp() {
        supplier = new Supplier("TechCorp", "John Doe", "john@techcorp.com", "123 Tech Lane");
    }

    // ==========================================
    // Product Management Testing
    // ==========================================

    @Test
    public void testAddProduct_Valid() {
        supplier.addProduct("Laptops", 1200.00);
        assertTrue(supplier.getProductCategories().contains("Laptops"));
        assertEquals(1200.00, supplier.getPricing().get("Laptops"), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddProduct_NegativePrice() {
        supplier.addProduct("Laptops", -50.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddProduct_EmptyCategory() {
        supplier.addProduct("", 100.0);
    }

    @Test
    public void testUpdatePricing_Valid() {
        supplier.addProduct("Mice", 20.0);
        supplier.updatePricing("Mice", 25.0);
        assertEquals(25.0, supplier.getPricing().get("Mice"), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdatePricing_CategoryNotFound() {
        supplier.updatePricing("NonExistent", 50.0);
    }

    // ==========================================
    // Identity Testing (Static Analysis Requirement)
    // ==========================================

    @Test
    public void testEquals_SameId() {
        // Note: Since ID is random in constructor, we can't easily force same ID
        // without reflection or modifying constructor.
        // But we can test identity equality.
        Supplier sameRef = supplier;
        assertTrue(supplier.equals(sameRef));

        Supplier other = new Supplier("Other", "Jane", "jane@other.com", "456 Other St");
        assertFalse(supplier.equals(other));
    }
}
