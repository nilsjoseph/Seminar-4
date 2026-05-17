
package se.kth.iv1350.seminar4.model.dto;

import se.kth.iv1350.seminar4.model.RepairTask;
import se.kth.iv1350.seminar4.model.util.Amount;

/**
 * Contains information about one specific repair task.
 * Used to pass repair task data to the view without exposing the domain object.
 */
public class RepairTaskDTO {
    private final String description;
    private final Amount cost;
    
    /**
     * Creates a new instance representing a specific repair task.
     * @param repairTask The repair task which data should be held by this DTO.
     */
    public RepairTaskDTO(RepairTask repairTask) {
        this.description = repairTask.getDescription();
        this.cost = repairTask.getCost();
        
    }
    
    /**
     * @return The value of description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * @return The value of cost.
     */
    public Amount getCost() {
        return cost;
    }
}
