package net.rishy;


import java.util.Scanner;

public class NumbersProject implements RunnableProject {

    @Override
    public void run() {
        int width;
        width = 30;
        width += 1;
        int height = 40;
        int area = width * height;
        int million = 1000000;
        System.out.printf("Area is %d%n", area);
        System.out.printf("A million squared is %d%n", million);

        double weight = 185.5;
        String prompt = "> ";
        Scanner scan = new Scanner(System.in);
        System.out.print(prompt);
        while (scan.hasNextLine()) {
            String test = scan.nextLine();
            System.out.print(test);
            System.out.println();
            System.out.print("> ");
        }
    }
}