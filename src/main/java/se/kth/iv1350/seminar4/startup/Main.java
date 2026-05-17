
package se.kth.iv1350.seminar4.startup;

import se.kth.iv1350.seminar4.controller.Controller;
import se.kth.iv1350.seminar4.integration.Printer;
import se.kth.iv1350.seminar4.integration.RegistryCreator;
import se.kth.iv1350.seminar4.view.View;
import se.kth.iv1350.seminar4.integration.RepairOrderLogger;
import se.kth.iv1350.seminar4.view.RepairOrderView;

/**
 * Initiates the whole program, includes the main method that starts the application.
 */
public class Main {
    /**
     * The main method that starts the application.
     * @param args The application does not take command line parameters.
     */
    public static void main(String [] args){
        RegistryCreator creator = new RegistryCreator();
        Printer printer = new Printer();
        Controller contr = new Controller(creator, printer);
        View view = new View(contr);
        RepairOrderView repairOrderView = new RepairOrderView();
        RepairOrderLogger repairOrderLogger = new RepairOrderLogger();
        contr.addRepairOrderObserver(repairOrderView);
        contr.addRepairOrderObserver(repairOrderLogger);
        
        view.sampleExecution();
    }
}
