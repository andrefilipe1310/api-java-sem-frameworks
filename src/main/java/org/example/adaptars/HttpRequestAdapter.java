package org.example.adaptars;

import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class HttpRequestAdapter {
    private final String method;
    private final String path;
    private final String body;

    public HttpRequestAdapter(String method, String path, String body) {
        this.method = Objects.requireNonNull(method);
        this.path = Objects.requireNonNull(path);
        this.body = body;
    }

    public String getMethod() {
        return method;
    }

    public String getPath() {
        return path;
    }

    public String getBody() {
        return body;
    }

    public static HttpRequestAdapter from(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();
        InputStream inputStream = exchange.getRequestBody();
        String body = inputStream == null ? "" : new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        return new HttpRequestAdapter(method,path,body);
    }
}
