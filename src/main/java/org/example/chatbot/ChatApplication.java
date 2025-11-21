package org.example.chatbot;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ChatApplication extends Application {
    public static boolean isRunningTest = false;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = null;
        if (!isRunningTest) fxmlLoader = new FXMLLoader(ChatApplication.class.getResource("chatbot-view.fxml"));
        Scene scene = null;
        if (!isRunningTest) scene = new Scene(fxmlLoader.load(), 400, 200);
        if (!isRunningTest) stage.setTitle("Chatbot");
        if (!isRunningTest) stage.setScene(scene);
        if (!isRunningTest) stage.show();
    }
}
