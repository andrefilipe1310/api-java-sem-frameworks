package org.example.controllers;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.example.adaptars.HttpRequestAdapter;
import org.example.adaptars.HttpResponseAdapter;
import org.example.adaptars.RouteAdapter;
import org.example.adaptars.RouteMatchResult;
import org.example.dtos.UserCreateDTO;
import org.example.dtos.UserResponseDTO;
import org.example.services.*;
import org.example.utils.JsonUtil;

import java.io.IOException;

import java.io.OutputStream;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserController  implements HttpHandler {
    private final FindAllUserService findAllUserService;
    private final FindByIdUserService findByIdUserService;
    private final UpdateUserService updateUserService;
    private final DeleteByIdUserService deleteByIdUserService;
    private final CreateUserService createUserService;

    private final List<RouteAdapter> routes = new ArrayList<>();


    public UserController(
            final FindAllUserService findAllUserService,
            final FindByIdUserService findByIdUserService,
            final UpdateUserService updateUserService,
            final DeleteByIdUserService deleteByIdUserService,
            final CreateUserService createUserService
            ) {
        this.createUserService = createUserService;
        this.findByIdUserService = findByIdUserService;
        this.findAllUserService = findAllUserService;
        this.updateUserService = updateUserService;
        this.deleteByIdUserService = deleteByIdUserService;

        routes.add(new RouteAdapter("GET", Pattern.compile("^/users/?$"),
                (request, matcher) -> {
                    List<UserResponseDTO> users = this.findAllUserService.execute();
                    return HttpResponseAdapter.json(200, JsonUtil.toJson(users));
                }));

        routes.add(new RouteAdapter("POST",Pattern.compile("^/users/?$"),
                (request, match) -> {
                 UserCreateDTO createDTO = JsonUtil.parseUserDto(request.getBody());

                 return HttpResponseAdapter.json(201,JsonUtil.toJson(this.createUserService.execute(createDTO)));
                }));

        routes.add(new RouteAdapter("GET", Pattern.compile("^/users/(\\d+)/?$"),
                (request, matcher) -> {
                    Long id = Long.parseLong(matcher.group(1));
                    return HttpResponseAdapter.json(200,JsonUtil.toJson(this.findByIdUserService.execute(id)));
                }));
        routes.add(new RouteAdapter("PUT", Pattern.compile("^/users/(\\d+)/?$"),
                (request, matcher) -> {
                    Long id = Long.parseLong(matcher.group(1));
                    UserCreateDTO userCreateDTO = JsonUtil.parseUserDto(request.getBody());
                    return HttpResponseAdapter.json(200, JsonUtil.toJson(this.updateUserService.execute(userCreateDTO,id)));
                }));

        routes.add(new RouteAdapter("DELETE",Pattern.compile("^/users/(\\d+)/?$"),
                (request, matcher) -> {
                    Long id = Long.parseLong(matcher.group(1));
                    deleteByIdUserService.execute(id);
                    return HttpResponseAdapter.empty(204);
                }));
    }



    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try {
            HttpRequestAdapter request = HttpRequestAdapter.from(exchange);

            Optional<RouteMatchResult> matched = findMatchingRoute(request);
            if (matched.isEmpty()) {
                writeResponse(exchange, HttpResponseAdapter.json(405, "{\"error\":\"method not allowed\"}"));
                return;
            }

            RouteAdapter route = matched.get().getRoute();
            Matcher matcher = matched.get().getMatcher();

            // executa o handler da rota
            HttpResponseAdapter response = route.getHandler().handle(request, matcher);
            writeResponse(exchange, response);

        } catch (NumberFormatException nfe) {
            writeResponse(exchange, HttpResponseAdapter.json(400, "{\"error\":\"invalid id\"}"));
        } catch (Exception unexpected) {
            unexpected.printStackTrace();
            writeResponse(exchange, HttpResponseAdapter.json(500, "{\"error\":\"internal server error\"}"));
        }
    }

    private Optional<RouteMatchResult> findMatchingRoute(HttpRequestAdapter request) {
        for (RouteAdapter route : routes) {
            if (!route.getMethod().equalsIgnoreCase(request.getMethod())) continue;
            Matcher matcher = route.getPattern().matcher(request.getPath());
            if (matcher.matches()) {
                return Optional.of(RouteMatchResult.of(route, matcher));
            }
        }
        return Optional.empty();
    }

    private void writeResponse(HttpExchange exchange, HttpResponseAdapter response) throws IOException {
        byte[] bodyBytes = response.bodyBytes();
        response.getHeaders().forEach((name, value) -> exchange.getResponseHeaders().set(name, value));
        exchange.sendResponseHeaders(response.getStatusCode(), bodyBytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            if (bodyBytes.length > 0) os.write(bodyBytes);
        }
    }
}
