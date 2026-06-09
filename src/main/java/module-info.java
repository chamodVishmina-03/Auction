module org.example.chatapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens lk.ijse.Auction to javafx.fxml;
    exports lk.ijse.Auction;
}