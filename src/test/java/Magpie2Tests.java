import net.rishy.Magpie2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Magpie2Tests {

    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        Magpie2 mp2 = new Magpie2();

        assertEquals("Tell me more about your family.",mp2.getResponse("mother"));
        assertEquals("He sounds like a good teacher.", mp2.getResponse("Mr. Hajel"));
        assertEquals("Tell me more about your pets.", mp2.getResponse("cat"));

    }
}
