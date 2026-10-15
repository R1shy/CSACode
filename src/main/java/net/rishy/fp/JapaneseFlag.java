package net.rishy.fp;

public class JapaneseFlag
{
    private Picture pic;
    private int width;
    private int height;




    /**
     * Method getColorAt - returns the proper color in the proper location for the
     * Japanese flag
     * @param  x,y the location of the pixel.  0,0 is top left and we count downward.
     * @return  returns the proper color at that location
     */
    public Color getColorAt(int x, int y)
    {
        // To do:  Determine what color should be at what pixel.  Return the Color.
        int centerX = pic.getWidth() / 2;
        int centerY = pic.getHeight() / 2;
        if ((x - centerX)*(x-centerX) + (y - centerY)*(y-centerY) <= Math.pow(40,2)) {
            return Color.RED;
        }
        return Color.WHITE;
    }

    /**
     * This is the constructor of the flag.  It can come after
     * the other methods but we usually put it first.  Don't 
     * worry about the code here.
     * 
     * If you are making other flags, you will have to change
     * the name of the constructor to match the class.
     */
    public JapaneseFlag(int width, int height)
    {
        this.width = width;
        this.height = height;
        pic = new Picture(width, height);
        pic.draw();
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < height; y++)
            {
                Color c = getColorAt(x, y);
                pic.setColorAt(x, y, c);
            }
        }
    }
}
