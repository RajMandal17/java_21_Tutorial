/**
 * Exercise 23: Streaming Large File Download
 * Difficulty: Hard
 * 
 * Task: Download large file with progress tracking and pause/resume.
 * 
 * Requirements:
 * 1. Stream download without loading entire file in memory
 * 2. Track download progress
 * 3. Support pause/resume using Range headers
 * 4. Handle connection interruptions
 * 
 * Expected Output:
 * Downloading: largefile.zip (50MB)
 * Progress: 10% (5MB)
 * Progress: 20% (10MB)
 * Connection interrupted at 45%
 * Resuming from 22.5MB...
 * Progress: 50% (25MB)
 * ...
 * Download complete: 50MB in 15s
 */
import java.net.URI;
import java.net.http.*;
import java.nio.file.*;
import java.io.*;

public class Exercise23 {
    static class DownloadManager {
        private final HttpClient client;
        private final String url;
        private final Path destination;
        private long bytesDownloaded = 0;
        
        public DownloadManager(String url, Path destination) {
            this.client = HttpClient.newHttpClient();
            this.url = url;
            this.destination = destination;
        }
        
        public void download() throws Exception {
            // TODO: Implement streaming download with progress
        }
        
        public void resume() throws Exception {
            // TODO: Resume from last position using Range header
        }
        
        private void showProgress(long downloaded, long total) {
            // TODO: Display progress
        }
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Demonstrate download with progress
        // Use a test file URL like: https://speed.hetzner.de/10MB.bin
    }
}
