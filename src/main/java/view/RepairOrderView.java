package view;

import dto.RepairOrderDTO;
import observer.RepairOrderObserver;

/**
 * Observer class that prints updated repair orders to System.out
 */
public class RepairOrderView implements RepairOrderObserver {

    /**
     * Function invoked when a repair order is updated, prints repair order details to System.out
     * 
     * @param repairOrderDTo a DTO representing the repair order that was updated.
     */
    @Override
    public void repairOrderUpdated(RepairOrderDTO repairOrderDTO){
        System.out.println("Repair Order Updated");
        System.out.println("----- Repair Order Details -----");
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
            System.out.println("Cost: " + repairOrderDTO.getDiagnosticReport().getCost()); 
            System.out.println("Estimated Repair time " +  repairOrderDTO.getDiagnosticReport().getWorkDaysRequired() + " days.");
        }
        System.out.println("-------------------------");
    }

}
