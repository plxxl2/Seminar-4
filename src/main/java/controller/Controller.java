package controller;

import java.rmi.UnexpectedException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import dto.*;
import dto.RepairOrderDTO.Status;
import integration.Printer;
import model.*;
import observer.RepairOrderObserver;
import logger.*;

/**
 * The Controller class serves as the intermediary between the view and the model in the application. 
 * It handles user input, interacts with the model to retrieve and manipulate data, and updates the view accordingly. 
 * The Controller class contains methods for fetching customer information, creating repair orders, adding diagnostic reports, updating repair order status, and printing repair order details.
 */
public class Controller {
    private CustomerRegistry customerRegistry;
    private RepairOrderRegistry repairOrderRegistry;
    private RepairOrder fetchedRepairOrder;
    private Customer fetchedCustomer;
    private Logger logger;
    private List<RepairOrderObserver> repairOrderObservers = new ArrayList<>();
    
    public Controller(CustomerRegistry customerRegistry, RepairOrderRegistry repairOrderRegistry) {
        this.customerRegistry = customerRegistry;
        this.repairOrderRegistry = repairOrderRegistry;
    }

    /**
     * Sets exception logger for this class.
     * @param logger the new logger.
     */
    public void setLogger(Logger logger){
        this.logger = logger;
    }

    /**
     * Fetches the customer information based on the provided phone number and returns it as a CustomerDTO object.
     * 
     * @param phoneNumber the phone number of the customer whose information is to be fetched.
     * @return a CustomerDTO object containing the information of the fetched customer.
     * @throws NoCustomerFoundException if no customer can be retrieved.
     * @throws UnexpectedException if an unhandled exception occurs.
     */
    public CustomerDTO getCustomerInfo(String phoneNumber) throws NoCustomerFoundException, UnexpectedException {
        try{
            fetchedCustomer = customerRegistry.getCustomerByPhoneNumber(phoneNumber);
            return fetchedCustomer.toDTO();
        } catch (PhoneNumberNotFoundException exc) {
            //System.out.println(exc.getMessage());
            logger.log(new Date() + ": " + exc.getMessage());
            throw new NoCustomerFoundException(exc.getMessage());
        } catch (DatabaseUnreachableException exc){
            //System.out.println(exc.getMessage());
            logger.log(new Date() + ": " + exc.getMessage());
            throw new NoCustomerFoundException(exc.getMessage());
        } catch (Exception exc){
            System.out.println("Unhandled Exception Occured");
            logger.log(new Date() + ": UNHANDLED EXCEPTION TYPE " + exc.getClass() + " Message: " +exc.getMessage());
            throw new UnexpectedException("Unhandled Exception type " + exc.getClass(), exc);
        }
    }
    
    /**
     * adds a repair order observer to the list of observers
     * @param obs the observer to be added.
     */
    public void addRepairOrderObserver(RepairOrderObserver obs){
        repairOrderObservers.add(obs);
    }

    /**
     * Creates a new repair order for the currently fetched customer, adds all repairorder observers to the newly created repair order, and sets the status to "New" and returns it as a RepairOrderDTO object.
     * 
     * 
     * @param bikeIndex the index of the bike in the customers list of bikes for which to create a repair order.
     * @param description a description of the bikes problems.
     * @return a RepairOrderDTO object containg the same data as the created repair order.
     */
    public RepairOrderDTO createRepairOrder(int bikeIndex, String description) {
        RepairOrder repairOrder = repairOrderRegistry.createRepairOrder(fetchedCustomer.getBikes().get(bikeIndex), description, fetchedCustomer);
        for (RepairOrderObserver obs : repairOrderObservers){
            repairOrder.addRepairOrderObserver(obs);
        }
        repairOrder.setStatus(Status.New);
        return repairOrder.toDTO();
    }

    /**
     * Adds a diagnostic report to the currently fetched repair order.
     * 
     * @param diagnosticReport the diagnostic report to be added to the currently fetched repair order.
     */
    public void addDiagnosticReport(DiagnosticReportDTO diagnosticReport) {
        fetchedRepairOrder.addDiagnosticReport(diagnosticReport);
    }

    /**
     * Adds a diagnostic report to a repair order specified by its ID.
     * 
     * @param repairOrderId the ID of the repair order to which to add the diagnostic report.
     * @param diagnosticReport the diagnostic report to be added.
     */
    public void addDiagnosticReport(int repairOrderId, DiagnosticReportDTO diagnosticReport) {
        fetchedRepairOrder = repairOrderRegistry.getRepairOrderById(repairOrderId);
        addDiagnosticReport(diagnosticReport);
    }

    /**
     * Retrieves a repair order based on its ID and returns a RepairOrderDTO object with the same data.
     * 
     * @param id the ID of the repair order to retrieve.
     * @return a RepairOrderDTO object containing the data of the retrieved repair order.
     */
    public RepairOrderDTO getRepairOrderById(int id) {
        fetchedRepairOrder = repairOrderRegistry.getRepairOrderById(id);
        return fetchedRepairOrder.toDTO();
    }
    /**
     * Updates the status of a repair order to the provided status.
     * 
     * @param repairOrder the repair order whose status is to be updated.
     * @param status the new status for the repair order.
     */
    public void updateRepairOrderStatus(RepairOrder repairOrder, Status status) {
        repairOrder.setStatus(status);
    }

    /**
     * Updates the status of the repair order matching the ID of the provided RepairOrderDTO object to the providd status and returns a RepairOrderDTO object with the updated data.
     * 
     * @param repairOrderDTO the repair order DTO whose matching repair order's status is to be updated.
     * @param status the new status for the repair order.
     * @return a RepairOrderDTO object containing the updated data of the repair order.
     */
    public RepairOrderDTO updateRepairOrderStatus(RepairOrderDTO repairOrderDTO, Status status) {
        RepairOrder ro = repairOrderRegistry.getRepairOrderById(repairOrderDTO.getId());
        ro.setStatus(status);
        return ro.toDTO();
    }

    /**
     * Prints the details of a repair order DTO using the Printer class.
     * 
     * @param repairOrderDTO the repair order DTO whose details are to be printed.
     */
    public void printRepairOrder(RepairOrderDTO repairOrderDTO) {
        Printer.printRepairOrder(repairOrderDTO);
    }
    




}
