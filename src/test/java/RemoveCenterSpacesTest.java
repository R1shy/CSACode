import net.rishy.sf.StringThing;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class RemoveCenterSpacesTest {

    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        assertEquals("   ComputerScienceisGreat      ", StringThing.removeCenterSpaces("   Computer Science is Great      "));
    }
}