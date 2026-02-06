package org.example.adaptars;

import java.util.Objects;
import java.util.regex.Matcher;

public class RouteMatchResult {
    private final RouteAdapter route;
    private final Matcher matcher;


    private RouteMatchResult(RouteAdapter route, Matcher matcher) {
        this.route = Objects.requireNonNull(route, "route must not be null");
        this.matcher = Objects.requireNonNull(matcher, "matcher must not be null");
    }


    public static RouteMatchResult of(RouteAdapter route, Matcher matcher) {
        return new RouteMatchResult(route, matcher);
    }

    public RouteAdapter getRoute() {
        return route;
    }

    public Matcher getMatcher() {
        return matcher;
    }

    @Override
    public String toString() {
        return "RouteMatchResult{method=" + route.getMethod() + ", pattern=" + route.getPattern() + "}";
    }
}
