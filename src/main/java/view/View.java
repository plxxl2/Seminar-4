package view;

import java.util.*;
import controller.Controller;
import controller.NoCustomerFoundException;
import dto.*;
import dto.RepairOrderDTO.Status;
import logger.*;
/**
 * A class representing the view for the repair shop management system.

*/
public class View {
    private enum Role {
        Undefined,
        Receptionist,
        Technician
    }
    private enum State {
        ChooseRole,
        ReceptionistMenu,
        ReceiptionistBrowsingCustomer,
        TechnicianMenu
    }
    static Scanner myScanner;
    static Role role = Role.Undefined;
    static State state = State.ChooseRole;
    Controller controller;

    private Logger logger;



    public View(Controller controller) {
        this.controller = controller;
        myScanner = new Scanner(System.in);
        //System.out.println("View created");


    }

    public void setLogger(Logger logger){
        this.logger = logger;
    }

    /**
     * A hardcoded test method that simulates the basic flow outlined in the repair shop scenario.
     */
    public void hardcodedTest() {
        // 1. Customer Arrives
        String phoneNumber = "123"; 
        // 2. Greet Customer and Ask for Phone Number
        // 3. Customer Phone Number
        System.out.println("Receptionist greets Customer and asks for phone number, is given \""+ phoneNumber + "\".");
        // 4. Search for Customer Information
        System.out.println("Receptionist searches for customer information with the given phone number.");
        // 5. System Searches for Customer Information
        try{
            CustomerDTO customer = controller.getCustomerInfo(phoneNumber);
            System.out.println("Customer name: " + customer.getName());
            System.out.println("Customer phone number: " + customer.getPhoneNumber());
            System.out.println("Customer email: " + customer.getEmail());
            ArrayList<BikeDTO> bikes = (ArrayList<BikeDTO>) customer.getBikes();
            for (BikeDTO bike : bikes) {
                System.out.println("Bike: " + bike.getBrand() + " " + bike.getModel() + " SN: " + bike.getSerialNumber());
            }
        } catch (NoCustomerFoundException exc) {
            System.out.println(exc.getMessage());
            logger.log(new Date() + ": "+ exc.getMessage());
            return;
        } catch (Exception exc){
            System.out.println("Unexpected exception occured.");
            exc.printStackTrace();
            logger.log(new Date() + ": " + exc.getMessage());
        }
        // 6. (Above) System presents Customer Information to Receptionist



        // 7. Receptionist Confirms Information with Customer
        // 8. Customer Confirms Information is Correct
        System.out.println("Customer confirms information is correct.");
        int indexOfBike = 0;
        // 9. Receptionist asks for problem.
        System.out.println("Receptionist creates a repair order for the bike.");
        System.out.println("The description given is: \"The bike has no front wheel\"");
        // 10. Receptionist enters description.
        // 11. System creates order.
        RepairOrderDTO newRepairOrder = controller.createRepairOrder(indexOfBike, "The bike has no front wheel");
        System.out.println("Repair order created with ID: " + newRepairOrder.getId() + " for bike: " + newRepairOrder.getBike().getBrand() + " " + newRepairOrder.getBike().getModel() + " with description: \"" + newRepairOrder.getDescription() + "\"");
        // 12. Customer waits.

        // 13. Technician retrieves repair order.
        RepairOrderDTO techRepairOrder = controller.getRepairOrderById(1);
        // 14. System presents repair order.
        System.out.println("Technician retrieves repair order with ID: " + techRepairOrder.getId() + " for bike: " + techRepairOrder.getBike().getBrand() + " " + techRepairOrder.getBike().getModel() + " with description: \"" + techRepairOrder.getDescription() + "\"");
        // 15. Technicaton performs diagnostic.
        System.out.println("Technician adds a diagnostic report to the repair order.");
        // 16. Techniation creates diag report and repair tasks.
        DiagnosticReportDTO diagnosticReport = new DiagnosticReportDTO("The front wheel is missing", 3);
        diagnosticReport.addRepairTask("Replace front wheel", 7999);
        // 17. System updates repair order with diag report.
        controller.addDiagnosticReport(techRepairOrder.getId(), diagnosticReport);
        // 18. Receptionist updates customer with diag report.
        System.out.println("Receptionist receives updated repair order.");
        RepairOrderDTO updatedRepairOrder = controller.getRepairOrderById(1);
        System.out.println("The updated repair order with ID: " + updatedRepairOrder.getId() + " for bike: " + updatedRepairOrder.getBike().getBrand() + " " + updatedRepairOrder.getBike().getModel() + " with description: \"" + updatedRepairOrder.getDescription() + "\"");
        System.out.println("Diagnostic report: \"" + updatedRepairOrder.getDiagnosticReport().getDescription() + "\" with  cost: " + updatedRepairOrder.getDiagnosticReport().getCost());
        // 19. Customer accepts diag report and approves repair order.
        System.out.println("Customer approves the repair order and receptionist updates the status to Accepted.");
        // 20. Receptionist updates repair order status to Accepted.
        updatedRepairOrder = controller.updateRepairOrderStatus(updatedRepairOrder, Status.Accepted);
        System.out.println("The updated repair order with ID: " + updatedRepairOrder.getId() + " for bike: " + updatedRepairOrder.getBike().getBrand() + " " + updatedRepairOrder.getBike().getModel() + " with description: \"" + updatedRepairOrder.getDescription() + "\" with status: " + updatedRepairOrder.getStatus());
        System.out.println("Receptionist prints the repair order.");
        // 21. System prints repair order
        controller.printRepairOrder(updatedRepairOrder);
        // 22. Receptionist gives printed repair order to customer.
        // 23. Customer leaves.
    }
        


