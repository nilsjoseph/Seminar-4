package se.kth.iv1350.seminar4.controller;

import java.util.ArrayList;
import java.util.List;
import se.kth.iv1350.seminar4.integration.CustomerNotFoundException;
import se.kth.iv1350.seminar4.integration.CustomerRegistry;
import se.kth.iv1350.seminar4.integration.DatabaseFailureException;
import se.kth.iv1350.seminar4.integration.Printer;
import se.kth.iv1350.seminar4.integration.RegistryCreator;
import se.kth.iv1350.seminar4.integration.RepairOrderRegistry;
import se.kth.iv1350.seminar4.model.Customer;
import se.kth.iv1350.seminar4.model.RepairOrder;
import se.kth.iv1350.seminar4.model.RepairTask;
import se.kth.iv1350.seminar4.model.dto.CustomerDTO;
import se.kth.iv1350.seminar4.model.dto.RepairOrderDTO;
import se.kth.iv1350.seminar4.model.util.Amount;
import se.kth.iv1350.seminar4.model.observer.RepairOrderObserver;

/**
 * This is the sole controller for the application. Every request made to the model goes through this class.
 */
public class Controller {
    private final CustomerRegistry customerRegistry;
    private final RepairOrderRegistry repairOrderRegistry;
    private final Printer printer;
    private final List<RepairOrderObserver> observers = new ArrayList<>();
    
    /**
     * Creates a new instance.
     * @param creator The registry creator used to obtain registries.
     * @param printer The printer used by the application.
     */
    public Controller(RegistryCreator creator, Printer printer) {
        this.printer = printer;
        this.customerRegistry = creator.getCustomerRegistry();
        this.repairOrderRegistry = creator.getRepairOrderRegistry();
    }
    
    /**
     * Searches for a customer with the specified phone number.
     * @param phoneNumber The phone number to search for.
     * @return A CustomerDTO containing customer information.
     * @throws CustomerNotFoundException If no customer with the specified phone number exists.
     * @throws DatabaseFailureException If the customer registry cannot be reached.
     */
    public CustomerDTO findCustomer(String phoneNumber)throws CustomerNotFoundException, DatabaseFailureException {
        Customer customer = customerRegistry.findCustomer(phoneNumber);
        return new CustomerDTO(customer);
    }
    
    /**
     * Creates a new repair order for a specific bike and customer.
     * @param problemDescr A description of the problem with the bike.
     * @param phoneNumber The customer's phone number.
     * @param bikeSerialNo The serial number of the bike to be repaired.
     * @throws CustomerNotFoundException If no customer with the specified phone number exists.
     * @throws DatabaseFailureException If the customer registry cannot be reached.
     */
    public void createRepairOrder(String problemDescr, String phoneNumber,String bikeSerialNo)throws CustomerNotFoundException, DatabaseFailureException {
        RepairOrder newOrder = repairOrderRegistry.createRepairOrder(
            problemDescr,
            phoneNumber,
            bikeSerialNo
        );
        
        for (RepairOrderObserver observer : observers) {
            newOrder.addObserver(observer);
        }
    }
    
    /**
    * Retrieves all repair orders in the system as DTOs.
    * @return A list of RepairOrderDTOs.
    */
    public List<RepairOrderDTO> findAllRepairOrders() {
        List<RepairOrder> orders = repairOrderRegistry.findAllRepairOrders();
        List<RepairOrderDTO> dtos = new ArrayList<>();

        for (RepairOrder order : orders) {
            dtos.add(new RepairOrderDTO(order));
        }
        return dtos;
    }
    
    /**
     * Adds a diagnostic result to an existing repair order.
     * @param repairOrderId The ID of the order to update.
     * @param diagTaskResult The description of the result from the diagnosis. 
     */
    public void addDiagnosticResult(String repairOrderId, String diagTaskResult){
        RepairOrder targetOrder = findOrderById(repairOrderId);
        
        if (targetOrder != null){
            targetOrder.addDiagnosticResult(diagTaskResult);
        }
    }
    
    /**
     * Adds a repair task to a repair order.
     * @param repairOrderId The ID of the order to update.
     * @param description Description of the task.
     * @param cost The cost of the specific task.
     */
    public void addRepairTask(String repairOrderId, String description, Amount cost){
        RepairOrder targetOrder = findOrderById(repairOrderId);
        
        if (targetOrder != null){
            RepairTask task = new RepairTask(description, cost);
            targetOrder.addRepairTask(task);
        }
        
    }
    
    /**
     * Search for a repair order through a phone number.
     * @param phoneNumber The customer's phone number
     * @return A DTO of the found order, or null if no order found.
     */
    public RepairOrderDTO findRepairOrder(String phoneNumber){
        RepairOrder targetOrder = repairOrderRegistry.getOrderByPhoneNumber(phoneNumber);
        
        if (targetOrder == null) {
            return null;
        }
        
        return new RepairOrderDTO(targetOrder); 
    }
    
    /**
     * Marks a repair order as accepted. 
     * @param repairOrderId The ID of the order to accept.
     */
    public void acceptRepairOrder(String repairOrderId){
        RepairOrder targetOrder = findOrderById(repairOrderId);
        
        if (targetOrder != null) {
            targetOrder.accept();
        }
    }
    
    /**
     * Marks a repair order as rejected. 
     * @param repairOrderId The ID of the order to reject.
     */
    public void rejectRepairOrder(String repairOrderId){
        RepairOrder targetOrder = findOrderById(repairOrderId);
        
        if (targetOrder != null) {
            targetOrder.reject();
        }
    }
    
    /**
     * Sends the repair order to the printer.
     * @param orderToPrint The repair order to print.
     */
    public void printRepairOrder(RepairOrderDTO orderToPrint){
        printer.printRepairOrder(orderToPrint);
    }
    
    /**
     * Retrieves a repair order by its ID.
     * @param repairOrderId The ID of the order.
     * @return The found repair order, or null if no order found.
     */
    private RepairOrder findOrderById(String repairOrderId){
        return repairOrderRegistry.getOrderByOrderId(repairOrderId);
    }
    
    /**
    * Adds an observer that will be notified when repair orders change.
    * @param observer The observer to add.
    */
    public void addRepairOrderObserver(RepairOrderObserver observer) {
        observers.add(observer);
    }
}
