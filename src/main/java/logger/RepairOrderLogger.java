package logger;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import dto.RepairOrderDTO;
import observer.RepairOrderObserver;

/**
 * Observer class that writes updated RepairOrders to a file.
 */
public class RepairOrderLogger implements RepairOrderObserver {
    private PrintWriter logStream;

    public RepairOrderLogger(){
        try{
            logStream = new PrintWriter(new FileWriter("RepairOrderLog.txt", true), true);
        } catch (IOException e){
            System.out.println("CANNOT LOG.");
            e.printStackTrace();
        }
    }

    /**
     * Function invoked when a repair order is updated, writes updated repair order information to a log file.
     * 
     * @param repairOrderDTo a DTO representing the repair order that was updated.
     */
    @Override
    public void repairOrderUpdated(RepairOrderDTO repairOrderDTO){
        logStream.println("Repair Order Updated");
        logStream.println("----- Repair Order Details -----");
        logStream.println("Repair Order: " + repairOrderDTO.getId());
        logStream.println("Date: " + repairOrderDTO.getDate());
        logStream.println("Customer: " + repairOrderDTO.getCustomer().getName());
        logStream.println("Email: " + repairOrderDTO.getCustomer().getEmail());
        logStream.println("Phone Number: " + repairOrderDTO.getCustomer().getPhoneNumber());
        logStream.println("Bike: " + repairOrderDTO.getBike().getBrand() + " " + repairOrderDTO.getBike().getModel());
        logStream.println("Description: " + repairOrderDTO.getDescription());
        logStream.println("Status: " + repairOrderDTO.getStatus());
        if (repairOrderDTO.getDiagnosticReport() != null){
            logStream.println("Diagnostic Report: " + repairOrderDTO.getDiagnosticReport().getDescription());
            logStream.println("Cost: " + repairOrderDTO.getDiagnosticReport().getCost()); 
            logStream.println("Estimated Repair time " +  repairOrderDTO.getDiagnosticReport().getWorkDaysRequired() + " days.");
        }
        logStream.println("-------------------------");
    }
    

}
