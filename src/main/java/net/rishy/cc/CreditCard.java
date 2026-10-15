package net.rishy.cc;

public class CreditCard
{
    private long cardNumber;

    public CreditCard(long cardNumber)
    {
        this.cardNumber = cardNumber;
    }

    /**
     * Calculates whether this CreditCard has a valid number.
     * @return true if the number is valid, false if it's not.
     */
    public boolean isValid()
    {
        long num = cardNumber;
        int digit = (int)(num % 10);
        int sum = 0;
        int count = 0;
        String convNum = new String(num);

        /*4417123456789113
         * for each digit starting from the right
         *     count ++
         *     if count is odd
         *         sum = sum + digit
         *     else if (digit < 5)
         *         sum = sum + 2 * digit
         *     else
         *         sum = sum + 2 * digit - 9
         *         
         * if the last digit of the sum is zero
         *     The card number is valid
         */

        // Add your code here to complete this method.
        
        return false;
    }
}