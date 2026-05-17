
package se.kth.iv1350.seminar4.model;

/**
 * Represents a customer in the repair shop.
 */
public class Customer {
    private final String name;
    private final String phoneNumber;
    private final String email;
    private final Bike bike;
    
    
    /**
     * Creates a new customer.
     * @param name The customer´s name.
     * @param phoneNumber The customer´s phoneNumber.
     * @param email The customer´s email.
     * @param bike The customer´s bike.
     */
    public Customer(String name, String phoneNumber, String email, Bike bike) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.bike = bike;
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
    public Bike getBike(){
        return bike;
    }
}
