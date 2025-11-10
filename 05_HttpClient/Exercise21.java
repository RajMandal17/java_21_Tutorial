/**
 * Exercise 21: WebSocket Client Implementation
 * Difficulty: Hard
 * 
 * Task: Implement bidirectional WebSocket communication.
 * 
 * Requirements:
 * 1. Connect to WebSocket endpoint
 * 2. Send and receive messages
 * 3. Handle ping/pong
 * 4. Graceful connection close
 * 
 * Expected Output:
 * WebSocket connected
 * Sent: Hello WebSocket
 * Received: Echo: Hello WebSocket
 * Ping received, sending pong
 * Connection closed gracefully
 */
import java.net.URI;
import java.net.http.*;
import java.util.concurrent.CompletableFuture;

public class Exercise21 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // TODO: Build WebSocket
        WebSocket.Builder wsBuilder = client.newWebSocketBuilder();
        
        // TODO: Implement WebSocket.Listener
        WebSocket.Listener listener = new WebSocket.Listener() {
            // TODO: Override onOpen, onText, onPing, onClose
        };
        
        // TODO: Connect to WebSocket (e.g., wss://echo.websocket.org/)
        
        // TODO: Send messages
        
        // TODO: Handle responses
        
        // TODO: Close connection
    }
}
