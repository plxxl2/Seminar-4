package model;


import java.util.*;
import dto.*;

/**
 * Represents a customer. Contains information about the customer's name, phone number, email, and the bikes they own.
 */
public class Customer {
    private String name;
    private String phoneNumber;
    private String email;
    private ArrayList<Bike> bikes = new ArrayList<>();

    public Customer(String name, String phoneNumber, String email){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    /**
     * Adds a bike object to the customer's list of bikes and sets the customer as the owner of the bike.
     * 
     * @param bike the bike to be added to the customer's list of bikes.
     */
    public void addBike(Bike bike){
        bikes.add(bike);
        bike.setCustomer(this);
    }

    /**
     * Removes a bike object from the customer's list of bikes.
     * 
     * @param bike the bike to be removed from the customer's list of bikes.
     */
    public void removeBike(Bike bike){
        bikes.remove(bike);
    }

    /**
     * Returns the list of bikes owned by the customer.
     * 
     * @return the list of bikes owned by the customer.
     */
    public ArrayList<Bike> getBikes() {
        return bikes;
    }

    /**
     * Returns the name of the customer.
     * 
     * @return the name of the customer.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the phone number of the customer.
     * 
     * @return the phone number of the customer.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Returns the email of the customer.
     * 
     * @return the email of the customer.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Converts the customer object to a CustomerDTO object and returns it.
     * 
     * @return the CustomerDTO object representing the customer.
     */
    public CustomerDTO toDTO() {
        ArrayList<BikeDTO> bikeDTOs = new ArrayList<>();
        for (Bike bike : bikes) {
            bikeDTOs.add(bike.toDTO());
        }
        CustomerDTO customerDTO = new CustomerDTO(name, phoneNumber, email, bikeDTOs);
        return customerDTO;
    }

    /**
     * Sets the name of the customer to the provided name.
     * 
     * @param name the new name for the customer.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the phone number of the customer to the provided phone number.
     * 
     * @param phoneNumber the new phone number for the customer.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Sets the email of the customer to the provided email.
     * 
     * @param email the new email for the customer.
     */
    public void setEmail(String email) {
        this.email = email;
    }
}
