
package se.kth.iv1350.seminar4.integration;

import java.util.ArrayList;
import java.util.List;
import se.kth.iv1350.seminar4.model.Bike;
import se.kth.iv1350.seminar4.model.Customer;

/**
 * Manages all customers in the system.
 */
public class CustomerRegistry {
    private List<Customer> customers = new ArrayList<>();
    
    
    /**
     * Creates a new instance and adds some fake data to simulate a database.
     */
    public CustomerRegistry() {
        customers.add(new Customer("Stina Andersson", "0701112233", "stina@mail.com",new Bike("Apollo", "Black", "BIKE-001")));
        customers.add(new Customer("Olof Olsson", "0724445566", "olof@mail.com", new Bike("Center", "Blue", "BIKE-002")));
    }
    
    /**
     * Searches for a customer with the specified phone number.
     * @param phoneNumber The phone number of the searched customer.
     * @return The found customer, or null if no customer was found.
     * @throws CustomerNotFoundException
     * @throws DatabaseFailureException 
     */
    public Customer findCustomer(String phoneNumber) throws CustomerNotFoundException, DatabaseFailureException {
        if (phoneNumber.equals("DATABASE_ERROR")) {
            throw new DatabaseFailureException("Database could not be reached.");
        }
        
        for (Customer customer : customers) {
            if (customer.getPhoneNumber().equals(phoneNumber)) {
                return customer;
            }
        }
        throw new CustomerNotFoundException(phoneNumber);
    }
}