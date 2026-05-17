
package se.kth.iv1350.seminar4.integration;

/**
 * Responsible for instantiating all registries.
 */
public class RegistryCreator {
    private CustomerRegistry customerRegistry;
    private RepairOrderRegistry repairOrderRegistry;
    
    /**
     * Creates all registry instances used in the system.
     */
    public RegistryCreator() {
        customerRegistry = new CustomerRegistry();
        repairOrderRegistry = new RepairOrderRegistry(customerRegistry);
    }
    
    /**
     * Get the customer registry.
     * @return The customer registry.
     */
    public CustomerRegistry getCustomerRegistry() {
        return customerRegistry;
    }
    
    /**
     * Get the repair order registry.
     * @return The repair order registry.
     */
    public RepairOrderRegistry getRepairOrderRegistry() {
        return repairOrderRegistry;
    }
}
