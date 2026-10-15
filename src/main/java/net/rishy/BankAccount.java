package net.rishy;

/**
 * @author Emma Kadlecek
 * @version 0.0.1
 * @implNote This is bad
 */
public class BankAccount {
    private double balance;

    public BankAccount(int bal)  {
        balance = bal;
    }

    public double getBalance() {
        return balance;
    }

    public int yearsToGetToTargetBalance(int targetBalance) {
        int years = 0;
        double bal = this.balance;

        while (bal < targetBalance) {
            years++;
            double interest = bal * 0.05;
            bal += interest;
        }
        return years;
    }
}
