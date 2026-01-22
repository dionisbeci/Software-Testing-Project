package com.store;

import org.junit.Before;
import org.junit.Test;
import java.util.UUID;
import static org.junit.Assert.*;
// Imports to ensure it works if moved to a different package
import com.store.model.Bill;
import com.store.model.Item;

public class BillTest {
    private Bill bill;
    private Item item;
    private UUID cashierId;

    @Before
    public void setUp() {
        cashierId = UUID.randomUUID();
        bill = new Bill(cashierId);
        // Create a default item: Name, Category, Supplier, PurchasePrice, SellingPrice,
        // Quantity
        item = new Item("Laptop", "Electronics", null, 500.0, 1000.0, 10);
        item.setActive(true);
    }
    // ==========================================
    // Boundary Value Testing (BVT) for addItem
    // Quantity Constraints: > 0 and <= Stock(10)
    // ==========================================

    @Test(expected = IllegalArgumentException.class)
    public void testAddItem_BVT01_InvalidZero() {
        // Boundary: 0 (Invalid)
        bill.addItem(item, 0);
    }

    @Test
    public void testAddItem_BVT02_ValidMin() {
        // Boundary: 1 (Valid Min)
        bill.addItem(item, 1);
        assertEquals(1, (int) bill.getItems().get(item));
        assertEquals(1000.0, bill.calculateTotal(), 0.001);
    }

    @Test
    public void testAddItem_BVT03_ValidMax() {
        // Boundary: 10 (Valid Max - assuming stock is 10)
        bill.addItem(item, 10);
        assertEquals(10, (int) bill.getItems().get(item));
        assertEquals(10000.0, bill.calculateTotal(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddItem_BVT04_InvalidMaxPlus1() {
        // Boundary: 11 (Invalid Max+1)
        bill.addItem(item, 11);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddItem_BVT05_InvalidNegative() {
        // Boundary: -1 (Invalid)
        bill.addItem(item, -1);
    }

    // ==========================================
    // Decision Table & Equivalence Class Testing
    // Conditions: Finalized, Availability
    // ==========================================
    @Test(expected = IllegalArgumentException.class)
    public void testAddItem_DT_R1_Finalized() {
        // Rule 1: Finalized=True -> Fail
        bill.addItem(item, 1); // Add one to allow finalize
        bill.finalizeBill();

        assertTrue(bill.isFinalized());
        // Attempt to add item to finalized bill
        bill.addItem(item, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddItem_DT_R2_NotAvailable() {
        // Rule 2: Finalized=False, Available=False -> Fail
        // Requesting 20, stock is 10
        bill.addItem(item, 20);
    }

    @Test
    public void testAddItem_DT_R3_Success() {
        // Rule 3: Finalized=False, Available=True -> Success
        bill.addItem(item, 5);
        assertEquals(5, (int) bill.getItems().get(item));
    }

    // ==========================================
    // MC/DC Coverage for Item.checkAvailability
    // Logic: quantity >= requested && active
    // ==========================================
    @Test
    public void testCheckAvailability_MCDC_Case1_TrueTrue() {
        // Case 1: Sufficient Stock (10 >= 5) AND Active(True) -> True
        item.setActive(true);
        // Should succeed
        bill.addItem(item, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCheckAvailability_MCDC_Case2_TrueFalse() {
        // Case 2: Sufficient Stock (10 >= 5) AND Active(False) -> False
        item.setActive(false);
        // Should fail because item is inactive
        bill.addItem(item, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCheckAvailability_MCDC_Case3_FalseTrue() {
        // Case 3: Insufficient Stock (10 >= 15) AND Active(True) -> False
        item.setActive(true);
        // Should fail because stock is insufficient
        bill.addItem(item, 15);
    }

    // ==========================================
    // Method 4: Calculation Logic (calculateTotal)
    // ==========================================

    @Test
    public void testCalculateTotal_Empty() {
        // Empty bill should be 0.0
        assertEquals(0.0, bill.calculateTotal(), 0.001);
    }

    @Test
    public void testCalculateTotal_SingleItem() {
        // 1 item * 1000.0 price
        bill.addItem(item, 1);
        assertEquals(1000.0, bill.calculateTotal(), 0.001);
    }

    @Test
    public void testCalculateTotal_MultipleItems() {
        // Add 2 of the first item (2 * 1000 = 2000)
        bill.addItem(item, 2);

        // Add a second different item
        Item item2 = new Item("Mouse", "Electronics", null, 20.0, 50.0, 100);
        item2.setActive(true);
        // Add 5 of the second item (5 * 50 = 250)
        bill.addItem(item2, 5);

        // Total should be 2250.0
        assertEquals(2250.0, bill.calculateTotal(), 0.001);
    }

    // ==========================================
    // Method 6: State Change Logic (finalizeBill)
    // ==========================================

    @Test
    public void testFinalizeBill_Success() {
        // Setup: Add item (request 5, stock 10)
        bill.addItem(item, 5);

        // Action: Finalize
        bill.finalizeBill();

        // Verify Post-conditions
        assertTrue("Bill should be finalized", bill.isFinalized());
        assertEquals("Stock should be reduced to 5", 5, item.getQuantity());
    }

    @Test(expected = IllegalStateException.class)
    public void testFinalizeBill_Empty() {
        // Pre-condition: Bill is empty
        bill.finalizeBill();
    }

    @Test(expected = IllegalStateException.class)
    public void testFinalizeBill_AlreadyFinalized() {
        // Defect Prevention Test (Double Charge)
        bill.addItem(item, 1);
        bill.finalizeBill(); // First time (Stock -> 9)

        // Second time should throw exception, NOT reduce stock again
        bill.finalizeBill();
    }
}
