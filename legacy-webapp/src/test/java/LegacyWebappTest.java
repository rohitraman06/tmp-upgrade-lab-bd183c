import org.junit.Test;
import static org.junit.Assert.*;
import com.acme.legacy.web.JsonView;

public class LegacyWebappTest {
    @Test
    public void json() {
        JsonView v = new JsonView();
        String s = v.serialize(new int[]{1,2,3});
        assertTrue(s.contains("1"));
    }
}
