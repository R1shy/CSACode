import net.rishy.Magpie4;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Magpie4Tests {

    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        Magpie4 mp4 = new Magpie4();

        assertEquals("Would you really be happy if you had fried dough?",mp4.getResponse("I want fried dough."));
        assertEquals("Would you really be happy if you had air?",mp4.getResponse("I want air."));
        assertEquals("Why do you dislike me?",mp4.getResponse("I dislike you."));
        assertEquals("Why do you blame me?",mp4.getResponse("I blame you."));
    }
}