    /* Code for actually functioning command line interface, waste of time and not what asked for?
    public void doSomething() {
        printInstructions(role);
    }


    public void printInstructions(Role role){
        if (role == Role.Undefined) {
            printChooseRoleInstructions();
        } else if (role == Role.Receptionist) {
            printReceptionistInstructions();
        } else if (role == Role.Technician) {
            printTechnicianInstructions();
        }
    }
    public void printChooseRoleInstructions() {
        System.out.println("Please choose your role:");
        System.out.println("1. Receiptionist");
        System.out.println("2. Technician");
        String input = myScanner.nextLine();
        if (input.equals("1")) {
            role = Role.Receptionist;
        } else if (input.equals("2")) {
            role = Role.Technician;
        } else {
            System.out.println("Invalid input, please try again.");
            printChooseRoleInstructions();
        }
    }
    public void printReceptionistInstructions() {
        if (state == State.ReceptionistMenu) {
            System.out.println("You are a receptionist. Please choose an option:");
            System.out.println("0. Logout");
            System.out.println("1. Search for Customer by phone number");
            System.out.println("2. View all bikes");
            System.out.println("3. View all customers");
            
        } else if (state == State.ReceiptionistBrowsingCustomer) {

        }
        String input = myScanner.nextLine();

        if (input.equals("0")) {
            state = State.ChooseRole;
            role = Role.Undefined;
        } else if (input.equals("1")) {
            System.out.println("Please enter the phone number of the customer:");
            String phoneNumber = myScanner.nextLine();
            Customer customer = controller.getCustomerInfo(phoneNumber);
            if (customer != null) {
                System.out.println("Customer name: " + customer.getName());
                System.out.println("Customer phone number: " + customer.getPhoneNumber());
                System.out.println("Customer email: " + customer.getEmail());

                //System.out.print("Customer bikes: " + customer.getBikes());
                for (Bike bike : customer.getBikes()) {
                    System.out.println("Bike: " + bike.getBrand() + " " + bike.getModel() + " SN: " + bike.getSerialNumber());
                }
                state = State.ReceiptionistBrowsingCustomer;
            } else {
                System.out.println("Customer not found.");
            }
        }
    }
    public void printTechnicianInstructions() {
        System.out.println("You are a technician. Please choose an option:");
        System.out.println("0. Logout");
        System.out.println("1. Repair a bike");
        System.out.println("2. View all bikes");
        System.out.println("3. View all customers");
        String input = myScanner.nextLine();
        if (input.equals("0")) {
            role = Role.Undefined;
        }
    }


     */
}
