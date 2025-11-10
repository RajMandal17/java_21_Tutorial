# Topic 5: HTTP Client 🌐

## Overview
The Java HTTP Client API (introduced in Java 11, enhanced in later versions) provides a modern, efficient way to make HTTP requests. It supports HTTP/1.1 and HTTP/2, synchronous and asynchronous requests, and reactive programming with CompletableFuture.

## Key Features
1. **HTTP/2 support** - Improved performance with multiplexing
2. **Async & Sync requests** - CompletableFuture for async operations
3. **WebSocket support** - Bidirectional communication
4. **Request builders** - Fluent API for building requests
5. **Response handlers** - Flexible response processing
6. **Connection pooling** - Automatic connection management

## Core Components
```java
// Create HTTP client
HttpClient client = HttpClient.newHttpClient();

// Build request
HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://api.example.com/data"))
    .GET()
    .build();

// Send request
HttpResponse<String> response = client.send(request, 
    HttpResponse.BodyHandlers.ofString());
```

## Important Classes
- `HttpClient` - Main client for sending requests
- `HttpRequest` - Represents HTTP request
- `HttpResponse` - Represents HTTP response
- `BodyHandlers` - Process response bodies
- `BodyPublishers` - Provide request bodies

## Learning Path
- **Easy (1-10)**: Basic GET/POST, request building, synchronous requests
- **Medium (11-20)**: Headers, async requests, error handling, JSON processing
- **Hard (21-30)**: WebSocket, streaming, authentication, advanced patterns

## Tips
1. Reuse HttpClient instances for connection pooling
2. Use async methods for non-blocking I/O
3. Handle timeouts and errors appropriately
4. Use BodyHandlers for different content types
5. Configure client settings (timeouts, redirects, etc.)

---
**Total Exercises**: 30 (Easy: 10, Medium: 10, Hard: 10)
