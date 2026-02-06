package org.example;


import com.sun.net.httpserver.HttpServer;
import org.example.controllers.UserController;


import org.example.repositories.IUserRepository;
import org.example.repositories.UserRepositoryInMemory;
import org.example.services.*;

import java.net.InetSocketAddress;

/**
 * Classe de bootstrap.
 * - instancia repositório, services e controller
 * - registra controller no HttpServer
 */
public class Main {
    public static void main(String[] args) throws Exception {
        // porta do servidor
        int port = 8080;

        // criar instanciar infra  e repositório
        IUserRepository userRepository = new UserRepositoryInMemory();

        // criar services
        MapperDTOUserService mapperDTOUserService = new MapperDTOUserService();
        CreateUserService createUserService = new CreateUserService(userRepository, mapperDTOUserService);
        FindAllUserService findAllUserService = new FindAllUserService(userRepository, mapperDTOUserService);
        FindByIdUserService findByIdUserService = new FindByIdUserService(userRepository, mapperDTOUserService);
        UpdateUserService updateUserService = new UpdateUserService(userRepository, mapperDTOUserService);
        DeleteByIdUserService deleteByIdUserService = new DeleteByIdUserService(userRepository, mapperDTOUserService);

        // criar controller (que já registra as rotas internamente no construtor)
        UserController userController = new UserController(
                findAllUserService,
                findByIdUserService,
                updateUserService,
                deleteByIdUserService,
                createUserService
        );

        // cria servidor e registrar contextos
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        // registra controller para /users e /users/ (para garantir matching)
        server.createContext("/users", userController);
        server.createContext("/users/", userController);

        server.setExecutor(null); // executor padrão (um thread pool simples)
        server.start();

        System.out.println("Server started at http://localhost:" + port);

        // adiciona shutdown hook para desligamento gracioso
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutting down HTTP server...");
            server.stop(1); // aguarda 1 segundo para conexões terminarem
            System.out.println("Server stopped.");
        }));
    }
}