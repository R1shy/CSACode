package net.rishy.rp;

public class IntersectingRectangles
    {
        Rectangle topLeft;
        Rectangle bottomRight;
        Rectangle intersect;


    public IntersectingRectangles(Rectangle tL, Rectangle bR)
        {
            topLeft = tL;
            bottomRight = bR;

            
            int x1 = Math.max(topLeft.getX(), bottomRight.getX());
            int y1 = Math.max(topLeft.getY(), bottomRight.getY());

            int x2 = Math.min(topLeft.getX() + topLeft.getWidth(), bottomRight.getX() + bottomRight.getWidth());
            int y2 = Math.min(topLeft.getY() + topLeft.getHeight(), bottomRight.getY() + bottomRight.getHeight());

            int width = Math.max(0, x2 - x1);
            int height = Math.max(0, y2 - y1);

            intersect = new Rectangle(x1,y1,width,height);
            intersect.setColor(Color.BLACK);
            
        }


    public Rectangle intersect()
    {
        return intersect;
    }

    public void draw() {
        topLeft.draw();
        bottomRight.draw();
        intersect.fill();
    }

    }