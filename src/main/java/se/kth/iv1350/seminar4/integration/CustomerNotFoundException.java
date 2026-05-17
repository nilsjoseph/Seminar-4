
package se.kth.iv1350.seminar4.integration;

/**
 * Thrown when a search for a phone number fails to find a customer.
 */
public class CustomerNotFoundException extends Exception {
    private String phoneNumber;
    
    /**
     * Creates a new instance with a message and the phone number that wasn't found.
     * @param phoneNumber The phone number that caused the exception.
     */
    public CustomerNotFoundException(String phoneNumber){
        super("Customer with phone number " + phoneNumber + " was not found.");
        this.phoneNumber = phoneNumber;
    }
    
    /**
     * @return The phone number that could not find a customer.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }
}
