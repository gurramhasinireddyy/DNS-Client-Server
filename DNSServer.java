import java.net.*;
import java.io.*;

public class DNSServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000);
            System.out.println("DNS Server is running...");

            while (true) {
                Socket socket = server.accept();

                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

                String domain = in.readLine();
                System.out.println("Domain received: " + domain);

                try {
                    InetAddress address =
                        InetAddress.getByName(domain);

                    out.println("IP Address: " +
                        address.getHostAddress());

                } catch (UnknownHostException e) {
                    out.println("Domain not found!");
                }

                socket.close();
            }

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}