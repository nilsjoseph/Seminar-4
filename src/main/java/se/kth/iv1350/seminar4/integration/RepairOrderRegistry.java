
package se.kth.iv1350.seminar4.integration;

import java.util.ArrayList;
import java.util.List;
import se.kth.iv1350.seminar4.model.Bike;
import se.kth.iv1350.seminar4.model.Customer;
import se.kth.iv1350.seminar4.model.RepairOrder;

/**
 * Manages all repair orders in the system.
 */
public class RepairOrderRegistry {
    private List<RepairOrder> orders = new ArrayList<>();
    private CustomerRegistry customerRegistry;
    
    /**
     * Creates a new instance.
     * @param customerRegistry The registry used to look up customer and bike data.
     */
    public RepairOrderRegistry(CustomerRegistry customerRegistry) {
        this.customerRegistry = customerRegistry;
    }
    
    /**
     * Creates and stores a new repair order.
     * @param problemDescr Description of the bike's issues.
     * @param phoneNumber Phone number to identify the customer.
     * @param bikeSerialNo Serial number to identify the bike.
     * @return The new repair order.
     * @throws CustomerNotFoundException 
     */
    public RepairOrder createRepairOrder(String problemDescr, String phoneNumber, String bikeSerialNo) throws CustomerNotFoundException {
        Customer customer = customerRegistry.findCustomer(phoneNumber);
        Bike bike = customer.getBike();
        
        String repairOrderId = "ORD-" + (orders.size() + 1);
        RepairOrder newOrder = new RepairOrder(problemDescr, repairOrderId, customer, bike);
        orders.add(newOrder);
        
        return newOrder;
    }
    
    
    /**
    * Retrieves all repair orders stored in the registry.
    * @return A list containing all repair orders.
    */
    public List<RepairOrder> findAllRepairOrders() {
        return new ArrayList<>(orders);
    }
    
    /**
     * Searches for a specific repair order by ID.
     * @param repairOrderId The ID that is searched. 
     * @return The found RepairOrder, or null if no order found.
     */
    public RepairOrder getOrderByOrderId(String repairOrderId){
        for (RepairOrder order : orders){
            if (order.getRepairOrderId().equals(repairOrderId)){
                return order;
            }
        }
        return null;
    }
    
    /**
     * Searches for a specific repair order by the customer's phone number.
     * @param phoneNumber The phone number to search for. 
     * @return The found RepairOrder, or null if no order found.
     */
    public RepairOrder getOrderByPhoneNumber(String phoneNumber){
        for (RepairOrder order : orders){
            if (order.getCustomer().getPhoneNumber().equals(phoneNumber)){
                return order;
            }
        }
        return null;
    }
    
}
