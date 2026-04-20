package com.example.router;

import com.example.handler.BookHandler;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.BodyHandler;

public class BookRouter {

    public static Router setup(Router router, BookHandler handler) {

        router.route().handler(BodyHandler.create());

        router.post("/books").handler(handler::create);
        router.get("/books").handler(handler::getAll);
        router.get("/books/:id").handler(handler::getById);
        router.put("/books/:id").handler(handler::update);
        router.delete("/books/:id").handler(handler::delete);
        router.route().failureHandler(ctx -> {
            Throwable failure = ctx.failure();
            if (failure != null) {
                failure.printStackTrace();
            }

            ctx.response()
                    .setStatusCode(500)
                    .putHeader("Content-Type", "text/plain")
                    .end("Error: " + (failure != null ? failure.getMessage() : "Unknown error"));
        });
        return router;
    }
}