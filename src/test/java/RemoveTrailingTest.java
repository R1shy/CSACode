import org.junit.jupiter.api.Test;
import net.rishy.sf.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RemoveTrailingTest {
    @Test
    public void testDefaultCase() {
        // You may rename this method to better suit the purpose of your test case
        // Your test case logic here
        assertEquals("Computer Science is Great", StringThing.removeTrailing("   Computer Science is Great      "));
    }
}