package lk.ijse.inp;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class WeatherServer {
    public static void main(String[] args) {
        int port = 8080;
        System.out.println("Weather server started on port " + port);
        try (ServerSocket serverSocket = new ServerSocket(port)){
            while (true){
                Socket client = serverSocket.accept();
                System.out.println("New client connected"+client.getInetAddress());
                new Thread((new ClientHandler(client))).start();

            }

        } catch (IOException e) {
            System.out.println("Server Error "+e.getMessage());
        }
    }
}

class ClientHandler implements Runnable {
    private Socket socket;
    private PrintWriter out;
    private Random random = new Random();

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            out  = new PrintWriter(socket.getOutputStream(),true);
            while(true){
                double temp  = 20 +  random.nextDouble()*10;
                double humidity = 40 + random.nextDouble() * 40; // 40–80%
                double wind = random.nextDouble() * 20;

                String data = String.format("Temp: %.1f C | Humidity: %.1f%% | Wind: %.1f km/h",
                        temp, humidity, wind);

                out.println(data);
                System.out.println("Sent to client");

                Thread.sleep(1000);
            }

    } catch (Exception e) {
            System.out.println("Client disconnected");
        }finally {
        try {socket.close();} catch (IOException e) {}
        }
        }
    }

