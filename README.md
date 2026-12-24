# Book API (Vert.x)

A small REST API in Java to keep the Vert.x basics in one readable place: a router, a handler, a service and a repository, with PostgreSQL underneath.

## Endpoints

| Method | Path | |
|---|---|---|
| `GET` | `/books` | list |
| `GET` | `/books/:id` | one |
| `POST` | `/books` | create |
| `PUT` | `/books/:id` | update |
| `DELETE` | `/books/:id` | delete |

## How it is put together

```
MainVerticle      deploys the HTTP server and the router
BookRouter        route table
BookHandler       request/response, no SQL
BookService       business calls
BookRepository    prepared statements through PgPool
Book              model
DatabaseConfig    connection pool
```

Queries are prepared statements with bound parameters, so nothing is concatenated into SQL.

## Running it

You need Java 17 and PostgreSQL with a `books` table (`id`, `title`, `author`, `published_date`).

```bash
mvn package
java -jar target/book-api-vertx-1.0.0-SNAPSHOT.jar
```

## What is not finished

- No tests.
- No migration; the `books` table has to be created by hand.
