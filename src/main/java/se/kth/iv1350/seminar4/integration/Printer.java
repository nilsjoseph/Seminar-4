
package se.kth.iv1350.seminar4.integration;

import se.kth.iv1350.seminar4.model.dto.RepairOrderDTO;
import se.kth.iv1350.seminar4.model.dto.RepairTaskDTO;

/**
 * Interface to an external printer system.
 */
public class Printer {
    
    /**
     * Prints a formatted summary of a repair order.
     * @param orderToPrint The data transfer object containing order information.
     */
    public void printRepairOrder(RepairOrderDTO orderToPrint) {    
        System.out.println("\n********** REPAIR ORDER RECEIPT **********");
        System.out.println("Order ID: " + orderToPrint.getRepairOrderId());
        System.out.println("Status: " + orderToPrint.getState());
        System.out.println("Problem: " + orderToPrint.getProblemDescr());
        System.out.println("Customer: " + orderToPrint.getCustomer().getName());
        
        System.out.println("\nTasks performed:");
        for (RepairTaskDTO task : orderToPrint.getRepairTasks()) {
            System.out.println("- " + task.getDescription() + ": " + task.getCost());
        }
        System.out.println("******************************************\n");
    }
}
