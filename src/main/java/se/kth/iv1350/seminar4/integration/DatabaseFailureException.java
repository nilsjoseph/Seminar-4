
package se.kth.iv1350.seminar4.integration;

/**
 * Thrown when the database cannot be reached.
 */
public class DatabaseFailureException extends RuntimeException {
    
    /**
     * Creates a new instance including a message about the failure.
     * @param message A message describing the error.
     */
    public DatabaseFailureException(String message) {
        super(message);
    }
}
