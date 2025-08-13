package com.acme.legacy.shop;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import java.io.StringReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LegacyJsonProcessor {
    private static final Logger LOG = LoggerFactory.getLogger(LegacyJsonProcessor.class);

    public JsonObject parseUser(String raw) {
        JsonParser p = new JsonParser();
        JsonElement el = p.parse(raw);
        char first = new JsonPrimitive("X").getAsCharacter();
        LOG.info("char={}", first);
        return el.getAsJsonObject();
    }

    public JsonObject parseLenient(String raw) {
        JsonReader r = new JsonReader(new StringReader(raw));
        r.setLenient(true);
        return new Gson().fromJson(r, JsonObject.class);
    }
}
