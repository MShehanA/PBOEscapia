package com.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;

public class LoginPage {
    private Scene scene;
    private Hyperlink signUpLink;
    private Button loginButton;

    public LoginPage() {
        // Logo
        Label logo = new Label("☀ ESCAPIA");
        logo.setFont(Font.font("Georgia", 28));
        logo.setTextFill(Color.ORANGE);

        // Title
        Label title = new Label("LOGIN");
        title.setFont(Font.font("Arial", 22));
        title.setTextFill(Color.BLACK);

        // Username
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username or Email");
        usernameField.setMaxWidth(260);

        // Password
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(260);

        // Login Button
        loginButton = new Button("Login");
        loginButton.setPrefWidth(200);
        loginButton.setStyle(
            "-fx-background-color: #6da9d6;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-background-radius: 20;"
        );

        // Sign Up Link
        Label registerLabel = new Label("Don’t have an account?");
        signUpLink = new Hyperlink("Sign up");
        signUpLink.setFont(Font.font("Arial", 12));
        HBox registerRow = new HBox(5, registerLabel, signUpLink);
        registerRow.setAlignment(Pos.CENTER);

        // Form layout
        VBox formBox = new VBox(
            title,
            usernameField,
            passwordField,
            loginButton,
            registerRow
        );
        formBox.setAlignment(Pos.CENTER);
        formBox.setSpacing(15);
        formBox.setPadding(new Insets(30));
        formBox.setStyle(
            "-fx-background-color: rgba(255,255,255,0.85);" +
            "-fx-background-radius: 20;"
        );
        formBox.setEffect(new DropShadow(8, Color.GRAY));

        // Main container
        VBox container = new VBox(logo, formBox);
        container.setAlignment(Pos.CENTER);
        container.setSpacing(25);
        container.setPadding(new Insets(50));
        container.setStyle("-fx-background-color: #e7f1f7;");

        scene = new Scene(container, 500, 400);
    }

    public Scene getScene() {
        return scene;
    }

    public Hyperlink getSignUpLink() {
        return signUpLink;
    }

    public Button getLoginButton() {
        return loginButton;
    }
}
