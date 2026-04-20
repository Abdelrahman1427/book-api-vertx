package com.example.service;

import com.example.repository.BookRepository;
import io.vertx.core.Future;
import io.vertx.sqlclient.RowSet;
import io.vertx.sqlclient.Row;
public class BookService {

    private BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Future<Void> createBook(String title, String author, String date) {
        if (title == null || author == null) {
            return Future.failedFuture("Invalid data");
        }
        return repo.create(title, author, date);
    }

    public Future<RowSet<Row>> getAll() {
        return repo.findAll();
    }

    public Future<RowSet<Row>> getById(int id) {
        return repo.findById(id);
    }

    public Future<Void> update(int id, String title, String author, String date) {
        return repo.update(id, title, author, date);
    }

    public Future<Void> delete(int id) {
        return repo.delete(id);
    }
}