package lk.ijse.Auction;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;


import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

import static java.lang.Integer.parseInt;


public class ServerController {

    private static ServerSocket serverSocket;
    private static final List<Socket> clients = new ArrayList<>();

    public static void main(String[] args) {
        new Thread(() -> {
            try {

                serverSocket = new ServerSocket(6000);
                System.out.println("Auction Server Started - Port  6000 \n");

                String item= "Vintage Watch";
                double startingPrice = 5000.00;
                System.out.println("Item:  "+item+"  |   StartingPrice:  "+startingPrice);

                while (true) {
                    Socket socket = serverSocket.accept();
                    clients.add(socket);



                    if (clients.size() == 0) {
                        System.out.println("No client connected");
                    } else if (clients.size()==1) {
                        System.out.println(" Connected client : Amal");
                    }else if (clients.size()==2) {
                        System.out.println(" Connected client : Nimal");
                    }

                    new Thread(() -> handleClient(socket)).start();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();

    }



    private static void handleClient(Socket socket ) {

        try {

            DataInputStream in = new DataInputStream(socket.getInputStream());

            while (true) {

                String message = in.readUTF();

                switch (clients.size()) {
                    case 0:
                        System.out.println("No client connected");
                        break;
                    case 1:
                        System.out.println("BID ACCEPTED  - Amal : " +"LKR  "+ message + "\n");
                        break;
                    case 2:
                        System.out.println("BID ACCEPTED  - Nimal : " +"LKR  "+ message + "\n");

                }

                broadcast("Client : " + message);

            }

        } catch (IOException e) {

            clients.remove(socket);
            Platform.runLater(() -> System.out.println("Client Disconnected...\n"));
        }
    }

    private static void broadcast(String message) {

        for (Socket socket : clients) {

            try {

                DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                out.writeUTF(message);
                out.flush();



            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


}






