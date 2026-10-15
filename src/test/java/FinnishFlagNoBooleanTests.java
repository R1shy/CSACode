import net.rishy.fp.Color;
import net.rishy.fp.FinnishFlagNoBoolean;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FinnishFlagNoBooleanTests {

    @Test
    public void testDefaultCase() {
        FinnishFlagNoBoolean flag = new FinnishFlagNoBoolean(1800,1100);

        assertTrue(flag.getColorAt(1,1).equals(Color.WHITE));
        assertTrue(flag.getColorAt(1799,1099).equals(Color.WHITE));

        assertTrue(flag.getColorAt(700,550).equals(Color.BLUE));
        assertTrue(flag.getColorAt(700,1).equals(Color.BLUE));
        assertTrue(flag.getColorAt(700,1099).equals(Color.BLUE));
    }
}