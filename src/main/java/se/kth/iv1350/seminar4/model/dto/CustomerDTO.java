
package se.kth.iv1350.seminar4.model.dto;

import se.kth.iv1350.seminar4.model.Customer;

/**
 * Contains information about one specific customer.
 * Used to pass customer data to the view without exposing the domain object.
 */
public class CustomerDTO {
    private final String name;
    private final String phoneNumber;
    private final String email;
    private final BikeDTO bike;
    
    /**
     * Creates a new instance representing a specific customer.
     * @param customer The customer whose data should be held by this DTO.
     */
    public CustomerDTO(Customer customer) {
        this.name = customer.getName();
        this.phoneNumber = customer.getPhoneNumber();
        this.email = customer.getEmail();
        this.bike = new BikeDTO(customer.getBike());
    }
    
    
    /**
     * Get the value of name.
     * @return the value of name.
     */
    public String getName(){
        return name;
    }
    
    /**
     * Get the value of phoneNumber.
     * @return the value of phoneNumber.
     */
    public String getPhoneNumber(){
        return phoneNumber;
    }
    
    /**
     * Get the value of email.
     * @return the value of email.
     */
    public String getEmail(){
        return email;
    }
    
    /**
     * Get the value of bike.
     * @return the value of bike.
     */
    public BikeDTO getBike(){
        return bike;
    }
    
    @Override
    public String toString() {
        return "Customer: " + name + ", Phone: " + phoneNumber + ", Email: " + email;
    }
}
