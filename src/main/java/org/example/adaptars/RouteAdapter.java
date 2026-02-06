package org.example.adaptars;

import java.util.regex.Pattern;

public class RouteAdapter {
    private final String method;
    private final Pattern pattern;
    private final IRouteHandlerAdapter handler;

    public RouteAdapter(String method, Pattern pathPattern, IRouteHandlerAdapter handler) {
        this.method = method;
        this.pattern = pathPattern;
        this.handler = handler;
    }

    public String getMethod() {
        return method;
    }

    public Pattern getPattern() {
        return pattern;
    }

    public IRouteHandlerAdapter getHandler() {
        return handler;
    }
}
