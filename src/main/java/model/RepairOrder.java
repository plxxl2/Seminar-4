package model;
import java.util.*;

import dto.*;
import dto.RepairOrderDTO.Status;
import observer.RepairOrderObserver;

/**
* Represents a repair order for a bike. Contains information about the customer, the bike, the description of the problem, the diagnostic report, and the status of the repair order.
*/

public class RepairOrder {
    private final int id;
    private final Date date;
    private final String costumerDescription;
    private final Bike bike;
    private final Customer customer;
    private Status status;
    private DiagnosticReportDTO diagnosticReport;
    private List<RepairOrderObserver> repairOrderObservers = new ArrayList<>();

    public RepairOrder(int id, Bike bike,String desc, Customer customer){
        this.id = id;
        this.date = new Date();
        this.costumerDescription = desc;
        this.bike = bike;
        this.customer = customer;
        this.status = null;
    }

    /**
     * Returns the ID of the repair order.
     * 
     * @return the ID of the repair order.
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the bike object associated with the repair order.
     * 
     * @return the bike object associated with the repair order.
     */
    public Bike getBike() {
        return bike;
    }

    /**
     * Returns the description of the repair order.
     * 
     * @return the description of the repair order.
     */
    public String getDescription() {
        return costumerDescription;
    }

    /**
     * Returns the date when the repair order was created.
     * 
     * @return the date when the repair order was created.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Adds a diagnostic report object to the repair order and updates the status to "Diagonised".
     * 
     * @param diagnosticReport the diagnostic report object to be added to the repair order.
     */
    public void addDiagnosticReport(DiagnosticReportDTO diagnosticReport) {
        this.diagnosticReport = diagnosticReport;
        setStatus(Status.Diagonised);
    }

    /**
     * notifies Observers of the information of repair order
     */
    private void notifyObservers(){
        for (RepairOrderObserver obs : repairOrderObservers){
            obs.repairOrderUpdated(this.toDTO());
        }
    }

    /**
     * adds a repairorderobserver to notify
     * @param obs the observer to notify
     */
    public void addRepairOrderObserver(RepairOrderObserver obs){
        repairOrderObservers.add(obs);
    }

    /**
     * Returns the diagnostic report object associated with the repair order.
     * 
     * @return the diagnostic report object associated with the repair order.
     */
    public DiagnosticReportDTO getDiagnosticReport() {
        return diagnosticReport;
    }

    /**
     * Returns the status of the repair order.
     * 
     * @return the status of the repair order.
     */
    public Status getStatus() {
        return status;
    }

    /**
     * Sets the status of the repair order. If the updated status is "New" or"Diagonosed" , notifies observers. 
     * (Probably should also notify when status set to  "Accepted" or "Complete", to notify technichian to start repairs, and to notify customer through receptionist that repair is complete, but these events are outside of Basic Flow)
     * 
     * @param status the new status of the repair order.
     */
    public void setStatus(Status status) {
        this.status = status;
        if (this.status == Status.New | this.status == Status.Diagonised){
                  notifyObservers();
        }
  
    }

    /**
     * Returns the customer object associated with the repair order.
     * 
     * @return the customer object associated with the repair order.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Converts the repair order object to a RepairOrderDTO object and returns it.
     * 
     * @return the RepairOrderDTO object representing the repair order.
     */
    public RepairOrderDTO toDTO() {
        return new RepairOrderDTO(this.id, new BikeDTO(this.bike.getBrand(), this.bike.getModel(), this.bike.getSerialNumber()), this.costumerDescription, this.diagnosticReport, this.status, this.customer.toDTO());
    }
    
}
