package dto;

import java.util.ArrayList;
import java.util.Date;


/**
 * A data transfer object representing a diagnostic report.
 */
public class DiagnosticReportDTO {
    private final Date date;
    private final String description;
    //private final int cost;
    private final int workDaysRequired;
    private ArrayList<RepairTaskDTO> repairTasks = new ArrayList<>();

    /* 
    public DiagnosticReportDTO(String description, int cost, int workDaysRequired) {
        this.date = new Date();
        this.description = description;
        this.cost = cost;
        this.workDaysRequired = workDaysRequired;
    }
    */

        public DiagnosticReportDTO(String description, int workDaysRequired) {
        this.date = new Date();
        this.description = description;
        this.workDaysRequired = workDaysRequired;
    }
    
    public Date getDate() {
        return date;
    }
    public String getDescription() {
        return description;
    }
    public int getCost() {
        int tot = 0;
        for (RepairTaskDTO task : repairTasks) {
            tot += task.getCost();
        }
        return tot;
    }
    public int getWorkDaysRequired() {
        return workDaysRequired;
    }

    public void addRepairTask(String description, int cost) {
        repairTasks.add(new RepairTaskDTO(description, cost));
    }

    public ArrayList<RepairTaskDTO> getRepairTasks() {
        return repairTasks;
    }
}
