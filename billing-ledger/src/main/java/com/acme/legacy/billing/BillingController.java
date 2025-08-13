package com.acme.legacy.billing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BillingController {
    private static final Logger LOG = LoggerFactory.getLogger(BillingController.class);
    private final HttpClientLegacy http = new HttpClientLegacy();
    private final GsonAdapter gson = new GsonAdapter();

    public double fetchBalance(String accountId) {
        try {
            String json = "{\"balance\":42.5}";
            double balance = gson.extractDouble(json, "balance");
            LOG.info("acct={} balance={}", accountId, balance);
            return balance;
        } catch (Exception e) {
            LOG.error("fail", e);
            throw new RuntimeException(e);
        }
    }
}
