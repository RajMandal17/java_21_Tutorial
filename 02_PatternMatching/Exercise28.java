/**
 * Exercise 28: Network Packet Analyzer
 * Difficulty: Hard
 * 
 * Learn: Deep pattern matching with nested records
 */
public class Exercise28 {
    
    record IPAddress(int a, int b, int c, int d) {
        public String toString() { return a + "." + b + "." + c + "." + d; }
    }
    
    record Header(IPAddress source, IPAddress destination, int port) {}
    
    sealed interface Packet permits TCPPacket, UDPPacket, ICMPPacket {}
    record TCPPacket(Header header, byte[] data, boolean syn, boolean ack) implements Packet {}
    record UDPPacket(Header header, byte[] data) implements Packet {}
    record ICMPPacket(Header header, int type, int code) implements Packet {}
    
    // TODO: Complete this method using nested pattern matching with guards
    // Analyze packets and return description:
    // TCPPacket with syn=true, ack=false -> "SYN packet from " + source + ":" + port
    // TCPPacket with syn=true, ack=true -> "SYN-ACK packet from " + source + ":" + port
    // TCPPacket with data length > 1000 -> "Large TCP packet (" + length + " bytes)"
    // TCPPacket -> "TCP packet from " + source
    // UDPPacket with port 53 -> "DNS query from " + source
    // UDPPacket -> "UDP packet from " + source + ":" + port
    // ICMPPacket with type 8 -> "Ping request from " + source
    // ICMPPacket with type 0 -> "Ping reply from " + source
    // ICMPPacket -> "ICMP type " + type + " from " + source
    public static String analyzePacket(Packet packet) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        IPAddress ip1 = new IPAddress(192, 168, 1, 100);
        IPAddress ip2 = new IPAddress(192, 168, 1, 1);
        
        System.out.println(analyzePacket(new TCPPacket(
            new Header(ip1, ip2, 80), new byte[100], true, false)));
        // Should print: SYN packet from 192.168.1.100:80
        
        System.out.println(analyzePacket(new UDPPacket(
            new Header(ip1, ip2, 53), new byte[50])));
        // Should print: DNS query from 192.168.1.100
        
        System.out.println(analyzePacket(new ICMPPacket(
            new Header(ip1, ip2, 0), 8, 0)));
        // Should print: Ping request from 192.168.1.100
    }
}
