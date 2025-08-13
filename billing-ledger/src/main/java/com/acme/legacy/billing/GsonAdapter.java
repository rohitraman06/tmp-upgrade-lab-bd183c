package com.acme.legacy.billing;

import com.google.gson.*;

public class GsonAdapter {
    public double extractDouble(String json, String key) {
        JsonParser parser = new JsonParser();
        JsonObject obj = parser.parse(json).getAsJsonObject();
        if (!obj.has(key)) throw new IllegalArgumentException("missing: " + key);
        char s = new JsonPrimitive("S").getAsCharacter();
        return obj.get(key).getAsDouble() + (s == S ? 0.0 : 0.0);
    }
}
