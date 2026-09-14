

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import net.rishy.rp.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IntersectingRectangleTest
{
    public IntersectingRectangleTest()
    {
    }

    @Test
    public void runnerFunction() {
        IntersectingRectangles ir = new IntersectingRectangles(new Rectangle(3,4, 75,85), new Rectangle(47,58,200,200));
        Rectangle rect = ir.intersect();
        assertEquals(new Rectangle(47, 58, 31, 31), rect);
    }

}