package com.example.verticle;

import com.example.db.DatabaseConfig;
import com.example.repository.BookRepository;
import com.example.service.BookService;
import com.example.handler.BookHandler;
import com.example.router.BookRouter;

import io.vertx.core.AbstractVerticle;
import io.vertx.ext.web.Router;
import io.vertx.core.Promise;

public class MainVerticle extends AbstractVerticle {

    @Override
    public void start(Promise<Void> startPromise) {

//        var pool = DatabaseConfig.getPool();
        var pool = DatabaseConfig.getPool(vertx);
        BookRepository repo = new BookRepository(pool);
        BookService service = new BookService(repo);
        BookHandler handler = new BookHandler(service);

        Router router = Router.router(vertx);
        BookRouter.setup(router, handler);

        vertx.createHttpServer()
                .requestHandler(router)
                .listen(7070);
    }
}