import net.rishy.fp.Color;
import net.rishy.fp.FrenchFlag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FrenchFlagTests {
    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here

        FrenchFlag flag = new FrenchFlag(600,400);

        assertTrue(flag.getColorAt(1,1).equals(Color.BLUE));
        assertTrue(flag.getColorAt(599,399).equals(Color.RED));
    }
}