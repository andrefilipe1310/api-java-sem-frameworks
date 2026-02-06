package org.example.adaptars;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HttpResponseAdapter {

    private final int statusCode;
    private final String body;
    private final Map<String, String> headers;

    public HttpResponseAdapter(int statusCode, String body, Map<String, String> headers ) {
        this.statusCode = statusCode;
        this.body = body == null ? "" : body;
        this.headers = headers == null ? Collections.emptyMap() : Map.copyOf(headers);
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getBody() {
        return body;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public static HttpResponseAdapter json(int statusCode, String jsonBody) {
        Map<String,String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json; charset=utf-8");
        return new HttpResponseAdapter(statusCode, jsonBody == null ? "" : jsonBody, headers);
    }

    public static HttpResponseAdapter empty(int statusCode) {
        return new HttpResponseAdapter(statusCode,"",Collections.emptyMap());
    }

    public byte[] bodyBytes() {
        return body.getBytes(StandardCharsets.UTF_8);
    }
}
