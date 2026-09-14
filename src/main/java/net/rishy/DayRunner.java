package net.rishy;

public class DayRunner implements RunnableProject {

    @Override
    public void run() {
        Day day = new Day();
        System.out.println(day.toString());
    }
}

