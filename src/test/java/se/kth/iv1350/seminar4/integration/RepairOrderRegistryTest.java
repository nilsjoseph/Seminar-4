
package se.kth.iv1350.seminar4.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import se.kth.iv1350.seminar4.model.RepairOrder;


public class RepairOrderRegistryTest {
    private RepairOrderRegistry repairOrderRegistry;
    private CustomerRegistry customerRegistry;
    private String existingPhone = "0701112233";
    private String expectedOrderId = "ORD-1";
    
    @BeforeEach
    public void setUp() {
        customerRegistry = new CustomerRegistry();
        repairOrderRegistry = new RepairOrderRegistry(customerRegistry);
        try {
            repairOrderRegistry.createRepairOrder(
                "Initial problem", 
                existingPhone, 
                "BIKE-001"
            );
        } catch (Exception exc) {
            fail("Setup failed: could not create initial repair order.");
        }
    }

    @Test
    public void testCreateRepairOrder() {
        try {
            RepairOrder createdOrder = repairOrderRegistry.createRepairOrder(
                "Flat tire",
                existingPhone,
                "BIKE-002"
                );

            assertNotNull(createdOrder);
            assertEquals("Flat tire", createdOrder.getProblemDescr());

        } catch (CustomerNotFoundException exc) {
            fail("Customer should exist.");
        } catch (DatabaseFailureException exc) {
            fail("Wrong exception thrown.");
        }
    }
    
    @Test
    public void testCreateRepairOrderWithNonExistingCustomer() {
        String nonExistingPhone = "0000000000";

        try {
            repairOrderRegistry.createRepairOrder(
                "Broken chain",
                nonExistingPhone,
                "BIKE-001"
            );
            fail("Expected CustomerNotFoundException.");

        } catch (CustomerNotFoundException exc) {
            assertTrue(
                exc.getMessage().contains(nonExistingPhone),
                "Wrong exception message."
            );

        } catch (DatabaseFailureException exc) {
            fail("Wrong exception thrown.");
        }
    }

    @Test
    public void testCreateRepairOrderDatabaseFailure() {
        String databaseFailurePhone = "DATABASE_ERROR";

        try {
            repairOrderRegistry.createRepairOrder(
                "Broken battery",
                databaseFailurePhone,
                "BIKE-001"
            );
            fail("Expected DatabaseFailureException.");

        } catch (DatabaseFailureException exc) {
            assertTrue(
                exc.getMessage().contains("Database"),
                "Wrong exception message."
            );

        } catch (CustomerNotFoundException exc) {
            fail("Wrong exception thrown.");
        }
    }
    
    @Test
    public void testGetOrderByPhoneNumberFound() {
        RepairOrder result = repairOrderRegistry.getOrderByPhoneNumber(existingPhone);
        
        assertNotNull(result, 
            "Registry should return an order when searching for an existing phone number.");
        assertEquals(existingPhone, result.getCustomer().getPhoneNumber(), 
            "The returned order does not belong to the requested phone number.");
    }
    
    @Test
    public void testGetOrderByPhoneNumberNotFound() {
        String nonExistingPhone = "0000000000";
        RepairOrder result = repairOrderRegistry.getOrderByPhoneNumber(nonExistingPhone);
        
        assertNull(result, 
            "Registry should return null when searching for a phone number that has no orders.");
    }
    
    @Test
    public void testGetOrderByOrderIdFound() {
        RepairOrder result = repairOrderRegistry.getOrderByOrderId(expectedOrderId);
        
        assertNotNull(result, 
            "Registry should return an order when searching for an existing Order ID.");
        assertEquals(expectedOrderId, result.getRepairOrderId(), 
            "The returned order does not have the expected Order ID.");
    }
    
    @Test
    public void testGetOrderByOrderIdNotFound() {
        String nonExistingId = "ORD-999";
        RepairOrder result = repairOrderRegistry.getOrderByOrderId(nonExistingId);
        
        assertNull(result, 
            "Registry should return null when searching for a non-existing Order ID.");
    }
}
