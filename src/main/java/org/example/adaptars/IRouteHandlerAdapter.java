package org.example.adaptars;

import java.util.regex.Matcher;

@FunctionalInterface
public interface IRouteHandlerAdapter {
    HttpResponseAdapter handle(HttpRequestAdapter request, Matcher matcher) throws Exception;
}
