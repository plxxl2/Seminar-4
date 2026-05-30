package model;

import java.util.ArrayList;

/**
 * Represents a registry of customers. Contains a list of customers and methods to retrieve a customer object based on their phone number.
 */
public class CustomerRegistry {
    private ArrayList<Customer> customers = new ArrayList<Customer>();
    public CustomerRegistry() {

        fauxDb();

    }


    /**
     * This method populates the customer registry with data for testing, it generates adds a few costumers aswell as a bike to one of the customers. In a real application this data would likely be fetched from a databse.
     */
    private void fauxDb(){
        customers.add(new Customer("Arne Weise", "0701234567", "arne@weise.se"));
        customers.add(new Customer("James Bond", "070007007", "james.bond@mi6.uk"));
        customers.add(new Customer("Göran Persson", "070123123", "goran.persson@gov.se"));
        customers.add(new Customer("Ulf Kristersson", "123", "ulf.kristersson@gov.se"));
        customers.get(3).addBike(new Bike("Ferrari", "296", "123"));
    }

    /**
     * Retrieves a customer object based on their phone number.
     *
     * @param phoneNumber the phone number of the customer to retrieve.
     * @return the customer object if found, otherwise null.
     * @throws PhoneNumberNotFoundException if no costumer with a matching found number can be found.
     * @throws DatabaseUnreachableException if the database cannot be reached, (in test scenario if phone number is equal to specific hardcoded number).
     */
    public Customer getCustomerByPhoneNumber(String phoneNumber) throws PhoneNumberNotFoundException, DatabaseUnreachableException {
        if (phoneNumber.equals("42069")){
                throw new DatabaseUnreachableException();
        }
        for (Customer customer : customers) {
            if (customer.getPhoneNumber().equals(phoneNumber)) {
                //System.out.println("Customer found: " + customer.getName());
                return customer;
            }
        }
        throw new PhoneNumberNotFoundException(phoneNumber);
    }
}
