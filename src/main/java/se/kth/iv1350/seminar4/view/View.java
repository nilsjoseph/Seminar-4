
package se.kth.iv1350.seminar4.view;

import se.kth.iv1350.seminar4.controller.Controller;
import se.kth.iv1350.seminar4.model.dto.CustomerDTO;
import se.kth.iv1350.seminar4.model.dto.RepairOrderDTO;
import se.kth.iv1350.seminar4.model.util.Amount;
import se.kth.iv1350.seminar4.model.util.FileLogger;
import se.kth.iv1350.seminar4.integration.CustomerNotFoundException;
import se.kth.iv1350.seminar4.integration.DatabaseFailureException;

/**
 * This serves as a placeholder for the real view. It includes hardcoded executions to the system operations in the controller.
 */
public class View {
    private Controller contr;
    private FileLogger logger;
    
    /**
     * Creates a new instance, that uses the specified controller for all calls to other layers and initializes a file logger.
     * @param contr The controller to use.
     */
    public View(Controller contr){
        this.contr = contr;
        this.logger = new FileLogger();
    }
    
    /**
     * Performs a fake execution of the system.
     */
    public void sampleExecution() {
        System.out.println("Starting fake execution...");
        
        System.out.println("\n--- Searching for non-existing customer ---");
        try {
            contr.findCustomer("0000000000");
        } catch (CustomerNotFoundException exc) {
            System.out.println("No customer with that phone number was found.");
        } catch (DatabaseFailureException exc) {
            System.out.println("Could not search for customer right now.");
            logger.logException(exc);
        }
        
        System.out.println("\n--- Simulating database failure ---");
         try {
            contr.findCustomer("DATABASE_ERROR");
        } catch (CustomerNotFoundException exc) {
            System.out.println("Customer was not found.");
        } catch (DatabaseFailureException exc) {
            System.out.println("The customer registry could not be reached.");
            logger.logException(exc);
        }
        
        try {
            System.out.println("\n--- Searching for existing customer ---");
            String phoneNumber = "0701112233";
            CustomerDTO foundCustomer = contr.findCustomer(phoneNumber);
            System.out.println("Result of searching for available customer: " + foundCustomer);
        
            if (foundCustomer != null) {
                System.out.println("\n--- Creating repair order ---");
                contr.createRepairOrder("Puncture on the rear wheel", phoneNumber, "BIKE-001");
                contr.createRepairOrder("Broken chain", "0724445566", "BIKE-002");
                System.out.println("Repair order created.");
            }
        
            
            System.out.println("\n--- Retrieving all repair orders ---");
            for (RepairOrderDTO orderDTO : contr.findAllRepairOrders()) {
                System.out.println(orderDTO);
            }
        
        
            String orderId = "ORD-1";
            System.out.println("\n--- Adding diagnostic result ---");
            contr.addDiagnosticResult(orderId, "Battery is broken and needs replacement");
            System.out.println("Diagnostic result added.");
        
        
            System.out.println("\n--- Adding repair task ---");
            Amount cost = new Amount(599.0, "SEK");
            contr.addRepairTask(orderId, "Replace battery", cost);
            System.out.println("Repair task added.");
        
        
            System.out.println("\n--- Finding repair order ---");
            RepairOrderDTO order = contr.findRepairOrder(phoneNumber);
            System.out.println("Found order: " + order);
        
        
            System.out.println("\n--- Accepting repair order ---");
            contr.acceptRepairOrder(orderId);
            RepairOrderDTO updatedOrder = contr.findRepairOrder(phoneNumber);
            System.out.println("Updated state: " + updatedOrder.getState());
        
        
            System.out.println("\n--- Printing repair order ---");
            contr.printRepairOrder(updatedOrder);
            
        
        } catch (CustomerNotFoundException exc) {
            System.out.println("Customer could not be found.");
        } catch (DatabaseFailureException exc) {
            System.out.println("The system could not contact the database.");
            logger.logException(exc);
        }
    }
}
