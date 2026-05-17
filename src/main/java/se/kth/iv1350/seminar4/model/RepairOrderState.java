
package se.kth.iv1350.seminar4.model;

/**
 * Represents the different states of a repair order. 
 */
public enum RepairOrderState {
    NewlyCreated,
    ReadyForApproval,
    Rejected,
    Accepted,
    Completed,
    Payed
}
