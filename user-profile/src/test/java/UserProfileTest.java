import org.junit.Test;
import static org.junit.Assert.*;
import com.acme.legacy.profile.*;

public class UserProfileTest {
    @Test
    public void xml() {
        ProfileXml x = new ProfileXml();
        String s = x.toXml(new Profile("u1","Ada"));
        assertTrue(s.contains("Ada"));
    }
}
