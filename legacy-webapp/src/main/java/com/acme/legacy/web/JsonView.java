package com.acme.legacy.web;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonView {
    private static final ObjectMapper M = new ObjectMapper();
    public String serialize(Object o) {
        try { return M.writeValueAsString(o); } catch (Exception e) { throw new RuntimeException(e); }
    }
}
