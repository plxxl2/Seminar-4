package model;

import dto.*;

/**
 * Represents a bike. Contains information about the brand, model, serial number, and the customer who owns the bike.
 */
public class Bike{
    private final String brand;
    private final String model;
    private final String serialNumber;
    private Customer customer;

    public Bike(String brand, String model, String serialNumber, Customer customer) {
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.customer = customer;
    }

    public Bike(String brand, String model, String serialNumber) {
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.customer = null;
    }

    /**
     * Returns the brand of the bike.
     * 
     * @return the brand of the bike.
     */
    public String getBrand() {
        return brand;
    }
    
    /**
     * Returns the model of the bike.
     * 
     * @return the model of the bike.
     */
    public String getModel() {
        return model;
    }

    /**
     * Returns the serial number of the bike.
     * 
     * @return the serial number of the bike.
     */
    public String getSerialNumber() {
        return serialNumber;
    }

    /**
     * Returns the customer who owns the bike.
     * 
     * @return the customer who owns the bike.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Converts the bike object to a BikeDTO object and returns it.
     * 
     * @return the BikeDTO object representing the bike.
     */
    public BikeDTO toDTO() {
        return new BikeDTO(brand, model, serialNumber);
    }

    /**
     * Sets the customer who owns the bike.
     * 
     * @param customer the new customer who owns the bike.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
}

