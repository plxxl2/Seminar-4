package model;


/**
 * This exception is thrown if the CustomerRegistry cannot reach the database, as a simulation it is thrown if the searched phonenumber is a specific hardcoded phonenumber.
 */
public class DatabaseUnreachableException extends Exception {
    public DatabaseUnreachableException() {
        super("Database could not be reached.");
    }

}
