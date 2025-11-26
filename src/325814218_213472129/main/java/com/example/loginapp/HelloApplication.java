package com.example.loginapp;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.Scanner;

public class HelloApplication extends Application
{
    public static int maxAttemptsRecord;  // =n
    public static int blockTime;    // =t
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter max attempts n: ");
        maxAttemptsRecord = scanner.nextInt();
        System.out.print("Enter block time in seconds t: ");
        blockTime = scanner.nextInt();
        System.out.println("Starting program with n=" + maxAttemptsRecord + " and t=" + blockTime);
        launch();
    }
    @Override
    public void start(Stage stage) throws Exception
    {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Login.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.setTitle("User Login");
        stage.show();
    }
}
