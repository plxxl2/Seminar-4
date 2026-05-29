package dto;


/**
 * A data transfer object representing a bike. Contains information about the brand, model, and serial number of the bike.
 * Note: The customer field has been commented out to avoid circular references between the BikeDTO and CustomerDTO classes. Instead the customer information is included in the RepairOrderDTO class instead.
 */
public class BikeDTO {
    private final String brand;
    private final String model;
    private final String serialNumber;
    //private final CustomerDTO customer;
    /*public BikeDTO(String brand, String model, String serialNumber, CustomerDTO customer) {
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.customer = customer;
    }*/

    public BikeDTO(String brand, String model, String serialNumber) {
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
    }
    
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public String getSerialNumber() {
        return serialNumber;
    }
}

