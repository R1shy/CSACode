

import net.rishy.rp.Rectangle;
import net.rishy.rp.WindowPane;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * The test class TestTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class WindowPaneTest
{
    public WindowPaneTest()
    {
    }


    @Test
    public void testDefaultCase() {
        WindowPane wp = new WindowPane(
                new Rectangle(100,20,40,50)
        );
        assertEquals(140, wp.bottomRight().getX());
        assertEquals(70, wp.bottomRight().getY());
        assertEquals(40, wp.bottomLeft().getWidth());
        assertEquals(100, wp.bottomLeft().getX());
    }

}