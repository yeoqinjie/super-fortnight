package sg.lsbf.bank;

/** Lesson 7: money held as whole cents, so there are no floating-point errors. */
public class Money {
    private final long cents;

    public Money(long cents) {
        this.cents = cents;
    }

    public static Money ofDollars(long dollars, int cents) {
        return new Money(dollars * 100 + cents);
    }

    public Money plus(Money other) {
        return new Money(cents + other.cents);
    }

    // Overloaded: multiply by a whole number, or by a rate (rounded to the nearest cent)
    public Money times(int n) {
        return new Money(cents * n);
    }

    public Money times(double rate) {
        return new Money(Math.round(cents * rate));
    }

    public long getCents() {
        return cents;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Money m && m.cents == cents;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(cents);
    }

    @Override
    public String toString() {
        return String.format("$%d.%02d", cents / 100, cents % 100);
    }
}
