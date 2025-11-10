/**
 * Exercise 30: Complete HTTP Testing Framework
 * Difficulty: Hard
 * 
 * Task: Build a testing framework for HTTP APIs with mocking and assertions.
 * 
 * Requirements:
 * 1. Mock HTTP server for testing
 * 2. Request matching by method, path, headers
 * 3. Configurable responses
 * 4. Request verification and assertions
 * 5. Support for delays and failures simulation
 * 
 * Expected Output:
 * Starting mock server on port 8080...
 * 
 * Test: GET /users returns 200
 * ✓ Status code: 200
 * ✓ Content-Type: application/json
 * ✓ Response contains: "users"
 * 
 * Test: POST /users creates user
 * ✓ Status code: 201
 * ✓ Request body contained: "name"
 * ✓ Response contains new ID
 * 
 * Test: Timeout handling
 * Server delay: 5s
 * ✓ Request timed out as expected
 * 
 * All tests passed: 3/3
 * Mock server stopped.
 */
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;

public class Exercise30 {
    static class MockHttpServer {
        private final HttpServer server;
        private final Map<String, MockEndpoint> endpoints = new HashMap<>();
        private final List<RecordedRequest> requests = new ArrayList<>();
        
        public MockHttpServer(int port) throws Exception {
            this.server = HttpServer.create(new InetSocketAddress(port), 0);
        }
        
        public void start() {
            server.start();
            System.out.println("Mock server started on port " + server.getAddress().getPort());
        }
        
        public void stop() {
            server.stop(0);
            System.out.println("Mock server stopped");
        }
        
        public MockEndpoint when(String method, String path) {
            String key = method + " " + path;
            MockEndpoint endpoint = new MockEndpoint(method, path);
            endpoints.put(key, endpoint);
            
            server.createContext(path, exchange -> {
                // TODO: Record request
                RecordedRequest req = new RecordedRequest(
                    exchange.getRequestMethod(),
                    exchange.getRequestURI().getPath(),
                    exchange.getRequestHeaders(),
                    readBody(exchange.getRequestBody())
                );
                requests.add(req);
                
                // TODO: Find matching endpoint and send response
                MockEndpoint ep = endpoints.get(key);
                if (ep != null) {
                    ep.handle(exchange);
                } else {
                    exchange.sendResponseHeaders(404, 0);
                    exchange.close();
                }
            });
            
            return endpoint;
        }
        
        public List<RecordedRequest> getRequests() {
            return new ArrayList<>(requests);
        }
        
        private String readBody(InputStream is) throws IOException {
            return new String(is.readAllBytes());
        }
    }
    
    static class MockEndpoint {
        private final String method;
        private final String path;
        private int statusCode = 200;
        private String responseBody = "";
        private Map<String, String> responseHeaders = new HashMap<>();
        private Duration delay = Duration.ZERO;
        
        MockEndpoint(String method, String path) {
            this.method = method;
            this.path = path;
        }
        
        public MockEndpoint respondWith(int status, String body) {
            this.statusCode = status;
            this.responseBody = body;
            return this;
        }
        
        public MockEndpoint withHeader(String name, String value) {
            responseHeaders.put(name, value);
            return this;
        }
        
        public MockEndpoint withDelay(Duration delay) {
            this.delay = delay;
            return this;
        }
        
        void handle(HttpExchange exchange) throws IOException {
            // TODO: Apply delay if configured
            if (!delay.isZero()) {
                try {
                    Thread.sleep(delay.toMillis());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            
            // TODO: Set response headers
            responseHeaders.forEach((name, value) -> 
                exchange.getResponseHeaders().add(name, value));
            
            // TODO: Send response
            byte[] response = responseBody.getBytes();
            exchange.sendResponseHeaders(statusCode, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        }
    }
    
    record RecordedRequest(String method, String path, 
                          Headers headers, String body) {}
    
    public static void main(String[] args) throws Exception {
        // TODO: Create mock server
        MockHttpServer mockServer = new MockHttpServer(8080);
        
        // TODO: Configure endpoints
        mockServer.when("GET", "/users")
            .respondWith(200, """
                {"users": [{"id": 1, "name": "Alice"}]}
                """)
            .withHeader("Content-Type", "application/json");
        
        mockServer.when("POST", "/users")
            .respondWith(201, """
                {"id": 2, "name": "Bob"}
                """);
        
        mockServer.start();
        
        // TODO: Run tests
        HttpClient client = HttpClient.newHttpClient();
        
        // Test 1: GET /users
        System.out.println("\nTest: GET /users returns 200");
        // TODO: Make request and assert
        
        // Test 2: POST /users
        System.out.println("\nTest: POST /users creates user");
        // TODO: Make request and assert
        
        // TODO: Verify recorded requests
        System.out.println("\nRecorded requests: " + mockServer.getRequests().size());
        
        mockServer.stop();
    }
}
