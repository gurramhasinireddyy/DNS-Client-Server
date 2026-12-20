import java.net.*;
import java.io.*;
import java.util.Scanner;

public class DNSClient {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            Socket socket = new Socket("localhost", 5000);

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            System.out.print("Enter Domain Name: ");
            String domain = sc.nextLine();

            out.println(domain);

            String result = in.readLine();

            System.out.println("Server Response: " + result);

            socket.close();
            sc.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}