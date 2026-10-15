import net.rishy.fp.Color;
import net.rishy.fp.JapaneseFlag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class JapaneseFlagTests {

    @Test
    public void testDefaultCase() {
        JapaneseFlag flag = new JapaneseFlag(900,600);

        assertTrue(flag.getColorAt(1,1).equals(Color.WHITE));
        assertTrue(flag.getColorAt(899,599).equals(Color.WHITE));
        assertTrue(flag.getColorAt(450,119).equals(Color.WHITE));
    
    }
}

