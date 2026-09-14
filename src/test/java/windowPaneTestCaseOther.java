

import net.rishy.rp.Rectangle;
import net.rishy.rp.WindowPane;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * The test class WindowPaneTest2.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class windowPaneTestCaseOther
{
    /**
     * Default constructor for test class WindowPaneTest2
     */
    public windowPaneTestCaseOther()
    {
    }
    
    
    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        WindowPane wp = new WindowPane(
                new Rectangle(50,20,410,510)
        );
        assertEquals(460, wp.bottomRight().getX());
        assertEquals(530, wp.bottomRight().getY());
        assertEquals(410, wp.bottomLeft().getWidth());
        assertEquals(50, wp.bottomLeft().getX());
    }


    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }
}