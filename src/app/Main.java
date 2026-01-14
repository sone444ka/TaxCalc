package app;

public class Main {
    public static void main(String[] args) {

        double income = 200;
        double taxRate;
        double tax;

        // tax = income * taxRate / 100;
        if (income <= 10000) {
             taxRate = 2.5;
        } else if (income <= 25000) {
             taxRate = 4.3;
        } else {
            taxRate = 6.7;
        }

        tax = income * taxRate / 100;

        System.out.println("Income = " + income );
        System.out.println("Tax rate = " + taxRate);
        System.out.println("Taxes amount = " + tax);
    }
}
