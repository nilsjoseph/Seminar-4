
package se.kth.iv1350.seminar4.model.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import se.kth.iv1350.seminar4.model.RepairOrder;
import se.kth.iv1350.seminar4.model.RepairOrderState;
import se.kth.iv1350.seminar4.model.RepairTask;

/**
 * Data Transfer Object representing a repair order.
 */
public class RepairOrderDTO {
    private final String problemDescr;
    private final String repairOrderId;
    private final RepairOrderState state;
    private final Date date;
    private final CustomerDTO customer;
    private final BikeDTO bike;
    private final List<RepairTaskDTO> repairTasks = new ArrayList<>();
    
    /**
     * Creates a new DTO based on a RepairOrder object.
     * @param order The domain object to copy data from.
     */
    public RepairOrderDTO(RepairOrder order) {
        this.problemDescr = order.getProblemDescr();
        this.repairOrderId = order.getRepairOrderId();
        this.state = order.getState();
        this.date = order.getDate();
        this.customer = new CustomerDTO(order.getCustomer());
        this.bike = new BikeDTO(order.getBike());
        for (RepairTask task : order.getRepairTasks()) {
            this.repairTasks.add(new RepairTaskDTO(task));
        }
    }
    
    /**
     * @return The problem description of the repair order.
     */
    public String getProblemDescr() {
        return problemDescr;
    }
    
    /**
     * @return The repair order id.
     */
    public String getRepairOrderId() {
        return repairOrderId;
    }
    
    /**
     * @return The state of the repair order.
     */
    public RepairOrderState getState() {
        return state;
    }
    
    /**
     * @return The date of the repair order.
     */
    public Date getDate() {
        return date;
    }
    
    /**
     * @return The customer of the repair order.
     */
    public CustomerDTO getCustomer() {
        return customer;
    }
    
    /**
     * @return The bike of the repair order.
     */
    public BikeDTO getBike() {
        return bike;
    }
    
    /**
     * @return The repair tasks of the repair order.
     */
    public List<RepairTaskDTO> getRepairTasks() {
        return new ArrayList<>(repairTasks);
    }
    
    @Override
    public String toString() {
        return "Order ID: " + repairOrderId + ", Status: " + state + ", Problem: " + problemDescr;
    }
}
