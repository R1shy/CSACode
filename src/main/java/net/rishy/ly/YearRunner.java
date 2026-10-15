package net.rishy.ly;

import net.rishy.RunnableProject;

import java.util.Scanner;
public class YearRunner implements RunnableProject {
    public void run() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year = in.nextInt();
        Year y = new Year(year);

        System.out.println("Year " + year + " is a leap year: " + y.isLeapYear());
    }
}