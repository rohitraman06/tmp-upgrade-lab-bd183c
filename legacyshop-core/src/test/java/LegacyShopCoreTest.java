import org.junit.Test;
import static org.junit.Assert.*;
import com.acme.legacy.shop.*;

public class LegacyShopCoreTest {
    @Test
    public void flow() {
        LegacyJsonProcessor p = new LegacyJsonProcessor();
        OrderService svc = new OrderService();
        JaxbProcessor jx = new JaxbProcessor();
        assertNotNull(p.parseUser("{\"name\":\"Ada\"}"));
        assertTrue(svc.extractOrderId("{\"id\":\"A-1\"}").isPresent());
        assertNotNull(jx.roundTrip("x"));
    }
}
