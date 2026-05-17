
package se.kth.iv1350.seminar4.view;

import se.kth.iv1350.seminar4.model.dto.RepairOrderDTO;
import se.kth.iv1350.seminar4.model.dto.RepairTaskDTO;
import se.kth.iv1350.seminar4.model.observer.RepairOrderObserver;

/**
 * Displays updated repair orders to System.out.
 */
public class RepairOrderView implements RepairOrderObserver {

    /**
     * Prints updated repair order information.
     * @param repairOrder The updated repair order.
     */
    @Override
    public void repairOrderUpdated(RepairOrderDTO repairOrder) {
        System.out.println("\n--- REPAIR ORDER UPDATED ---");
        System.out.println("Order ID: " + repairOrder.getRepairOrderId());
        System.out.println("Status: " + repairOrder.getState());
        System.out.println("Problem: " + repairOrder.getProblemDescr());
        System.out.println("Customer: " + repairOrder.getCustomer().getName());
        System.out.println("Tasks:");

        for (RepairTaskDTO task : repairOrder.getRepairTasks()) {
            System.out.println("- " + task.getDescription() + ": " + task.getCost());
        }
        System.out.println("-----------------------------\n");
    }
}
