



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import model.Customer;
import model.CustomerRegistry;
import model.DatabaseUnreachableException;
import model.PhoneNumberNotFoundException;

public class CustomerRegistryTest {


    private CustomerRegistry customerRegistry;

    @BeforeEach
    public void resetEnvironment() {
        customerRegistry = new CustomerRegistry();

        // Currently creating a customer registry also populates it with example data.
    }



    @Test
    public void testGetCustomerByPhoneNumber() throws PhoneNumberNotFoundException, DatabaseUnreachableException {
        Customer customer = customerRegistry.getCustomerByPhoneNumber("0701234567");

        assertNotNull(customer, "Customer should not be null when a valid phone number is provided.");
        assertEquals("Arne Weise", customer.getName(), "Customer name should match the expected value.");
        assertEquals("arne@weise.se", customer.getEmail(), "Customer email should match the expected value.");
    }

    @Test
    public void testGetCustomerByPhoneNumberNonExistent() throws PhoneNumberNotFoundException, DatabaseUnreachableException {
        Customer customer = customerRegistry.getCustomerByPhoneNumber("0000000000");
        assertNull(customer, "Customer should be null when a non-existent phone number is provided.");
    }

    @AfterEach
    public void tearDown() {
        customerRegistry = null;
    }
}
