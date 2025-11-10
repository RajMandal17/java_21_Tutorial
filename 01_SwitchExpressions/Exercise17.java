/**
 * Exercise 17: File Extension Handler
 * Difficulty: Medium
 * 
 * Learn: String manipulation with switch expressions
 */
public class Exercise17 {
    
    // TODO: Complete this method using switch expression
    // Return file type based on extension:
    // jpg, png, gif: "Image"
    // mp4, avi, mkv: "Video"
    // mp3, wav, flac: "Audio"
    // pdf, doc, txt: "Document"
    // Others: "Unknown"
    // Hint: Extract extension from filename first
    public static String getFileType(String filename) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getFileType("photo.jpg"));      // Should print: Image
        System.out.println(getFileType("movie.mp4"));      // Should print: Video
        System.out.println(getFileType("song.mp3"));       // Should print: Audio
        System.out.println(getFileType("report.pdf"));     // Should print: Document
        System.out.println(getFileType("data.csv"));       // Should print: Unknown
    }
}
