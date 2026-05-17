
package se.kth.iv1350.seminar4.model;

/**
 * Represents a customer's bike.
 */
public class Bike {
    private final String brand;
    private final String model;
    private final String serialNo;
    
    
    /**
     * Creates a new bike.
     * @param brand The bike´s brand.
     * @param model The bike´s model.
     * @param serialNo The bike´s serialNo.
     */
    public Bike(String brand, String model, String serialNo) {
        this.brand = brand;
        this.model = model;
        this.serialNo = serialNo;
    }
    
    /**
     * Get the value of brand.
     * @return the value of brand.
     */
    public String getBrand(){
        return brand;
    }
    
    /**
     * Get the value of model.
     * @return the value of model.
     */
    public String getModel(){
        return model;
    }
    
    /**
     * Get the value of serialNo.
     * @return the value of serialNo.
     */
    public String getSerialNo(){
        return serialNo;
    }
}
