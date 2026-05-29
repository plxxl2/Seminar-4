package dto;

import java.util.Date;

/**
 * A data transfer object representing a diagnostic report.
 */
public class DiagnosticReportDTO {
    private final Date date;
    private final String description;
    private final int cost;
    private final int workDaysRequired;

    public DiagnosticReportDTO(String description, int cost, int workDaysRequired) {
        this.date = new Date();
        this.description = description;
        this.cost = cost;
        this.workDaysRequired = workDaysRequired;
    }
    
    public Date getDate() {
        return date;
    }
    public String getDescription() {
        return description;
    }
    public int getCost() {
        return cost;
    }
    public int getWorkDaysRequired() {
        return workDaysRequired;
    }
}
