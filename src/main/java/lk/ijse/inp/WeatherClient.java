package lk.ijse.inp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;

public class WeatherClient {

    public static void main(String[] args) {
        String serverIp = "localhost";
        int serverPort = 8080;

        System.out.println("Connecting to server...");
        try (Socket socket = new Socket(serverIp, serverPort);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Connected to server\n");
            String line;
            while ((line = in.readLine()) != null) {
                System.out.println("weather update: " + line);

            }

        } catch (IOException e) {
            System.out.println("Connection Error"+e.getMessage());

        }
    }
}
