
package se.kth.iv1350.seminar4.integration;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import se.kth.iv1350.seminar4.model.dto.RepairOrderDTO;
import se.kth.iv1350.seminar4.model.dto.RepairTaskDTO;
import se.kth.iv1350.seminar4.model.observer.RepairOrderObserver;

/**
 * Logs updated repair orders to a file.
 */
public class RepairOrderLogger implements RepairOrderObserver {
    private static final String LOG_FILE_NAME = "repair-orders-log.txt";
    private PrintWriter logStream;

    /**
     * Creates a new logger.
     */
    public RepairOrderLogger() {
        try {
            logStream = new PrintWriter(new FileWriter(LOG_FILE_NAME), true);
        } catch (IOException ioe) {
            System.out.println("Could not create log file.");
        }
    }

    /**
     * Writes updated repair orders to the log file.
     * @param repairOrder The updated repair order.
     */
    @Override
    public void repairOrderUpdated(RepairOrderDTO repairOrder) {
        if (logStream == null) {
            return;
        }
        
        logStream.println("UPDATED REPAIR ORDER");
        logStream.println("Order ID: " + repairOrder.getRepairOrderId());
        logStream.println("Status: " + repairOrder.getState());
        logStream.println("Problem: " + repairOrder.getProblemDescr());
        logStream.println("Customer: " + repairOrder.getCustomer().getName());
        logStream.println("Tasks:");
        
        for (RepairTaskDTO task : repairOrder.getRepairTasks()) {
            logStream.println("- " + task.getDescription() + ": " + task.getCost());
        }
        
        logStream.println();
    }
}