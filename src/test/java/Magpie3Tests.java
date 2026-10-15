import net.rishy.Magpie3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Magpie3Tests {

    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        Magpie3 mp3 = new Magpie3();

        assertEquals(9,mp3.findKeyword("She's my sister", "sister"));
        assertEquals(0,mp3.findKeyword("Brother Tom is helpful", "brother"));
        assertEquals(-1,mp3.findKeyword("I can't catch wild cats.", "cat"));
        assertEquals(19,mp3.findKeyword("I can't catch wild cats.", "cats"));
        assertEquals(-1, mp3.findKeyword("I know nothing about snow plows.", "no"));
        mp3.findKeyword("She's my sister", "sister", 0);
        mp3.findKeyword("Brother Tom is helpful", "brother", 0);
        mp3.findKeyword("I can't catch wild cats.", "cat", 0);
        mp3.findKeyword("I know nothing about snow plows.", "no", 0);
    }
}

