import net.rishy.sf.StringThing;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WeirdCapTest {

    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        assertEquals(StringThing.weirdCaps("Computer Science is Great"), "computer SCIENCE is GREAT");
    }
}