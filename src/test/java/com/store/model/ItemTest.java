package com.store.model;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ItemTest {
    private Item item;

    @Before
    public void setUp() {
        // Initialize an item with 10 quantity before each test
        // Constructor: name, category, supplier, purchasePrice, sellingPrice, quantity
        item = new Item("TestItem", "TestCategory", null, 10.0, 20.0, 10);
    }

    // ============================================
    // SECTION 2: BOUNDARY VALUE TESTING (BVT)
    // ============================================

    @Test
    public void testUpdateStock_BVT01_YieldsZero() {
        // Change: -10, NewQuantity: 0 (Boundary: Valid)
        item.updateStock(-10);
        assertEquals(0, item.getQuantity());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateStock_BVT02_YieldsNegativeOne() {
        // Change: -11, NewQuantity: -1 (Boundary: Invalid)
        item.updateStock(-11);
    }

    @Test
    public void testUpdateStock_BVT03_YieldsPositive() {
        // Change: +5, NewQuantity: 15 (Valid)
        item.updateStock(5);
        assertEquals(15, item.getQuantity());
    }

    @Test
    public void testUpdateStock_BVT04_ReduceButPositive() {
        // Change: -5, NewQuantity: 5 (Valid)
        item.updateStock(-5);
        assertEquals(5, item.getQuantity());
    }

    @Test
    public void testUpdateStock_BVT05_NoChange() {
        // Change: 0, NewQuantity: 10 (Valid)
        item.updateStock(0);
        assertEquals(10, item.getQuantity());
    }

    // ============================================
    // SECTION 4: CODE COVERAGE (MC/DC)
    // ============================================

    @Test
    public void testUpdateStock_Coverage_NormalPath() {
        // Case 1: newQuantity >= 0 (False branch)
        // MC/DC: Condition independent false check
        item.updateStock(1);
        assertEquals(11, item.getQuantity());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateStock_Coverage_ExceptionPath() {
        // Case 2: newQuantity < 0 (True branch)
        // MC/DC: Condition independent true check
        item.updateStock(-100);
    }
    // ==========================================
    // Member 3 Addition: updateStock Analysis
    // ==========================================

    @Test
    public void testUpdateStock_ReduceValid() {
        // Reduce by 5 (Sale)
        item.updateStock(-5);
        assertEquals(5, item.getQuantity());
    }

    @Test
    public void testUpdateStock_ReduceToZero() {
        // Reduce by 10 (Sell out)
        item.updateStock(-10);
        assertEquals(0, item.getQuantity());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateStock_ReduceInsufficient() {
        // Try to reduce by 11 (Oversell)
        item.updateStock(-11);
    }

    @Test
    public void testUpdateStock_Increase() {
        // Restock by 5
        item.updateStock(5);
        assertEquals(15, item.getQuantity());
    }

    // ==========================================
    // Member 3 Addition: checkAvailability tests
    // ==========================================

    @Test
    public void testCheckAvailability_Success() {
        assertTrue(item.checkAvailability(5));
    }

    @Test
    public void testCheckAvailability_FailLimit() {
        assertFalse(item.checkAvailability(15));
    }
}
