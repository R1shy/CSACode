package net.rishy.rp;

import net.rishy.RunnableProject;
import org.w3c.dom.css.Rect;

public class RectRunner implements RunnableProject {

    @Override
    public void run() {
        Rectangle rect = new Rectangle(10,20,30,40);
        rect.translate(8,20);
        rect.grow(30,0);
        System.out.println(rect.getX());
        System.out.println(rect.getY());
        System.out.println(rect.getWidth());
        System.out.println(rect.getHeight());
        rect.draw();
    }

}
