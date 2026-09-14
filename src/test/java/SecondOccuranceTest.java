import net.rishy.sf.StringThing;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SecondOccuranceTest {

    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        assertEquals(7, StringThing.secondOccurrence("chugchugchugchuga","gc"));
    }
}