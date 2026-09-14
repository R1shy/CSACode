package net.rishy.rp;


public class WindowPane
{
    Rectangle topLeft;
    Rectangle topRight;
    Rectangle bottomLeft;
    Rectangle bottomRight;

    public WindowPane(Rectangle tL)
    {
        topLeft = tL;
        topRight = new Rectangle(tL.getX(), tL.getY(), tL.getWidth(), tL.getHeight());
        bottomLeft = new Rectangle(tL.getX(), tL.getY(), tL.getWidth(), tL.getHeight());
        bottomRight = new Rectangle(tL.getX(), tL.getY(), tL.getWidth(), tL.getHeight());
        topRight.translate(tL.getWidth(),0);
        bottomRight.translate(tL.getWidth(), tL.getHeight());
        bottomLeft.translate(0, tL.getHeight());
    }

    public Rectangle topRight()
    {
        return topRight;
    }

    public Rectangle bottomRight()
    {
        return bottomRight;
    }

    public Rectangle bottomLeft()
    {
        return bottomLeft;
    }

    public void draw() {
        topLeft.draw();
        topRight.draw();
        bottomRight.draw();
        bottomLeft.draw();
    }

}
