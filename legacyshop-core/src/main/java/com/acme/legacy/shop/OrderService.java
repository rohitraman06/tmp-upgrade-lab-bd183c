package com.acme.legacy.shop;

import com.google.common.base.Optional;
import com.google.gson.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OrderService {
    private static final Logger LOG = LoggerFactory.getLogger(OrderService.class);
    private final LegacyJsonProcessor json = new LegacyJsonProcessor();

    public Optional<String> extractOrderId(String raw) {
        JsonObject obj = json.parseLenient(raw);
        if (obj.has("id")) {
            String id = obj.get("id").getAsString();
            LOG.info("order id={}", id);
            return Optional.of(id);
        }
        return Optional.absent();
    }
}
