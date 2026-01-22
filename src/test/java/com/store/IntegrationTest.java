package com.store;

import com.store.controller.*;
import com.store.model.*;
import com.store.util.UserRole;
import org.junit.Test;
import static org.junit.Assert.*;

public class IntegrationTest {

        @Test
        public void testFullFlow() throws Exception {
                // 1. Create User (Cashier)
                UserController userController = UserController.getInstance();
                String username = "cashier_" + (System.currentTimeMillis() % 10000);
                String password = "Password123!";
                // Assuming CASHIER role needs a sector ID (e.g., 1)
                User user = userController.createUser(
                                username,
                                password,
                                "Test Cashier",
                                username + "@store.com",
                                "+1234567890",
                                UserRole.CASHIER,
                                1);
                assertNotNull("User creation failed", user);

                // 2. Login
                boolean loginSuccess = userController.authenticateUser(username, password);
                assertTrue("Login failed", loginSuccess);

                // 3. Create Supplier
                SupplierController supplierController = SupplierController.getInstance();
                String supplierEmail = "supplier_" + System.currentTimeMillis() + "@supply.com";
                Supplier supplier = supplierController.createSupplier(
                                "Test Supplier",
                                "Contact Info",
                                supplierEmail,
                                "123 Warehouse St");
                assertNotNull("Supplier creation failed", supplier);

                // 4. Create Item
                ItemController itemController = ItemController.getInstance();
                Item item = itemController.createItem(
                                "Test Item",
                                "General",
                                supplier.getId(),
                                10.0, // Purchase Price
                                20.0, // Selling Price
                                100 // Quantity
                );
                assertNotNull("Item creation failed", item);

                // 5. Create Bill
                BillController billController = BillController.getInstance();
                Bill bill = billController.createBill();
                assertNotNull("Bill creation failed", bill);
                String billNumber = bill.getBillNumber();

                // 6. Add Item to Bill
                billController.addItemToBill(billNumber, item, 5);

                // Verify item added
                Bill retrievedBill = billController.getBill(billNumber);
                assertTrue("Item should be in bill", retrievedBill.getItems().containsKey(item));
                assertEquals("Quantity should be 5", 5, (int) retrievedBill.getItems().get(item));

                // 7. Finalize Bill
                billController.finalizeBill(billNumber);
                assertTrue("Bill should be finalized", retrievedBill.isFinalized());

                System.out.println("Integration Test Passed: User -> Login -> Supplier -> Item -> Bill -> Finalize");
        }
}
