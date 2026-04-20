package com.example;

import com.example.verticle.MainVerticle;
import io.vertx.core.Vertx;

public class Main {
    public static void main(String[] args) {
        Vertx vertx = Vertx.vertx();
        vertx.deployVerticle(new MainVerticle())
                .onSuccess(id -> System.out.println("Verticle deployed with ID: " + id))
                .onFailure(err -> System.err.println("Failed to deploy: " + err.getMessage()));
    }
}