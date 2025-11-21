module org.example.chatbot {
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.net.http;
    requires com.google.gson;
    requires junit;

    opens org.example.chatbot to javafx.fxml;
    exports org.example.chatbot;
}