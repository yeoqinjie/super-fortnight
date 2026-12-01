package sg.lsbf.app;

import sg.lsbf.bank.Money;

public class MoneyDemo {
    public static void main(String[] args) {
        Money a = Money.ofDollars(19, 90);
        Money b = Money.ofDollars(0, 30);
        System.out.println(a.plus(b));            // $20.20
        System.out.println(a.times(3));           // $59.70
        System.out.println(a.times(1.09));        // $21.69  (adds 9%)
        System.out.println(0.1 + 0.2);            // 0.30000000000000004: why we use cents
    }
}
