package com.example.loginapp;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
public class LoginController
{
    @FXML private TextField textUsername;
    @FXML private PasswordField textPassword;
    @FXML private Label ErrorLabel;
    private UsersManager usersManager = new UsersManager();
    private AttemptManager attempts = new AttemptManager();
    @FXML private void handleLogin()
    {
        // 1. בדיקה אם המשתמש חסום
        if (attempts.isBlocked())
        {
            ErrorLabel.setText("You are blocked. Try again later.");
            return;
        }
        // 2. קבלת שם משתמש וסיסמה מהמסך
        String username = textUsername.getText().trim();
        String password = textPassword.getText().trim();
        // 3. בדיקה אם תקין
        if (usersManager.isValid(username, password))
        {
            // איפוס הניסיונות
            attempts.resetThread();
            // מעבר למסך הבא
            openWelcomePage();
        }
        else
        {
            // 4. כישלון → להוסיף ניסיון
            attempts.recordFailsThread();
            if (attempts.isBlocked())
            {
               ErrorLabel.setText("Too many attempts. Blocked for " + HelloApplication.blockTime + " seconds.");
            } else
            {
                ErrorLabel.setText("Invalid username or password.");
            }
        }
    }

    private void openWelcomePage() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("welcome.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) textUsername.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Welcome!");
            stage.show();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            ErrorLabel.setText("Error loading welcome page!");
        }
    }
}
