package dto;


import java.util.*;

/**
 * A data transfer object representing a customer.
 */
public class CustomerDTO {
    private final String name;
    private final String phoneNumber;
    private final String email;
    private final Collection<BikeDTO> bikes;


    public CustomerDTO(String name, String phoneNumber, String email, Collection<BikeDTO> bikes){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.bikes = bikes;
    }

    public Collection<BikeDTO> getBikes() {
        return bikes;
    }
    public String getName() {
        return name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getEmail() {
        return email;
    }
}
