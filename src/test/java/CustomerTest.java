



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;


import dto.CustomerDTO;
import model.Customer;
import model.Bike;

public class CustomerTest {


    private Customer customer;

    @BeforeEach
    public void resetEnvironment() {
        customer = new Customer("Arne Weise", "0701234567", "arne@weise.se");
    }


    @Test
    public void testConstructor() {
        assertNotEquals(customer, null, "Customer object should not be null after construction.");
    }


    @Test
    public void testAddBike() {
        Bike bike = new Bike("Alfa Romeo", "ABC", "1234");
        customer.addBike(bike);
        assert customer.getBikes().contains(bike);
        assert bike.getCustomer() == customer;
    }

    @Test
    public void testUpdateInfo() {
        customer.setName("James Bond");
        customer.setPhoneNumber("070007007");
        customer.setEmail("james.bond@mi6.uk");

        assertEquals("James Bond", customer.getName());
        assertEquals("070007007", customer.getPhoneNumber());
        assertEquals("james.bond@mi6.uk", customer.getEmail());
    }

    @Test
    public void testRemoveBike() {
        Bike bike = new Bike("Alfa Romeo", "ABC", "1234");
        customer.addBike(bike);
        customer.removeBike(bike);
        assertFalse (customer.getBikes().contains(bike), "Bike should not exist in costumer bike list.");
    }

    @Test
    public void testGetBikes() {
        Bike bike1 = new Bike("Alfa Romeo", "ABC", "1234");
        Bike bike2 = new Bike("Ferrari", "296", "5678");
        customer.addBike(bike1);
        customer.addBike(bike2);
        
        assertEquals(2, customer.getBikes().size(), "Customer should have 2 bikes in their bike list.");
        assertTrue(customer.getBikes().contains(bike1), "Customer's bike list should contain bike1.");
        assertTrue(customer.getBikes().contains(bike2), "Customer's bike list should contain bike2.");

    }

    @Test
    public void testToDTO(){
        CustomerDTO customerDTO = customer.toDTO();
        assertEquals(customer.getName(), customerDTO.getName(), "CustomerDTO name should match Customer name.");
        assertEquals(customer.getPhoneNumber(), customerDTO.getPhoneNumber(), "CustomerDTO phone number should match Customer phone number.");
        assertEquals(customer.getEmail(), customerDTO.getEmail(), "CustomerDTO email should match Customer email.");
        assertEquals(customer.getBikes().size(), customerDTO.getBikes().size(), "CustomerDTO should have the same number of bikes as the Customer.");
    }

    @AfterEach
    public void tearDown() {
        customer = null;
    }
}
