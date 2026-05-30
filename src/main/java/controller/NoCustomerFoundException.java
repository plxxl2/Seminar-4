package controller;

/**
 * This exception is thrown by the controller class when searching for a costumer by phone number if it recieves a PhoneNumberNotFoundException or DatabaseUnreachableException
 */
public class NoCustomerFoundException extends Exception {
    public NoCustomerFoundException(String message) {
        super("Customer could not be found. " + message);
    }

}
