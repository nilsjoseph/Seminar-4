
package se.kth.iv1350.seminar4.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import se.kth.iv1350.seminar4.model.dto.RepairOrderDTO;
import se.kth.iv1350.seminar4.model.observer.RepairOrderObserver;

/**
 * Represents a repair order.
 */
public class RepairOrder {
    private String problemDescr;
    private final String repairOrderId;
    private RepairOrderState state;
    private final Date date;
    private final Customer customer;
    private final Bike bike;
    private String diagnosticResult;
    private List<RepairTask> repairTasks;
    private final List<RepairOrderObserver> observers = new ArrayList<>();
    
     /**
     * Creates a new repair order.
     */
    public RepairOrder(String problemDescr, String repairOrderId, Customer customer, Bike bike) {
        this.problemDescr = problemDescr;
        this.repairOrderId = repairOrderId;
        this.customer = customer;
        this.bike = bike;
        this.repairTasks = new ArrayList<>();
        this.state = RepairOrderState.NewlyCreated;
        this.date = new Date();
    }
    
    /**
     * Adds a diagnostic result to the order.
     * @param diagTaskResult The result to be added.
     */
    public void addDiagnosticResult(String diagTaskResult){
        this.diagnosticResult = diagTaskResult;
        notifyObservers();
    }
    
    /**
     * Adds a repair task to the order's list of tasks.
     * @param task The task to be added.
     */
    public void addRepairTask(RepairTask task){
        this.repairTasks.add(task);
        notifyObservers();
    }
    
    /**
     * Changes the state of the order to Accepted.
     */
    public void accept(){
        this.state = RepairOrderState.Accepted;
        notifyObservers();
    }
    
    /**
     * Changes the state of the order to Rejected.
     */
    public void reject(){
        this.state = RepairOrderState.Rejected;
        notifyObservers();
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
    public Customer getCustomer() {
        return customer;
    }
    
    /**
     * @return The bike of the repair order.
     */
    public Bike getBike() {
        return bike;
    }
    
    /**
     * @return The repair tasks of the repair order.
     */
    public List<RepairTask> getRepairTasks() {
        return new ArrayList<>(repairTasks);
    }
    
    /**
    * Adds an observer that will be notified when the repair order changes.
    * @param observer The observer to add.
    */
    public void addObserver(RepairOrderObserver observer) {
        observers.add(observer);
    }

    /**
    * Notifies all observers that the repair order has changed.
    */
    private void notifyObservers() {
        RepairOrderDTO repairOrder = new RepairOrderDTO(this);

        for (RepairOrderObserver observer : observers) {
            observer.repairOrderUpdated(repairOrder);
        }
    } 
}
