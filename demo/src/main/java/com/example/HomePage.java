package com.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class HomePage {
    private Scene scene;

    public HomePage() {

        // ========== SIDEBAR ==========
        VBox sidebar = new VBox(
                createNavButton("PROFILE"),
                createNavButton("HOME"),
                createNavButton("HISTORY"),
                createNavButton("BOOKING"),
                createNavButton("OUR VILLA"),
                createNavButton("OUR RESORT"),
                createNavButton("LOG OUT")
        );
        sidebar.setSpacing(20);
        sidebar.setPadding(new Insets(30));
        sidebar.setPrefWidth(200);
        sidebar.setAlignment(Pos.TOP_LEFT);
        sidebar.setStyle("-fx-background-color: #0E6278;");
        sidebar.setVisible(false);

        // ========== MENU BUTTON ==========
        Button menuBtn = new Button("☰");
        menuBtn.setStyle("""
                -fx-font-size: 22px;
                -fx-background-color: transparent;
                -fx-text-fill: #0E6278;
                -fx-cursor: hand;
                """);
        menuBtn.setOnAction(e -> sidebar.setVisible(!sidebar.isVisible()));

        HBox topBar = new HBox(menuBtn);
        topBar.setPadding(new Insets(15, 20, 15, 20));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #ffffff;");

        // ========== HEADER ==========
        Label title = new Label("WELCOME TO ESCAPIA");
        title.setFont(Font.font("Arial", 34));
        title.setTextFill(Color.web("#0E6278"));
        

        Label tagline = new Label("Where every stay feels like a dream.");
        tagline.setFont(Font.font("Arial", 18));
        tagline.setTextFill(Color.GRAY);

        VBox header = new VBox(title, tagline);
        header.setSpacing(5);
        header.setPadding(new Insets(10, 0, 10, 0));

        // ========== SECTION OUR VILLA ==========
        Label villaTitle = new Label("OUR VILLA");
        villaTitle.setFont(Font.font("Arial", 24));
        villaTitle.setTextFill(Color.web("#0E6278"));

        GridPane villaGrid = createGridCards();

        VBox villaSection = new VBox(villaTitle, villaGrid);
        villaSection.setSpacing(10);

        // ========== SECTION OUR RESORT ==========
        Label resortTitle = new Label("OUR RESORT");
        resortTitle.setFont(Font.font("Arial", 24));
        resortTitle.setTextFill(Color.web("#0E6278"));

        GridPane resortGrid = createGridCards();

        VBox resortSection = new VBox(resortTitle, resortGrid);
        resortSection.setSpacing(10);

        // ========== MAIN CONTENT (SCROLL) ==========
        VBox mainContent = new VBox(header, villaSection, resortSection);
        mainContent.setSpacing(25);
        mainContent.setPadding(new Insets(30));

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: #E9F3F6;");

        // ========== ROOT LAYOUT ==========
        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setLeft(sidebar);
        root.setCenter(scroll);

        scene = new Scene(root, 950, 650);
    }


    // ========== CARD / LISTING ==========
    private VBox createCard(String name, String location, String price) {
        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", 16));
        nameLabel.setTextFill(Color.web("#003B6F"));

        Label locationLabel = new Label(location);
        locationLabel.setTextFill(Color.GRAY);

        Label priceLabel = new Label(price);
        priceLabel.setFont(Font.font("Arial", 14));
        priceLabel.setTextFill(Color.web("#008A36"));

        VBox card = new VBox(nameLabel, locationLabel, priceLabel);
        card.setSpacing(5);
        card.setPadding(new Insets(15));

        card.setStyle("""
                -fx-background-color: white;
                -fx-background-radius: 12;
                -fx-border-radius: 12;
                -fx-border-color: #D7E1E8;
                """);

        card.setEffect(new DropShadow(5, Color.web("#999")));
        return card;
    }


    // ========== GRID (3 KARTU PER BARIS) ==========
    private GridPane createGridCards() {
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);

        for (int i = 0; i < 6; i++) {
            VBox card = createCard(
                    "NAISOSO ISLAND VILLAS",
                    "park avenue, Indonesia",
                    "Rp. 1.200.000"
            );
            grid.add(card, i % 3, i / 3);
        }
        return grid;
    }


    // ========== NAV BUTTON ==========
    private Button createNavButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(160);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("""
                -fx-background-color: transparent;
                -fx-text-fill: white;
                -fx-font-size: 15px;
                -fx-font-weight: bold;
                -fx-cursor: hand;
                """);
        return btn;
    }


    public Scene getScene() {
        return scene;
    }
}
