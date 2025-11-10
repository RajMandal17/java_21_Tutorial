/**
 * Exercise 25: Configuration File Generator
 * Difficulty: Hard
 * 
 * Task: Generate multiple configuration file formats (YAML, TOML, Properties).
 * 
 * Requirements:
 * 1. Generate same config in 3 formats
 * 2. Handle nested structures
 * 3. Include comments
 * 4. Proper indentation for each format
 * 
 * Expected Output: Three versions of the same configuration
 */
public class Exercise25 {
    static class Config {
        String appName;
        String version;
        int port;
        DatabaseConfig database;
        String[] features;
        
        static class DatabaseConfig {
            String host;
            int port;
            String username;
            
            DatabaseConfig(String host, int port, String username) {
                this.host = host;
                this.port = port;
                this.username = username;
            }
        }
    }
    
    public static void main(String[] args) {
        // TODO: Create configuration data
        
        // TODO: Generate YAML format
        String yaml = "";
        
        // TODO: Generate TOML format
        String toml = "";
        
        // TODO: Generate Properties format
        String properties = "";
        
        System.out.println("=== YAML ===");
        System.out.println(yaml);
        System.out.println("\n=== TOML ===");
        System.out.println(toml);
        System.out.println("\n=== PROPERTIES ===");
        System.out.println(properties);
    }
}
