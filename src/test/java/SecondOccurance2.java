import net.rishy.sf.StringThing;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SecondOccurance2 {

    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        assertEquals(13, StringThing.secondOccurrence("chuuuuuuugchugchugchuga","gc"));
    }
}