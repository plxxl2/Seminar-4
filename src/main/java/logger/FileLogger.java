package logger;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Prints log messages to file, the log will be in working directory and called "log.txt".
 */
public class FileLogger implements Logger {
    private PrintWriter logStream;



    /**
     * Creates a new instance of the FileLogger, creates a new file if it does not exist, otherwise appends data to existing "log.txt" file
     */
    public FileLogger(){
        try{
            logStream = new PrintWriter(new FileWriter("log.txt", true), true);
        } catch (IOException e){
            System.out.println("CANNOT LOG.");
            e.printStackTrace();
        }
    }


    /**
     * Prints specified string to a line in the log file.
     * 
     * @param message the string that will be printed to the file.
     */
    public void log(String message){
        logStream.println(message);
    }
}
