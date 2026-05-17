
package se.kth.iv1350.seminar4.model.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

/**
 * Writes log messages to a file.
 */
public class FileLogger {
    private static final String LOG_FILE_NAME = "repair-log.txt";
    private PrintWriter logStream;

    /**
     * Creates a new logger instance.
     */
    public FileLogger() {
        try {
            logStream = new PrintWriter(new FileWriter(LOG_FILE_NAME), true);
        } catch (IOException ioe) {
            System.out.println("Could not create logger.");
        }
    }

    /**
     * Writes an exception message to the log file.
     * @param exception The exception to log.
     */
    public void logException(Exception exception) {
        if (logStream == null) {
            return;
        }
        
        logStream.println(LocalDateTime.now());
        logStream.println(exception.getMessage());
        logStream.println();
    }
}
