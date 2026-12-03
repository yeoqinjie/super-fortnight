/** Lesson 9: a custom checked exception. */
public class InsufficientFundsException extends Exception {
    private static final long serialVersionUID = 1L;
    private final double shortfall;

    public InsufficientFundsException(double shortfall) {
        super(String.format("Short by $%.2f", shortfall));
        this.shortfall = shortfall;
    }

    public double getShortfall() { return shortfall; }
}
