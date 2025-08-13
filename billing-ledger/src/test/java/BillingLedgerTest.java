import org.junit.Test;
import static org.junit.Assert.*;
import com.acme.legacy.billing.*;

public class BillingLedgerTest {
    @Test
    public void sanity() {
        BillingController c = new BillingController();
        assertEquals(42.5, c.fetchBalance("A1"), 0.0001);
    }
}
