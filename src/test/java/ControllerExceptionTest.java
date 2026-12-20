



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controller.Controller;
import controller.NoCustomerFoundException;
import dto.CustomerDTO;

import org.junit.jupiter.api.AfterEach;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import logger.*;

import model.Customer;
import model.CustomerRegistry;
import model.DatabaseUnreachableException;
import model.PhoneNumberNotFoundException;
import model.RepairOrderRegistry;

public class ControllerExceptionTest {


    private CustomerRegistry customerRegistry;
    private RepairOrderRegistry repairOrderRegistry;
    private Controller controller;



    /**
     * Resets Environment. The controller needs a a CustomerRegistry to attempt to fetch data from, aswell as a logger for logging errors, however during test ConsoleLogger is used instead of normal FileLogger. 
     * Alternatively null check could be implemented for the logger in the controller class before trying to log errors.
     */
    @BeforeEach
    public void resetEnvironment() {
        customerRegistry = new CustomerRegistry();
        controller = new Controller(customerRegistry, null);
        Logger logger = new ConsoleLogger();
        controller.setLogger(logger);
        // Currently creating a customer registry also populates it with example data.
    }



    @Test
    public void testNoCustomerFoundNoMatchingNumber() throws NoCustomerFoundException {
        String phoneNumber = "1234";
        try{
            CustomerDTO customerDTO = controller.getCustomerInfo(phoneNumber);
            fail("Expected NoCustomerFoundException to be thrown, but no exception was thrown.");
        } catch (NoCustomerFoundException exc){
            assertEquals("Customer could not be found. No customer exists with phone number: 1234", exc.getMessage(), "Wrong message" );
            
        } catch (Exception exc){
            assertTrue(false,"Unexpected exception occured. Exception Type: " + exc.getClass());
        }
    }


    @Test
    public void testNoCustomerFoundUnreachableDatabse() throws NoCustomerFoundException {
        String phoneNumber = "42069";
        try{
            CustomerDTO customerDTO = controller.getCustomerInfo(phoneNumber);
            fail("Expected NoCustomerFoundException to be thrown, but no exception was thrown.");
        } catch (NoCustomerFoundException exc){
            assertEquals("Customer could not be found. Database could not be reached.", exc.getMessage(), "Wrong message" );
            
        } catch (Exception exc){
            assertTrue(false,"Unexpected exception occured. Exception Type: " + exc.getClass());
        }
    }


    @Test
    public void testNoErrorIfCustomerFound() throws NoCustomerFoundException{
        String phoneNumber = "123";
        try{
            CustomerDTO customerDTO = controller.getCustomerInfo(phoneNumber);
            assertTrue(true);
        } catch (Exception exc){
            assertTrue(false,"Unexpected exception occured. Exception Type: " + exc.getClass());
        }
        
    }
   

    @AfterEach
    public void tearDown() {
        customerRegistry = null;
        controller = null;
    }
}
