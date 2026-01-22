package com.store.controller;

import com.store.model.*;
import com.store.util.UserRole;
import com.store.util.InvalidCredentialsException;
import com.store.util.SessionManager;
import org.junit.Before;
import org.junit.Test;
import org.junit.After;
import java.io.IOException;
import java.util.Optional;
import static org.junit.Assert.*;

public class BillControllerTest {

    private BillController billController;
    private UserController userController;
    private final String CASHIER_USER = "testCashier";

    @Before
    public void setUp() throws IOException, InvalidCredentialsException {
        billController = BillController.getInstance();
        userController = UserController.getInstance();

        // Setup: Create and Login as Cashier (Required for creating bills)
        try {
            userController.createUser(CASHIER_USER, "Pass123!", "Cashier Name", "c@s.com", "1234567890",
                    UserRole.CASHIER, 1);
        } catch (IllegalArgumentException e) {
            // User might exist from previous run, ignore
        }

        // Login to set session
        Optional<User> user = userController.getUserByUsername(CASHIER_USER);
        if (user.isPresent()) {
            SessionManager.getInstance().startSession(user.get());
        }
    }

    @After
    public void tearDown() throws IOException {
        // Cleanup
        SessionManager.getInstance().endSession();
        Optional<User> user = userController.getUserByUsername(CASHIER_USER);
        if (user.isPresent()) {
            userController.deleteUser(user.get().getId());
        }
    }

    // ==========================================
    // Integration Tests: Bill Lifecycle
    // ==========================================

    @Test
    public void testCreateBill_Integration() {
        // INT-BILL-01: Create New Bill
        Bill bill = billController.createBill();

        assertNotNull("Bill should be created", bill);
        assertNotNull("Bill should have number", bill.getBillNumber());
        assertEquals("Total should be 0", 0.0, bill.calculateTotal(), 0.001);

        // Verify it's in the controller
        Bill retrieved = billController.getBill(bill.getBillNumber());
        assertNotNull("Should retrieve bill from controller", retrieved);
    }

    @Test
    public void testAddItemToBill_Integration() {
        // INT-BILL-02: Add Item
        Bill bill = billController.createBill();
        Item item = new Item("Mouse", "Tech", null, 10.0, 20.0, 50);

        billController.addItemToBill(bill.getBillNumber(), item, 2);

        assertEquals("Total should update to 40", 40.0, bill.calculateTotal(), 0.001);
    }

    @Test
    public void testFinalizeBill_Integration() {
        // INT-BILL-03: Finalize
        Bill bill = billController.createBill();
        Item item = new Item("Keyboard", "Tech", null, 20.0, 50.0, 10);

        billController.addItemToBill(bill.getBillNumber(), item, 1);
        billController.finalizeBill(bill.getBillNumber());

        assertTrue("Bill should be finalized", bill.isFinalized());
        // Verify stock reduction (Item logic integration)
        assertEquals("Stock should reduce by 1", 9, item.getQuantity());
    }
}
