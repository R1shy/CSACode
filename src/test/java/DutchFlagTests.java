import net.rishy.fp.Color;
import net.rishy.fp.DutchFlag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DutchFlagTests {

    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here

        DutchFlag flag = new DutchFlag(900,600);

        assertTrue(flag.getColorAt(1,1).equals(Color.RED));
        assertTrue(flag.getColorAt(899,499).equals(Color.BLUE));
    }
}