import org.junit.Test;
import static org.junit.Assert.*;
import com.acme.legacy.common.StringUtils;
import com.acme.legacy.common.DateUtils;

public class CommonUtilsTest {
    @Test
    public void smoke() {
        assertTrue(StringUtils.isBlank(" "));
        assertNotNull(DateUtils.nowIsoBasic());
    }
}
