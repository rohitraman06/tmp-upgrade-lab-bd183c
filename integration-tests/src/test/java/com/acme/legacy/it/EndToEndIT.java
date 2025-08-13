package com.acme.legacy.it;

import org.junit.Test;
import static org.junit.Assert.*;
import com.acme.legacy.shop.*;
import com.acme.legacy.billing.*;
import com.acme.legacy.profile.*;
import com.acme.legacy.common.*;

public class EndToEndIT {
    @Test
    public void endToEnd() {
        LegacyJsonProcessor p = new LegacyJsonProcessor();
        assertNotNull(p.parseUser("{\"name\":\"Ada\"}"));
        OrderService svc = new OrderService();
        assertTrue(svc.extractOrderId("{\"id\":\"O-9\"}").isPresent());
        BillingController bc = new BillingController();
        assertEquals(42.5, bc.fetchBalance("A1"), 0.0001);
        ProfileXml x = new ProfileXml();
        assertTrue(x.toXml(new Profile("u1","Ada")).contains("Ada"));
        assertFalse(StringUtils.isBlank(DateUtils.nowIsoBasic()));
    }
}
