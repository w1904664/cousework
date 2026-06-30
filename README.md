# MLOps Pipeline Management API
REST service for managing ML workspaces, models, and evaluation metrics.
Base URL: `http://localhost:8080/api/v1`

## Build & Run
```bash
# Build the project
mvn clean compile

# Run the server
mvn exec:java
```
The server starts at `http://localhost:8080/`. Once running, you can hit `http://localhost:8080/api/v1` to confirm it's live.

---

## Sample curl Commands

```bash
# 1. Get API info (Discovery endpoint)
curl http://localhost:8080/api/v1

# 2. Create a workspace
curl -X POST http://localhost:8080/api/v1/workspaces \
  -H "Content-Type: application/json" \
  -d '{"teamName":"AI Team","storageQuotaGb":500}'

# 3. List all workspaces
curl http://localhost:8080/api/v1/workspaces

# 4. Create a model (replace WS-ID with a real workspace ID)
curl -X POST http://localhost:8080/api/v1/models \
  -H "Content-Type: application/json" \
  -d '{"framework":"TensorFlow","status":"ACTIVE","workspaceId":"WS-ID"}'

# 5. Add an evaluation metric (replace MODEL-ID with a real model ID)
curl -X POST http://localhost:8080/api/v1/models/MODEL-ID/metrics \
  -H "Content-Type: application/json" \
  -d '{"accuracy":0.94}'
```

---

## Part 1 — Setup & Discovery

**Q: How does JSON conversion work?**

JAX-RS uses providers (Jackson) to automatically serialize and deserialize JSON based on Java object getters/setters — no manual parsing is required.

**Q: What does "stateless" mean?**

No client session state is stored on the server; every request is fully self-contained. This makes it easy to scale horizontally across multiple servers, since any server can handle any request without needing shared session data.

---

## Part 2 — Workspace Management

**Q: Purpose of `Cache-Control`?**

It instructs clients and proxies how long to cache a response, reducing repeated load on the server and improving response speed for the client.

**Q: Why use `HEAD` instead of `GET` for existence checks?**

`HEAD` returns only headers and a status code, no response body — saving bandwidth when the client only needs to confirm a resource exists.

---

## Part 3 — Models
**Q: Why server-generated IDs?**

Server-generated IDs prevent collisions and invalid client-supplied values, guaranteeing uniqueness and protecting data integrity. Allowing clients to set their own IDs could let them overwrite existing records or inject malicious values.

**Q: Why URL-encode query parameter values?**

Special characters (spaces, `&`, etc.) have reserved meaning in a URL. Encoding converts them into a safe form so the URL is parsed correctly and the parameter value isn't misinterpreted as part of the URL structure.

---

## Part 4 — Sub-Resources

**Q: Effect of class-level `@Produces`?**

Class-level `@Produces` sets the default content type for every method in the class. Method-level `@Produces` overrides that default for an individual method when needed.

---

## Part 5 — Error Handling & Logging

**Q: 4xx vs 5xx for validation failures?**
4xx codes indicate a client error (e.g. bad input), while 5xx codes indicate a server fault. A non-existent `workspaceId` is invalid input supplied by the client, not a server failure, so it must return 4xx — returning 5xx would incorrectly suggest the server is broken.

**Q: How are exception mappers chosen?**

JAX-RS resolves the most specific matching `ExceptionMapper` for the thrown exception type first. Custom exceptions (e.g. `WorkspaceNotEmptyException`) are handled by their dedicated mapper; the global `ExceptionMapper<Throwable>` only fires when no more specific mapper exists.

**Q: What metadata is valuable to log?**

HTTP method, request URI, response status code, and headers such as `User-Agent` or `Content-Type` — all useful for debugging client behaviour and server issues.
