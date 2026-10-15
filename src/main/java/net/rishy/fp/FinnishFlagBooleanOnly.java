package net.rishy.fp;

public class FinnishFlagBooleanOnly
{
    private Picture pic;
    private int width;
    private int height;
    /**
     * Method getColorAt - returns the proper color in the proper location for the
     * Finnish flag.  Use Boolean operators.  You should have a single if/else statement.
     * 
     * @param  x,y the location of the pixel.  0,0 is top left and we count downward.
     * @return  returns the proper color at that location
     */
    public Color getColorAt(int x, int y)
    {
        Color outColor = Color.WHITE;
        if (y >= pic.getHeight() / 2 && y <= (pic.getHeight() / 4) * 3)
            outColor = Color.BLUE;
        if (x >= pic.getWidth() / 4 && x <= pic.getWidth() /2)
            outColor = Color.BLUE;
        return outColor; //only return
    }
    

    /**
     * This is the constructor of the flag.  It can come after
     * the other methods but we usually put it first.  Don't 
     * worry about the code here.
     * 
     * If you are making other flags, you will have to change
     * the name of the constructor to match the class.
     */
    public FinnishFlagBooleanOnly(int width, int height)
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
