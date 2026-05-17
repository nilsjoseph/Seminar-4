
package se.kth.iv1350.seminar4.model;

import se.kth.iv1350.seminar4.model.util.Amount;

/**
 * Represents a repair task for a bike.
 */
public class RepairTask {
    private final String description;
    private final Amount cost;
    
    /**
     * Creates a new repair task.
     * @param description The repair task´s description.
     * @param cost The repair task´s cost.
     */
    public RepairTask(String description, Amount cost) {
        this.description = description;
        this.cost = cost;
    }
    
    /**
     * Get the value of description.
     * @return The value of description.
     */
    public String getDescription(){
        return description;
    }
    
    /**
     * Get the value of cost.
     * @return The value of cost.
     */
    public Amount getCost(){
        return cost;
    }
}
