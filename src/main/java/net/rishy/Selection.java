package net.rishy;

import java.util.Scanner;

public class Selection implements  RunnableProject {
    @Override
    public void run() {
       Scanner scan = new Scanner(System.in);
       System.out.print("Temp: ");
       int temp = scan.nextInt();
       if (temp < 0) {
           System.out.println("Ice");
       }
       else {
           System.out.println("Not ICE");
       }
    }
}
