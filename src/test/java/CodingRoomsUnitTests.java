import net.rishy.ly.Year;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CodingRoomsUnitTests {

    @BeforeEach
    public void setUp() {
        // Setup code here (if required)
    }

    @AfterEach
    public void tearDown() {
        // Teardown code here (if required)
    }

    @Test
    public void testDefaultCase() {
        Year y = new Year(1991);
        assertFalse(y.isLeapYear());
        y = new Year(1900);
        assertFalse(y.isLeapYear());
        y = new Year(1996);
        assertTrue(y.isLeapYear());
        y = new Year(2000);
        assertTrue(y.isLeapYear());
    }
}

