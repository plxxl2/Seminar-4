package repairbike;

import view.*;
import controller.*;
import model.RepairOrderRegistry;
import model.CustomerRegistry;
import logger.*;

public class Repairbike {


    /**
     * The main method serves as the entry point of the application. It initializes the necessary components such as the CustomerRegistry, RepairOrderRegistry, Controller, and View. 
     * It then calls the HardcodedTest method of the View class to demonstrate the functionality of the application.
     * 
     * @param args the command line arguments passed to the application (not used in this implementation).
     */
    public static void main(String[] args) {
        //System.out.println("Hello world!");
        Logger myLogger = new FileLogger();
        CustomerRegistry customerRegistry = new CustomerRegistry();

        
        RepairOrderRegistry repairOrderRegistry = new RepairOrderRegistry();

        Controller controller = new Controller(customerRegistry, repairOrderRegistry);
        controller.setLogger(myLogger);
        RepairOrderView repairOrderView = new RepairOrderView();
        RepairOrderLogger repairOrderLogger = new RepairOrderLogger();
        controller.addRepairOrderObserver(repairOrderView);
        controller.addRepairOrderObserver(repairOrderLogger);
        View view = new View(controller);
        

        view.setLogger(myLogger);
        view.hardcodedTest();
        
    }
}
