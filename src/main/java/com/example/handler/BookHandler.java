package com.example.handler;

import com.example.service.BookService;
import io.vertx.ext.web.RoutingContext;
import io.vertx.core.json.JsonObject;
import io.vertx.sqlclient.Row;

public class BookHandler {

    private BookService service;

    public BookHandler(BookService service) {
        this.service = service;
    }

    public void create(RoutingContext ctx) {
        JsonObject body = ctx.getBodyAsJson();

        service.createBook(
                        body.getString("title"),
                        body.getString("author"),
                        body.getString("publishedDate")
                ).onSuccess(v -> ctx.response().setStatusCode(201).end())
                .onFailure(err -> ctx.response().setStatusCode(400).end(err.getMessage()));
    }

    public void getAll(RoutingContext ctx) {
        service.getAll()
                .onSuccess(rows -> {

                    var result = new io.vertx.core.json.JsonArray();

                    rows.forEach(row -> {
                        result.add(new io.vertx.core.json.JsonObject()
                                .put("id", row.getInteger("id"))
                                .put("title", row.getString("title"))
                                .put("author", row.getString("author"))
                                .put("publishedDate", row.getLocalDate("published_date") != null
                                        ? row.getLocalDate("published_date").toString()
                                        : null)
                        );
                    });

                    ctx.response()
                            .putHeader("Content-Type", "application/json")
                            .end(result.encode());
                })
                .onFailure(err -> {
                    err.printStackTrace();
                    ctx.response().setStatusCode(500).end(err.getMessage());
                });
    }

    public void getById(RoutingContext ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));

        service.getById(id)
                .onSuccess(rows -> {

                    if (!rows.iterator().hasNext()) {
                        ctx.response().setStatusCode(404).end("Book not found");
                        return;
                    }

                    Row row = rows.iterator().next();

                    var json = new io.vertx.core.json.JsonObject()
                            .put("id", row.getInteger("id"))
                            .put("title", row.getString("title"))
                            .put("author", row.getString("author"))
                            .put("publishedDate",
                                    row.getLocalDate("published_date") != null
                                            ? row.getLocalDate("published_date").toString()
                                            : null
                            );

                    ctx.response()
                            .putHeader("Content-Type", "application/json")
                            .end(json.encode());
                })
                .onFailure(err -> {
                    err.printStackTrace();
                    ctx.response().setStatusCode(500).end(err.getMessage());
                });
    }

    public void update(RoutingContext ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        JsonObject body = ctx.getBodyAsJson();

        service.update(id,
                        body.getString("title"),
                        body.getString("author"),
                        body.getString("publishedDate"))
                .onSuccess(v -> ctx.response().end("Updated"))
                .onFailure(err -> ctx.fail(400));
    }

    public void delete(RoutingContext ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));

        service.delete(id)
                .onSuccess(v -> ctx.response().end("Deleted"))
                .onFailure(err -> ctx.fail(400));
    }
}