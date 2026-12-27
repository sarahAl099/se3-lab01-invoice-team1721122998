   #The screenshots are located in this folder. "evidence"

# Books API



A small Java 17 and Spring Boot REST API for practicing layered design, Docker, and GitHub Actions CI. Books are stored in memory, so the list is reset whenever the application restarts.

## Requirements

- Java 17 and Maven 3.9+ to run locally, or Docker with the Compose plugin.

## Run with Docker Compose

From the project root:

```bash
docker compose up --build
```

The API listens on `http://localhost:8080`. Stop it with `Ctrl+C`; run `docker compose down` to remove the container.

## Run locally

```bash
mvn -B spring-boot:run
```

## API examples

List all books:

```bash
curl http://localhost:8080/api/books
```

Add a book (title and author must contain non-whitespace characters):

```bash
curl -i -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code","author":"Robert C. Martin","isbn":"9780132350884","publishedYear":2008}'
```

A successful create responds with `201 Created` and the saved book, including its generated `id`. Missing or blank `title` or `author` responds with HTTP `400 Bad Request`. The JSON body also contains `"status": 400` and a `detail` message explaining the problem, for example:

```json
{
  "title": "Invalid book",
  "status": 400,
  "detail": "Book title must not be empty."
}
```

Delete a book by its generated ID:

```bash
curl -i -X DELETE http://localhost:8080/api/books/1
```

Successful deletion responds with `204 No Content`; an unknown ID responds with HTTP `404 Not Found`. Its JSON body includes `"status": 404` and a message, for example:

```json
{
  "title": "Book not found",
  "status": 404,
  "detail": "Book with id 999 was not found."
}
```

## Layers

- `BookController` handles HTTP requests and depends on the `BookService` interface.
- `BookServiceImpl` applies the business validation and depends on the `BookRepository` interface.
- `InMemoryBookRepository` implements storage using a concurrent in-memory map.
- Spring injects dependencies through constructors. The controller does not access the repository.
- `src/test` has focused service tests for creation, blank-field validation, and missing IDs. `mvn -B package` runs these tests as part of the build.

## CI

The repository-root workflow at `.github/workflows/homework3-ci.yml` runs for changes to `Homework3` on pushes and pull requests. It sets up Java 17 and executes `mvn -B package` from this directory, including the tests.

## Evidence screenshots

The API response screenshot is saved as `evidence/api-response.png`. After pushing this folder, open the repository's **Actions** tab and wait for `Java CI` to finish successfully. Save a screenshot of the green successful workflow run as `evidence/github-actions-success.png`, then commit and push that image too.

## GitHub submission

Create a new GitHub repository, then from this folder run:

```bash
git init
git add .
git commit -m "Build layered books API with Docker and CI"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Replace the remote URL with your repository URL. After the push, check the **Actions** tab for a successful `Java CI` run. For the requested evidence, capture one screenshot of that successful workflow and another showing the API responding at `http://localhost:8080/api/books` while Compose is running.
