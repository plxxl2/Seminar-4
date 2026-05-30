package logger;


/**
 *  Prints log messages to System.out
 */
public class ConsoleLogger implements Logger{


    /**
     * Prints specified string to System.out
     * 
     * @param message the message to be printed.
     */
    @Override
    public void log(String message){
        System.out.println(message);
    }

}
