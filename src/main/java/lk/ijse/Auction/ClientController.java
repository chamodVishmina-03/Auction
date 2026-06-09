package lk.ijse.Auction;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.Socket;

public class ClientController {

    private DataOutputStream dataOutputStream;
    private DataInputStream dataInputStream;
    private Socket remoteSocket;
    private String message = "";

    @FXML
    private TableColumn itemColumn;
    @FXML
    private TableColumn bidColumn;


    @FXML
    private TextArea txtArea;

    @FXML
    private TextField txtMessage;



    @FXML
    void sendOnAction(ActionEvent event) {

        try {

            String msg = txtMessage.getText();
            txtArea.appendText("Client: "+msg + "\n");

            if (msg.isEmpty()) {
                return ;
            }

            dataOutputStream.writeUTF(msg);
            dataOutputStream.flush();
            txtMessage.clear();


        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void disConnectOnAction(ActionEvent event) {
        try {
            String msg = txtMessage.getText();
            txtArea.appendText("Client: " + msg + "\n");
            if (msg.equals("disconnect")) {
               remoteSocket.close();
               txtArea.clear();


            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public void initialize() {

        new Thread(() -> {

            try {

                remoteSocket = new Socket("127.0.0.1", 6000);
                dataInputStream = new DataInputStream(remoteSocket.getInputStream());
                dataOutputStream = new DataOutputStream(remoteSocket.getOutputStream());
                txtArea.appendText("Connected to Server...\n");


                while (!message.equals("finished")) {

                    message = dataInputStream.readUTF();
                    String finalMessage = message;
                     txtArea.appendText("Server : " + finalMessage + "\n");

                }

            } catch (IOException e) {
                e.printStackTrace();
               txtArea.appendText("Connection Failed!\n");
            }

        }).start();
    }
}