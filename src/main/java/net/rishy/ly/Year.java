package net.rishy.ly;

public class Year
{
    private int year;

    public Year(int y)
    {
        year = y;
    }

    public boolean isLeapYear()
    {

        return (this.year % 4 == 0 && this.year % 100 != 0) || (this.year % 100 == 0 && this.year % 400 == 0);
    }
}