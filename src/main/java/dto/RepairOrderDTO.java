package dto;
import java.util.Date;

import dto.*;

/**
 * A data transfer object representing a repair order.
 */
public class RepairOrderDTO {
    private final int id;
    private final Date date;
    private final String costumerDescription;
    private final CustomerDTO customer;
    private final BikeDTO bike;
    private final Status status;
    private final DiagnosticReportDTO diagnosticReport;
    public enum Status {
        New,
        Diagonised,
        Rejected,
        Accepted,
        Completed,
        Paid
    }
    public RepairOrderDTO(int id, BikeDTO bike,String desc, CustomerDTO customer){
        this.date = new Date();
        this.id = id;
        this.bike = bike;
        this.costumerDescription = desc;
        this.customer = customer;
        this.diagnosticReport = null;
        this.status = Status.New;
    }

    public RepairOrderDTO(int id, BikeDTO bike,String desc, DiagnosticReportDTO diagnosticReport, Status status, CustomerDTO customer){
        this.date = new Date();
        this.id = id;
        this.bike = bike;
        this.costumerDescription = desc;
        this.status = status;
        this.diagnosticReport = diagnosticReport;
        this.customer = customer;
    }

    public int getId() {
        return id;
    }
    public BikeDTO getBike() {
        return bike;
    }
    public String getDescription() {
        return costumerDescription;
    }
    public Date getDate() {
        return date;
    }
    public DiagnosticReportDTO getDiagnosticReport() {
        return diagnosticReport;
    }
    public Status getStatus() {
        return status;
    }
    public CustomerDTO getCustomer() {
        return customer;
    }
}
