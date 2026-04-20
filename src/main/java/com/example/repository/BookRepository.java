package com.example.repository;

import io.vertx.pgclient.PgPool;
import io.vertx.sqlclient.RowSet;
import io.vertx.sqlclient.Row;
import io.vertx.sqlclient.Tuple;
import io.vertx.core.Future;

public class BookRepository {

    private final PgPool client;

    public BookRepository(PgPool client) {
        this.client = client;
    }

    public Future<Void> create(String title, String author, String date) {
        return client
                .preparedQuery("INSERT INTO books (title, author, published_date) VALUES ($1,$2,TO_DATE($3, 'DD-MM-YYYY'))")
                .execute(Tuple.of(title, author, date))
                .mapEmpty();
    }

    public Future<RowSet<Row>> findAll() {
        return client
                .query("SELECT * FROM books")
                .execute();
    }

    public Future<RowSet<Row>> findById(int id) {
        return client
                .preparedQuery("SELECT * FROM books WHERE id=$1")
                .execute(Tuple.of(id));
    }

    public Future<Void> update(int id, String title, String author, String date) {
        return client
                .preparedQuery("UPDATE books SET title=$1, author=$2, published_date=TO_DATE($3, 'DD-MM-YYYY') WHERE id=$4")
                .execute(Tuple.of(title, author, date, id))
                .mapEmpty();
    }

    public Future<Void> delete(int id) {
        return client
                .preparedQuery("DELETE FROM books WHERE id=$1")
                .execute(Tuple.of(id))
                .mapEmpty();
    }
}