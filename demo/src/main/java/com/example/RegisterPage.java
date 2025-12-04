package com.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class RegisterPage {
    private Scene scene;
    private Hyperlink loginLink;

    public RegisterPage() {

        // ====== LOGO ======
        Label logo = new Label("☀ ESCAPIA");
        logo.setFont(Font.font("Georgia", 28));
        logo.setTextFill(Color.ORANGE);

        // ====== TITLE ======
        Label title = new Label("SIGN UP");
        title.setFont(Font.font("Arial", 22));
        title.setTextFill(Color.BLACK);

        // ====== USERNAME ======
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(260);

        // ====== EMAIL ======
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setMaxWidth(260);

        // ====== PASSWORD ======
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(260);

        // ====== CONFIRM PASSWORD ======
        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");
        confirmPasswordField.setMaxWidth(260);

        // ====== REGISTER BUTTON ======
        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(200);
        registerButton.setStyle(
                "-fx-background-color: #6da9d6;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-background-radius: 20;"
        );

        // ====== LOGIN LINK ======
        Label loginLabel = new Label("Already have an account?");
        loginLink = new Hyperlink("Login");
        loginLink.setFont(Font.font("Arial", 12));

        HBox bottomRow = new HBox(5, loginLabel, loginLink);
        bottomRow.setAlignment(Pos.CENTER);

        // ====== CARD ======
        VBox formBox = new VBox(
                title,
                usernameField,
                emailField,
                passwordField,
                confirmPasswordField,
                registerButton,
                bottomRow
        );

        formBox.setAlignment(Pos.CENTER);
        formBox.setSpacing(15);
        formBox.setPadding(new Insets(30));
        formBox.setStyle(
                "-fx-background-color: rgba(255,255,255,0.85);" +
                "-fx-background-radius: 20;"
        );

        formBox.setEffect(new DropShadow(8, Color.GRAY));

        // ====== ROOT ======
        VBox container = new VBox(logo, formBox);
        container.setAlignment(Pos.CENTER);
        container.setSpacing(25);
        container.setPadding(new Insets(50));
        container.setStyle("-fx-background-color: #e7f1f7;");

        scene = new Scene(container, 500, 500);
    }

    public Scene getScene() {
        return scene;
    }

    public Hyperlink getLoginLink() {
        return loginLink;
    }
}
