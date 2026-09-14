package net.rishy;

import java.util.Scanner;

public class RPNCalc implements RunnableProject {

    @Override
    public void run() {
        Scanner scan = new Scanner(System.in);
        System.out.print("> ");
        while (scan.hasNextLine()) {
            String cmd = scan.nextLine();
            String[] parts = cmd.split("\\s+");
            if (parts.length != 3) {
                System.out.println("FORMAT: symbol n1 n2");
            }
            else {
                switch (parts[0]) {
                    case "+":
                        int valAdd = Integer.parseInt(parts[1]) + Integer.parseInt(parts[2]);
                        System.out.println(valAdd);
                        break;
                    case "-":
                        int valMinus = Integer.parseInt(parts[1]) - Integer.parseInt(parts[2]);
                        System.out.println(valMinus);
                        break;
                    case "*":
                        int valTimes = Integer.parseInt(parts[1]) * Integer.parseInt(parts[2]);
                        System.out.println(valTimes);
                        break;
                    case "/":
                        int valDiv = Integer.parseInt(parts[1]) / Integer.parseInt(parts[2]);
                        System.out.println(valDiv);
                        break;
                    case null, default:
                        System.out.println("Invalid format");
                        System.out.print("> ");
                        continue;
                }

            }
            System.out.print("> ");
        }
    }
}
