package model;

/**
 * This exception is thrown by CustomerRegistry if it cannot find a costumer with a phone number matching the search term.
 */
public class PhoneNumberNotFoundException extends Exception {
    public PhoneNumberNotFoundException(String message) {
        super("No customer exists with phone number: " + message);
    }

}
