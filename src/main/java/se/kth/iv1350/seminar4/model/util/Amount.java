
package se.kth.iv1350.seminar4.model.util;

/**
 * Represents an amount of money in a specific currency.
 */
public class Amount {
    private final double value;
    private final String currency;
    
    /**
     * Creates a new instance.
     * @param value The numerical value of the amount.
     * @param currency The currency (e.g., "SEK").
     */
    public Amount(double value, String currency) {
        this.value = value;
        this.currency = currency;
    }
    
    /**
     * @return The numerical value.
     */
    public double getValue() {
        return value;
    }
    
    /**
     * 
     * @return 
     */
    @Override
    public String toString(){
        return value + " " + currency;
    }
}
