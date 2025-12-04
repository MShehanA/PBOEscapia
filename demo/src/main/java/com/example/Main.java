package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;

        // Buat halaman login
        LoginPage loginPage = new LoginPage();
        Scene loginScene = loginPage.getScene();

        // Buat halaman register
        RegisterPage registerPage = new RegisterPage();
        Scene registerScene = registerPage.getScene();

        // Buat halaman beranda
        HomePage homePage = new HomePage();
        Scene homeScene = homePage.getScene();

        // Event: klik "Sign up" di login -> pindah ke register
        loginPage.getSignUpLink().setOnAction(e -> stage.setScene(registerScene));

        // Event: klik "Login" di register -> pindah ke login
        registerPage.getLoginLink().setOnAction(e -> stage.setScene(loginScene));

        // Event: klik tombol Login di login -> pindah ke beranda
        loginPage.getLoginButton().setOnAction(e -> stage.setScene(homeScene));

        stage.setTitle("Escapia App");
        stage.setScene(loginScene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
