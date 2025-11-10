/**
 * Exercise 26: Docker Compose File Generator
 * Difficulty: Hard
 * 
 * Task: Generate a docker-compose.yml file with multiple services.
 * 
 * Requirements:
 * 1. Define multiple services (app, database, cache)
 * 2. Include volumes, networks, and environment variables
 * 3. Use proper YAML indentation
 * 4. Add health checks and dependencies
 * 
 * Expected Output: Valid docker-compose.yml content
 */
public class Exercise26 {
    public static void main(String[] args) {
        String appName = "myapp";
        String appPort = "8080";
        String dbPassword = "secret123";
        
        // TODO: Generate docker-compose.yml
        String dockerCompose = """
            version: '3.8'
            
            # TODO: Add services section
            # - web application service
            # - PostgreSQL database service
            # - Redis cache service
            
            # TODO: Add volumes section
            
            # TODO: Add networks section
            """;
        
        System.out.println(dockerCompose);
    }
}
