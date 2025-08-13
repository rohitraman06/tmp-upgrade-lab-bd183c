package com.acme.legacy.billing;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

public class HttpClientLegacy {
    public String get(String path) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet get = new HttpGet("http://localhost:8080" + path);
            try (CloseableHttpResponse resp = client.execute(get)) {
                return EntityUtils.toString(resp.getEntity(), "UTF-8");
            }
        }
    }
}
