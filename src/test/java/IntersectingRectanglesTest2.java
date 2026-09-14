

import net.rishy.rp.IntersectingRectangles;
import net.rishy.rp.Rectangle;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * The test class IntersectingRectanglesTest2.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class IntersectingRectanglesTest2
{
    public IntersectingRectanglesTest2()
    {
    }
    
    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        IntersectingRectangles ir = new IntersectingRectangles(new Rectangle(1,2, 75,85), new Rectangle(45,55,200,200));
        Rectangle rect = ir.intersect();

        assertEquals(new Rectangle(45, 55, 31, 32), rect);
    }


}