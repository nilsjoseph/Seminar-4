
package se.kth.iv1350.seminar4.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import se.kth.iv1350.seminar4.model.Customer;


public class CustomerRegistryTest {
    private CustomerRegistry customerRegistry;
    
    @BeforeEach
    public void setUp() {
        customerRegistry = new CustomerRegistry();
    }

    @Test
    public void testFindExistingCustomer() {
        String existingPhone = "0701112233";

        try {
            Customer foundCustomer = customerRegistry.findCustomer(existingPhone);

            assertNotNull(foundCustomer);
            assertEquals(existingPhone, foundCustomer.getPhoneNumber());

        } catch (CustomerNotFoundException exc) {
            fail("Customer should exist.");
        } catch (DatabaseFailureException exc) {
            fail("Wrong exception thrown.");
        }
    }
    
    @Test
    public void testFindNonExistingCustomer() {
        String nonExistingPhone = "0000000000";

        try {
            customerRegistry.findCustomer(nonExistingPhone);
            fail("Expected CustomerNotFoundException for non-existing customer.");   
        
        } catch (CustomerNotFoundException exc) {
            assertTrue(
                exc.getMessage().contains(nonExistingPhone),
                "Wrong exception message, does not contain specified phone number: "
                + exc.getMessage()
            );

        } catch (DatabaseFailureException exc) {
            fail("Wrong exception thrown.");
        }
    }
    
    @Test
    public void testFindCustomerWithEmptyString() {
        String emptyPhone = "";

        try {
            customerRegistry.findCustomer(emptyPhone);
            fail("Expected CustomerNotFoundException for empty phone number.");

        } catch (CustomerNotFoundException exc) {
            assertTrue(
                exc.getMessage().contains(emptyPhone),
                "Wrong exception message."
            );

        } catch (DatabaseFailureException exc) {
            fail("Wrong exception thrown.");
        }
    }
    
    @Test
    public void testDatabaseFailureException() {
        String databaseErrorPhone = "DATABASE_ERROR";

        try {
            customerRegistry.findCustomer(databaseErrorPhone);
            fail("Expected DatabaseFailureException.");

        } catch (DatabaseFailureException exc) {
            assertTrue(
                exc.getMessage().contains("Database could not be reached"),
                "Wrong exception message."
            );
            
        } catch (CustomerNotFoundException exc) {
            fail("Wrong exception thrown.");
        }
    }
    
    
    @Test
    public void testRegistryStateUnchangedAfterException() {
        try {
            customerRegistry.findCustomer("0000000000");
        } catch (Exception exc) {
        }

        Customer existingCustomer = null;
        try {
            existingCustomer = customerRegistry.findCustomer("0701112233");
        } catch (Exception exc) {
            fail("Existing customer should still exist.");
        }

        assertNotNull(existingCustomer, "Registry state should remain unchanged.");
    }  
}
