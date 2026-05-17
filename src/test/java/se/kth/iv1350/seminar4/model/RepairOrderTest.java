
package se.kth.iv1350.seminar4.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import se.kth.iv1350.seminar4.model.util.Amount;

public class RepairOrderTest {
    private RepairOrder order;

    @BeforeEach
    public void setUp() {
        Bike bike = new Bike("Apollo", "Black", "BIKE-001");
        Customer customer = new Customer("Stina Andersson", "0701112233", "stina@mail.com", bike);
        order = new RepairOrder("Puncture on the rear wheel", "ORD-1", customer, bike);
    }
    
    @Test
    public void testAddRepairTask() {
        RepairTask task = new RepairTask("Change wheels", new Amount(300, "SEK"));
        order.addRepairTask(task);
        
        assertEquals(1, order.getRepairTasks().size(), 
            "The repair task list should contain exactly 1 item after adding a task.");
        assertEquals("Change wheels", order.getRepairTasks().get(0).getDescription(), 
            "The added task does not match the expected task description.");
    }
    
    @Test
    public void testAccept() {
        order.accept();
        assertEquals(RepairOrderState.Accepted, order.getState(), 
            "Order state should be changed to 'Accepted' when accept() is called.");
    }
    
    @Test
    public void testReject() {
        order.reject();
        assertEquals(RepairOrderState.Rejected, order.getState(), 
            "Order state should be changed to 'Rejected' when reject() is called.");
    }
}
