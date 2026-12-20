package integration;

import dto.RepairOrderDTO;
import java.util.Date;

/**
 * A class for printing repair order details.
 */
public class Printer {

    /**
     * Prints the details of a repair order to the console in a readable format.
     * 
     * @param repairOrderDTO the RepairOrderDTO object containing the details of the repair order to be printed.
     */
    public static void printRepairOrder(RepairOrderDTO repairOrderDTO) {
        System.out.println("\n----- Repair Order Details -----");
        System.out.println("Repair Order: " + repairOrderDTO.getId());
        System.out.println("Date: " + repairOrderDTO.getDate());
        System.out.println("Customer: " + repairOrderDTO.getCustomer().getName());
        System.out.println("Email: " + repairOrderDTO.getCustomer().getEmail());
        System.out.println("Phone Number: " + repairOrderDTO.getCustomer().getPhoneNumber());
        System.out.println("Bike: " + repairOrderDTO.getBike().getBrand() + " " + repairOrderDTO.getBike().getModel());
        System.out.println("Description: " + repairOrderDTO.getDescription());
        System.out.println("Status: " + repairOrderDTO.getStatus());
        if (repairOrderDTO.getDiagnosticReport() != null){
            System.out.println("Diagnostic Report: " + repairOrderDTO.getDiagnosticReport().getDescription());
            for (int i = 0; i < repairOrderDTO.getDiagnosticReport().getRepairTasks().size(); i++) {
                System.out.println("Repair Task " + (i + 1) + ": " + repairOrderDTO.getDiagnosticReport().getRepairTasks().get(i).getDescription() + " with cost: " + repairOrderDTO.getDiagnosticReport().getRepairTasks().get(i).getCost());
            }
            System.out.println("Total Cost: " + repairOrderDTO.getDiagnosticReport().getCost()); 
            System.out.println("Repair estimated completion: " + new Date(repairOrderDTO.getDate().getTime() + repairOrderDTO.getDiagnosticReport().getWorkDaysRequired() * 24 * 3600 * 1000)); // Multiply by milliseconds, seconds in an hour, hours in a day
        }
        System.out.println("-------------------------");
    }

}
