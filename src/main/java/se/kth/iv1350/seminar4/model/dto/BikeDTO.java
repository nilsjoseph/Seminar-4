
package se.kth.iv1350.seminar4.model.dto;

import se.kth.iv1350.seminar4.model.Bike;

/**
 * Contains information about one specific bike.
 * Used to pass bike data to the view without exposing the domain object.
 */
public class BikeDTO {
    private final String brand;
    private final String model;
    private final String serialNo;
    
    /**
     * Creates a new instance representing a specific bike.
     * @param bike The bike whose data should be held by this DTO.
     */
    public BikeDTO(Bike bike) {
        this.brand = bike.getBrand();
        this.model = bike.getModel();
        this.serialNo = bike.getSerialNo();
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
